package android.taobao.windvane.p002ha;

import android.os.Handler;
import android.os.HandlerThread;
import android.taobao.windvane.WVPerformanceManager;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.extra.WVPerformanceListenerManager;
import android.taobao.windvane.grey.GreyPageInfo;
import android.taobao.windvane.grey.GreyPageManager;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import androidx.collection.LruCache;
import com.p1574uc.webview.export.WebView;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.tbexecutor.tbhandler.HandlerThreadFactory;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class UCHAReporter {
    public static UCHAReporter INSTANCE = null;
    public static final String TAG = "UCHAReporter";
    public static long commonID;
    public static Runnable mLogRunnable = new Runnable() { // from class: android.taobao.windvane.ha.UCHAReporter.1
        @Override // java.lang.Runnable
        public void run() {
            UCHAReporter.getInstance().commitUCHA();
        }
    };
    public Handler logHandler;
    public WeakReference<WebView> webViewWeakReference;

    /* JADX INFO: renamed from: sb */
    public StringBuffer f8sb = new StringBuffer();
    public LruCache<String, String> linkIdUrlCache = new LruCache<>(10);
    public String linkId = "";
    public String currentUrl = "";
    public String activityName = "";
    public int reportType = -1;
    public int minUploadInterval = 1000;

    public static UCHAReporter getInstance() {
        if (INSTANCE == null) {
            synchronized (UCHAReporter.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new UCHAReporter();
                    }
                } finally {
                }
            }
        }
        return INSTANCE;
    }

    public UCHAReporter() {
        this.logHandler = null;
        HandlerThread handlerThread = HandlerThreadFactory.handlerThread("UC_HA");
        handlerThread.start();
        this.logHandler = new Handler(handlerThread.getLooper());
    }

    public void set(String str, int i, String str2) {
        if (isPreRenderPage(i, str2)) {
            return;
        }
        this.logHandler.removeCallbacks(mLogRunnable);
        if (!TextUtils.equals(this.linkId, str2)) {
            if (!TextUtils.isEmpty(this.linkId)) {
                commitUCHA();
            }
            this.linkId = str2;
        }
        this.reportType = i;
        this.logHandler.postDelayed(mLogRunnable, this.minUploadInterval);
        StringBuffer stringBuffer = this.f8sb;
        stringBuffer.append(str);
        stringBuffer.append("\n");
    }

    public final boolean isPreRenderPage(int i, String str) {
        if (i != 0) {
            return false;
        }
        try {
            if (!WVCommonConfig.commonConfig.skipPreRenderBackgroundWhitePage) {
                return false;
            }
            String str2 = str != null ? this.linkIdUrlCache.get(str) : this.currentUrl;
            if (!TextUtils.isEmpty(str2) && str2.contains("_wv_preload=true")) {
                TaoLog.m19e(TAG, "IPreRenderWebView skip upload white page");
                return true;
            }
            TaoLog.m19e(TAG, "upload white page :" + str2);
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public void reset(String str, String str2) {
        commitUCHA();
        this.currentUrl = str;
        commonID = System.currentTimeMillis();
        this.activityName = str2;
    }

    public final void end() {
        this.logHandler.removeCallbacks(mLogRunnable);
    }

    public void putLinkIdWithUrl(String str, String str2) {
        this.linkIdUrlCache.put(str, str2);
    }

    public final void commitUCHA() {
        String str;
        GreyPageInfo greyPageInfo;
        if (TextUtils.isEmpty(this.f8sb) || WVPerformanceManager.getInstance().getConfig().closeUCHA()) {
            return;
        }
        HashMap map = new HashMap();
        String str2 = this.linkId;
        String strRemove = str2 != null ? this.linkIdUrlCache.remove(str2) : this.currentUrl;
        map.put("url", strRemove);
        map.put("error", this.f8sb.toString());
        if (this.reportType == 0 && !TextUtils.isEmpty(strRemove) && (greyPageInfo = GreyPageManager.getInstance().getGreyPageInfo(strRemove)) != null) {
            TaoLog.m24v(TAG, "found grey page: " + strRemove);
            map.put("wxAirTag", greyPageInfo.generateOutputString());
        }
        if (this.reportType == 0) {
            WVCommonConfig.getInstance();
            WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
            if (wVCommonConfigData.enableReportWhitePage) {
                HashMap map2 = new HashMap();
                map2.put("url", strRemove);
                map2.put("time", String.valueOf(System.currentTimeMillis()));
                WVPerformanceListenerManager.getInstance().onWhitePageOccur(map2);
                if (wVCommonConfigData.enableAddRiverLogger) {
                    RVLLog.build(RVLLevel.Warn, "WindVane/Page").event("pageEmpty").append("url", strRemove).done();
                }
            }
        }
        int i = this.reportType;
        if (i == 0) {
            if (WVMonitorService.getWVWhitePageMonitorInterface() != null) {
                WVMonitorService.getWVWhitePageMonitorInterface().onOccurWhitePage(strRemove, null);
            }
            str = "TEMP_H5_ERROR_EVENT";
        } else if (i == 1) {
            str = "WindVane.UCHAR";
        } else if (i == 2) {
            str = "WindVane.BlackScreen";
        } else {
            str = i != 3 ? "" : "WindVane.Memory";
        }
        if (!TextUtils.isEmpty(str)) {
            WVHAManager.commitData(str, strRemove, String.valueOf(commonID), this.activityName, map);
        }
        StringBuffer stringBuffer = this.f8sb;
        stringBuffer.delete(0, stringBuffer.length());
        end();
    }

    public void setWebview(WebView webView) {
        this.webViewWeakReference = new WeakReference<>(webView);
    }
}
