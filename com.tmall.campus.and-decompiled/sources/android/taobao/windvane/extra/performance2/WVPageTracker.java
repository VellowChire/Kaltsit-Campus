package android.taobao.windvane.extra.performance2;

import android.taobao.windvane.WVPerformanceManager;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVUrlMatchUtils;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.aranger.constant.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVPageTracker {
    public static String RVLOG_NETWORK_MODEL = "WindVane/Network";
    public static String RVLOG_PAGE_MODEL = "WindVane/Page";
    public int jsErrorTimes;
    public String mLastPageUniqueIdentifier;
    public String mPageUniqueIdentifier;
    public String mWebViewUniqueIdentifier;
    public IPerformance performance;
    public long redirectCounts;
    public long redirectEntrance;
    public long redirectExport;
    public String url;
    public IWVWebView webView;
    public static List<PageStatusCallback> pageStatusCallbacks = new CopyOnWriteArrayList();
    public static String customizedStageIndentifier = "CSI";
    public static int pageIdentifier = 0;
    public long mReceiveFirstPaintElapse = 0;
    public long mNavigationStartTS = 0;
    public int[][] stateMachine = {new int[]{1, 1, -1, -1, -1}, new int[]{-1, 1, 2, 3, -1}, new int[]{-1, 1, 2, 3, 4}, new int[]{-1, 1, 2, 3, -1}, new int[]{-1, -1, -1, 3, -1}};
    public String[] stages = {"initStart", "initEnd", "loadRequest", "interceptStart", "interceptEnd", "startLoad", "navigationStart", "fetchStart", "responseEnd", "domContentLoadedEventStart", "loadEventStart", "loadEventEnd", "finishLoad", "firstPaint", "firstScreenPaint", "timeToInteractive", "T1", "T2", "dealloc", "creatActivity", "attachToWindow", "firstScreenPaintCustomize"};
    public WVPageState state = WVPageState.WVPageStateInit;
    public ArrayList<WVResource> resources = new ArrayList<>();
    public HashMap<String, WVResource> resourcesMap = new HashMap<>();
    public ArrayList<Integer> events = new ArrayList<>();
    public long tti = 0;
    public Object lock_event = new Object();
    public Object lock_resource = new Object();
    public String mPid = "";

    public interface PageStatusCallback {
        void onPageFinish(String str);

        void onRedirect(String str, String str2);
    }

    public class WVResource implements Serializable {
        public int dataSize;
        public boolean isHTML;
        public long loadingEndTime;
        public long loadingStartTime;
        public int statusCode;
        public String url;
        public String zcacheInfo;
        public int zcacheState;

        public WVResource() {
        }
    }

    public enum WVPageState {
        WVPageStateError(-1),
        WVPageStateInit(0),
        WVPageStateLoadURL(1),
        WVPageStateStartLoad(2),
        WVPageStateFinishLoad(3),
        WVPageStateErrorOccurred(4);

        private int state;

        WVPageState(int i) {
            this.state = i;
        }

        public static WVPageState valueOf(int i) {
            if (i == -1) {
                return WVPageStateError;
            }
            if (i == 0) {
                return WVPageStateInit;
            }
            if (i == 1) {
                return WVPageStateLoadURL;
            }
            if (i == 2) {
                return WVPageStateStartLoad;
            }
            if (i == 3) {
                return WVPageStateFinishLoad;
            }
            if (i != 4) {
                return null;
            }
            return WVPageStateErrorOccurred;
        }

        public int value() {
            return this.state;
        }
    }

    public WVPageTracker() {
        usable();
    }

    public void initStart(IPerformance iPerformance, IWVWebView iWVWebView) {
        if (usable()) {
            this.performance = iPerformance;
            this.webView = iWVWebView;
            updatePageIdentifier();
            long jCurrentTime = currentTime();
            onApmStarted();
            onApmStaged(this.stages[0], jCurrentTime);
            onApmAddedProperty(Constants.PARAM_PROCESS_NAME, CommonUtils.getProcessName(GlobalConfig.context));
        }
    }

    public void initEnd() {
        if (usable()) {
            onApmStaged(this.stages[1], currentTime());
        }
    }

    public void blockURLStart() {
        if (usable()) {
            long jCurrentTime = currentTime();
            RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).event("interceptStart", this.mPageUniqueIdentifier).timestamp(jCurrentTime).done();
            onApmStaged(this.stages[3], jCurrentTime);
        }
    }

    public void blockURLEnd() {
        if (usable()) {
            long jCurrentTime = currentTime();
            RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).event("interceptEnd", this.mPageUniqueIdentifier).timestamp(jCurrentTime).done();
            onApmStaged(this.stages[4], jCurrentTime);
        }
    }

    public void destroy() {
        if (usable()) {
            onApmAddedResidue();
            onApmStaged(this.stages[18], currentTime());
            onApmFinished();
        }
    }

    public void attachToWindow() {
        if (usable()) {
            onApmStaged(this.stages[20], currentTime());
        }
    }

    public void loadUrl(String str) {
        if (usable()) {
            this.url = str;
            recordRedirectEntrance();
            long jCurrentTime = currentTime();
            RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).event("loadRequest", this.mPageUniqueIdentifier).parentId(this.mPid).append("url", str).timestamp(jCurrentTime).done();
            onStateChanged(0);
            onApmStaged(this.stages[2], jCurrentTime);
            IWVWebView iWVWebView = this.webView;
            if (iWVWebView == null || iWVWebView.getUserAgentString() == null || this.webView.getUserAgentString().indexOf("Triver") == -1) {
                return;
            }
            onApmAddedProperty("triver", 1);
        }
    }

    public void shouldOverrideUrlLoading(IWVWebView iWVWebView, String str) {
        if (usable()) {
            this.url = str;
            RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).event("redirect", this.mPageUniqueIdentifier).append("url", str).timestamp(currentTime()).done();
            WVPageState wVPageState = this.state;
            if (wVPageState == WVPageState.WVPageStateFinishLoad || wVPageState == WVPageState.WVPageStateInit) {
                updatePageIdentifier();
                onApmAddedResidue();
                onApmFinished();
                onApmStarted();
                recordRedirectEntrance();
            }
            onStateChanged(1);
        }
    }

    public void onPageStarted(IWVWebView iWVWebView, String str) {
        if (usable()) {
            if (this.state == WVPageState.WVPageStateFinishLoad) {
                updatePageIdentifier();
                onApmAddedResidue();
                onApmFinished();
                onApmStarted();
                recordRedirectEntrance();
            }
            long jCurrentTime = currentTime();
            if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
                RVLBuilder rVLBuilderTimestamp = RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).parentId(this.mPid).event("startLoad", this.mPageUniqueIdentifier).append("url", str).timestamp(jCurrentTime);
                rVLBuilderTimestamp.append("contentType", Integer.valueOf(WVUrlMatchUtils.getUrlContentType(str)));
                rVLBuilderTimestamp.done();
            }
            onStateChanged(2);
            onApmStaged(this.stages[5], jCurrentTime);
        }
    }

    public void onPageFinished(IWVWebView iWVWebView, String str) {
        if (usable()) {
            List<PageStatusCallback> list = pageStatusCallbacks;
            if (list != null) {
                Iterator<PageStatusCallback> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onPageFinish(str);
                    } catch (Throwable unused) {
                    }
                }
            }
            onStateChanged(3);
            if (checkoutHash(str)) {
                return;
            }
            recordRedirectExport();
            long jCurrentTime = currentTime();
            RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).event("finishLoad", this.mPageUniqueIdentifier).append("url", str).timestamp(jCurrentTime).done();
            onApmStaged(this.stages[12], jCurrentTime);
            onApmAddedProperty("isFinished", new Integer(1));
            onApmAddedProperty(MonitorItemConstants.KEY_URL, str);
            onApmAddedStatistic("jsErrorTimes", this.jsErrorTimes);
            onPageReceivedPerformanceTiming(iWVWebView);
            analyzeStates();
            onStateRecovered();
            onPropertyRecovered();
        }
    }

    public void onPageReceivedError(IWVWebView iWVWebView, String str, int i) {
        if (usable()) {
            onStateChanged(4);
            onApmAddedProperty("errorCode", new Integer(i));
            onApmAddedProperty(MediationConstant.KEY_ERROR_MSG, str);
        }
    }

    public void onPageReceivedPerformanceTiming(IWVWebView iWVWebView) {
        iWVWebView.evaluateJavascript("(function(performance){var timing=performance&&performance.timing;return timing&&JSON.stringify({ns:timing.navigationStart,fs:timing.fetchStart,rs:timing.requestStart,re:timing.responseEnd,ds:timing.domContentLoadedEventStart,dc:timing.domComplete,ls:timing.loadEventStart,le:timing.loadEventEnd})})(window.performance)", new ValueCallback<String>() { // from class: android.taobao.windvane.extra.performance2.WVPageTracker.1
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str) {
                String strSubstring = TextUtils.isEmpty(str) ? "{}" : str;
                if (strSubstring.startsWith("\"") && strSubstring.endsWith("\"")) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                try {
                    JSONObject jSONObject = new JSONObject(strSubstring.replace("\\", ""));
                    long jOptLong = jSONObject.optLong(NotificationStyle.NOTIFICATION_STYLE);
                    long jOptLong2 = jSONObject.optLong("rs");
                    long jOptLong3 = jSONObject.optLong("re");
                    long jOptLong4 = jSONObject.optLong("ds");
                    long jOptLong5 = jSONObject.optLong("dc");
                    long jOptLong6 = jSONObject.optLong("ls");
                    long jOptLong7 = jSONObject.optLong("le");
                    RVLLevel rVLLevel = RVLLevel.Info;
                    RVLLog.build(rVLLevel, WVPageTracker.RVLOG_PAGE_MODEL).event("navigationStart", WVPageTracker.this.mPageUniqueIdentifier).parentId(WVPageTracker.this.mPid).timestamp(jOptLong).done();
                    RVLLog.build(rVLLevel, WVPageTracker.RVLOG_PAGE_MODEL).event("requestStart", WVPageTracker.this.mPageUniqueIdentifier).timestamp(jOptLong2).done();
                    RVLLog.build(rVLLevel, WVPageTracker.RVLOG_PAGE_MODEL).event("responseEnd", WVPageTracker.this.mPageUniqueIdentifier).timestamp(jOptLong3).done();
                    RVLLog.build(rVLLevel, WVPageTracker.RVLOG_PAGE_MODEL).event("domComplete", WVPageTracker.this.mPageUniqueIdentifier).timestamp(jOptLong5).done();
                    RVLLog.build(rVLLevel, WVPageTracker.RVLOG_PAGE_MODEL).event("domContentLoadedEventStart", WVPageTracker.this.mPageUniqueIdentifier).timestamp(jOptLong4).done();
                    RVLLog.build(rVLLevel, WVPageTracker.RVLOG_PAGE_MODEL).event("loadEventStart", WVPageTracker.this.mPageUniqueIdentifier).timestamp(jOptLong6).done();
                    RVLLog.build(rVLLevel, WVPageTracker.RVLOG_PAGE_MODEL).event("loadEventEnd", WVPageTracker.this.mPageUniqueIdentifier).timestamp(jOptLong7).done();
                    if (WVPageTracker.this.mReceiveFirstPaintElapse > 0) {
                        RVLLog.build(rVLLevel, WVPageTracker.RVLOG_PAGE_MODEL).event("firstPaint", WVPageTracker.this.mPageUniqueIdentifier).timestamp(WVPageTracker.this.mReceiveFirstPaintElapse + jOptLong).done();
                    } else {
                        WVPageTracker.this.mNavigationStartTS = jOptLong;
                    }
                    WVPageTracker wVPageTracker = WVPageTracker.this;
                    wVPageTracker.onApmStaged(wVPageTracker.stages[6], jOptLong);
                    WVPageTracker wVPageTracker2 = WVPageTracker.this;
                    wVPageTracker2.onApmStaged(wVPageTracker2.stages[7], jSONObject.optLong("fs"));
                    WVPageTracker wVPageTracker3 = WVPageTracker.this;
                    wVPageTracker3.onApmStaged(wVPageTracker3.stages[8], jOptLong3);
                    WVPageTracker wVPageTracker4 = WVPageTracker.this;
                    wVPageTracker4.onApmStaged(wVPageTracker4.stages[9], jSONObject.optLong("ds"));
                    WVPageTracker wVPageTracker5 = WVPageTracker.this;
                    wVPageTracker5.onApmStaged(wVPageTracker5.stages[10], jSONObject.optLong("ls"));
                    WVPageTracker wVPageTracker6 = WVPageTracker.this;
                    wVPageTracker6.onApmStaged(wVPageTracker6.stages[11], jSONObject.optLong("le"));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void onPageReceivedFP(long j) {
        if (usable()) {
            if (this.mNavigationStartTS > 0) {
                RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).event("firstPaint", this.mPageUniqueIdentifier).timestamp(this.mNavigationStartTS + j).done();
            } else {
                this.mReceiveFirstPaintElapse = j;
            }
            onApmStaged(this.stages[13], j);
        }
    }

    public void onPageReceivedFSP(long j) {
        if (usable()) {
            onApmStaged(this.stages[14], j);
        }
    }

    public void onPageReceivedCustomizedFSP(long j) {
        if (usable()) {
            onApmStaged(this.stages[21], j);
        }
    }

    public void onPageReceivedCustomizedStage(long j, String str) {
        if (usable()) {
            onApmStaged(customizedStageIndentifier + "-" + str, j);
        }
    }

    public void onPageReceivedTTI(long j) {
        if (usable() && j - this.tti <= 5000) {
            this.tti = j;
        }
    }

    public void onPageReceivedT1(long j) {
        if (usable()) {
            onApmStaged(this.stages[16], j);
        }
    }

    public void onPageReceivedT2(long j) {
        if (usable()) {
            RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).event("T2", this.mPageUniqueIdentifier).timestamp(j).done();
        }
    }

    public void onPageReceivedJSError() {
        if (usable()) {
            this.jsErrorTimes++;
        }
    }

    public void onPageReceiveProperty(JSONObject jSONObject) {
        RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).event("properties", this.mPageUniqueIdentifier).appendExt(jSONObject).done();
    }

    public void onPageReceiveStage(String str) {
        RVLLog.build(RVLLevel.Info, RVLOG_PAGE_MODEL).event(str, this.mPageUniqueIdentifier).timestamp(currentTime()).done();
    }

    public void onPageRenderProcessTerminate(String str) {
        RVLLog.build(RVLLevel.Warn, RVLOG_PAGE_MODEL).event("processTerminate", this.mPageUniqueIdentifier).timestamp(currentTime()).done();
    }

    public void onResourceStarted(String str) {
        if (usable()) {
            WVResource wVResource = new WVResource();
            wVResource.loadingStartTime = currentTime();
            wVResource.url = str;
            if (isPage(str)) {
                wVResource.isHTML = true;
            }
            addResource(str, wVResource);
            IPerformance iPerformance = this.performance;
            if (iPerformance != null) {
                iPerformance.getPerformanceDelegate();
            }
        }
    }

    public void onResourceReceivedZCacheState(String str, int i) {
        WVResource wVResourceTakeResource;
        if (usable() && (wVResourceTakeResource = takeResource(str)) != null) {
            wVResourceTakeResource.zcacheState = i;
        }
    }

    public void onResourceReceivedZCacheInfo(String str, String str2) {
        WVResource wVResourceTakeResource;
        if (usable() && (wVResourceTakeResource = takeResource(str)) != null) {
            wVResourceTakeResource.zcacheInfo = str2;
        }
    }

    public void onResourceReceivedStatusCode(String str, String str2, int i) {
        WVResource wVResourceTakeResource;
        List<PageStatusCallback> list;
        if (usable() && (wVResourceTakeResource = takeResource(str)) != null) {
            if (i == 302 && wVResourceTakeResource.isHTML && (list = pageStatusCallbacks) != null) {
                Iterator<PageStatusCallback> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onRedirect(str, str2);
                    } catch (Throwable unused) {
                    }
                }
            }
            wVResourceTakeResource.statusCode = i;
            IPerformance iPerformance = this.performance;
            if (iPerformance != null) {
                iPerformance.getPerformanceDelegate();
            }
        }
    }

    public void onResourceFinished(String str, int i) {
        WVResource wVResourceTakeResource;
        if (usable() && (wVResourceTakeResource = takeResource(str)) != null) {
            wVResourceTakeResource.loadingEndTime = currentTime();
            wVResourceTakeResource.dataSize = i;
            IPerformance iPerformance = this.performance;
            if (iPerformance != null) {
                iPerformance.getPerformanceDelegate();
            }
        }
    }

    public void setPid(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mPid = str;
    }

    public final void addResource(String str, WVResource wVResource) {
        if (str == null) {
            return;
        }
        synchronized (this.lock_resource) {
            try {
                if (this.resourcesMap.get(str) != null) {
                    return;
                }
                this.resources.add(wVResource);
                this.resourcesMap.put(str, wVResource);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final WVResource takeResource(String str) {
        WVResource wVResource;
        if (str == null) {
            return null;
        }
        synchronized (this.lock_resource) {
            wVResource = this.resourcesMap.get(str);
        }
        return wVResource;
    }

    public final void clearResource() {
        synchronized (this.lock_resource) {
            this.resources.clear();
            this.resourcesMap.clear();
        }
    }

    public final void onResourceRecovered() {
        clearResource();
    }

    public final boolean isPage(String str) {
        return str.equals(this.url);
    }

    public final void analyzeResources() {
        int i;
        int i2;
        WVPageTracker wVPageTracker = this;
        int i3 = 0;
        String str = "";
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        int i4 = 0;
        while (i3 < wVPageTracker.resources.size()) {
            WVResource wVResource = wVPageTracker.resources.get(i3);
            if (wVResource == null) {
                i2 = i4;
                TaoLog.m19e("WVPageTracker", " analyzeResources : resource为空！");
                i = i3;
            } else {
                i = i3;
                i2 = i4;
                long j7 = wVResource.loadingStartTime;
                long j8 = j;
                long j9 = wVResource.loadingEndTime;
                if (j7 < j9) {
                    j3 += j9 - j7;
                    j2++;
                }
                String strValueOf = String.valueOf(wVResource.statusCode);
                if (strValueOf.startsWith("2")) {
                    j4++;
                } else if (strValueOf.startsWith("4") || strValueOf.startsWith("5")) {
                    j5++;
                }
                if (wVResource.isHTML) {
                    int i5 = wVResource.zcacheState;
                    String str2 = wVResource.zcacheInfo;
                    i4 = i5;
                    if (str2 != null) {
                        str = str2;
                    }
                } else {
                    int i6 = wVResource.zcacheState;
                    if (i6 == 1) {
                        j6++;
                    } else if (i6 == 2) {
                        j6++;
                        j = j8 + 1;
                    }
                    i4 = i2;
                }
                j = j8;
                i3 = i + 1;
                wVPageTracker = this;
            }
            i4 = i2;
            i3 = i + 1;
            wVPageTracker = this;
        }
        long j10 = j;
        int i7 = i4;
        long j11 = j2 > 0 ? j3 / j2 : 0L;
        onApmAddedStatistic("resourceTotalCount", this.resources.size());
        onApmAddedStatistic("resourceSuccessfulCount", j4);
        onApmAddedStatistic("resourceFailedCount", j5);
        onApmAddedStatistic("resourceAverageTime", j11);
        onApmAddedStatistic("zcacheUsageCount", j6);
        onApmAddedStatistic("zcacheHitCount", j10);
        onApmAddedProperty("htmlZCacheState", Integer.valueOf(i7));
        onApmAddedProperty("htmlZCacheInfo", str);
    }

    public final void onStateChanged(int i) {
        addEvent(i);
        WVPageState wVPageState = this.state;
        WVPageState wVPageState2 = WVPageState.WVPageStateError;
        if (wVPageState == wVPageState2) {
            return;
        }
        if (wVPageState == WVPageState.WVPageStateStartLoad) {
            this.redirectCounts++;
        }
        WVPageState wVPageStateValueOf = WVPageState.valueOf(this.stateMachine[wVPageState.value()][i]);
        this.state = wVPageStateValueOf;
        if (wVPageStateValueOf == wVPageState2) {
            onApmAddedProperty("errorProcess", 1);
        }
    }

    public final void onStateRecovered() {
        if (this.state == WVPageState.WVPageStateError) {
            this.state = WVPageState.WVPageStateInit;
        }
    }

    public final void analyzeStates() {
        onApmAddedStatistic("redirectCounts", this.redirectCounts - 1);
        long j = this.redirectExport;
        long j2 = this.redirectEntrance;
        onApmAddedStatistic("redirectTime", j - j2 > 0 ? j - j2 : 0L);
    }

    public final void addEvent(int i) {
        synchronized (this.lock_event) {
            this.events.add(new Integer(i));
        }
    }

    public final void clearEvent() {
        synchronized (this.lock_event) {
            this.events.clear();
        }
    }

    public final void analyzeEvents() {
        synchronized (this.lock_event) {
            String str = "";
            for (int i = 0; i < this.events.size(); i++) {
                try {
                    str = str + this.events.get(i);
                } catch (Throwable th) {
                    throw th;
                }
            }
            onApmAddedProperty("routingEvent", str);
        }
    }

    public void setWebViewIdentifier(int i) {
        this.mWebViewUniqueIdentifier = "WV_" + i;
        this.mPageUniqueIdentifier = this.mWebViewUniqueIdentifier + "-" + pageIdentifier;
    }

    public String getPageIdentifier() {
        return this.mPageUniqueIdentifier;
    }

    public final void updatePageIdentifier() {
        this.mLastPageUniqueIdentifier = this.mPageUniqueIdentifier;
        pageIdentifier++;
        this.mPageUniqueIdentifier = this.mWebViewUniqueIdentifier + "-" + pageIdentifier;
    }

    public final void onApmStarted() {
        IPerformance iPerformance = this.performance;
        if (iPerformance != null) {
            iPerformance.getPerformanceDelegate();
        }
    }

    public final void onApmFinished() {
        IPerformance iPerformance = this.performance;
        if (iPerformance != null) {
            iPerformance.getPerformanceDelegate();
        }
    }

    public final void onApmStaged(String str, long j) {
        IPerformance iPerformance = this.performance;
        if (iPerformance != null) {
            iPerformance.getPerformanceDelegate();
        }
    }

    public final void onApmAddedProperty(String str, Object obj) {
        IPerformance iPerformance = this.performance;
        if (iPerformance != null) {
            iPerformance.getPerformanceDelegate();
        }
    }

    public final void onApmAddedStatistic(String str, long j) {
        IPerformance iPerformance = this.performance;
        if (iPerformance != null) {
            iPerformance.getPerformanceDelegate();
        }
    }

    public final void onApmAddedResidue() {
        onApmStaged(this.stages[15], this.tti);
        analyzeResources();
        analyzeEvents();
        onResidueRecovered();
    }

    public final void onPropertyRecovered() {
        this.jsErrorTimes = 0;
        this.redirectCounts = 0L;
        this.redirectEntrance = 0L;
    }

    public final void onResidueRecovered() {
        onResourceRecovered();
        clearEvent();
        this.tti = 0L;
    }

    public final void recordRedirectEntrance() {
        if (this.redirectEntrance == 0) {
            this.redirectEntrance = currentTime();
        }
    }

    public final void recordRedirectExport() {
        if (this.redirectExport == 0) {
            this.redirectExport = currentTime();
        }
    }

    public final long currentTime() {
        return System.currentTimeMillis();
    }

    public final boolean checkoutHash(String str) {
        String str2;
        return (str == null || (str2 = this.url) == null || str.equals(str2) || !urlWithoutFragment(str).equals(urlWithoutFragment(this.url))) ? false : true;
    }

    public final String urlWithoutFragment(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf("#");
        return iIndexOf == -1 ? str : str.substring(0, iIndexOf);
    }

    public final boolean usable() {
        return WVPerformanceManager.getInstance().getConfig().isOpenH5_2();
    }
}
