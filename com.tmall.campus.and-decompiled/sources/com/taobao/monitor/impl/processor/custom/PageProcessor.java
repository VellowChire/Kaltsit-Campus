package com.taobao.monitor.impl.processor.custom;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Debug;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Display;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.autosize.TBDeviceUtils;
import com.taobao.android.nav.Nav;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IAppPreferences;
import com.taobao.application.common.impl.AppPreferencesImpl;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.ViewUtils;
import com.taobao.monitor.impl.data.deviceruntimeinfo.DeviceRuntimeInfo;
import com.taobao.monitor.impl.data.traffic.TrafficTracker;
import com.taobao.monitor.impl.data.utsession.UTSessionProxy;
import com.taobao.monitor.impl.util.PageUtils;
import com.taobao.monitor.impl.util.ProcedureUtils;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import com.taobao.monitor.performance.cpu.TaskStat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class PageProcessor extends BasePageProcessor {
    public static final List<String> VALID_PROPERTY_PAGE_PARAM;
    public static final List<String> VALID_STAGE_PAGE_PARAM;
    public static String lastJumpPage = null;
    public static String lastPage = "";
    public static final List<String> linksPage = new ArrayList(4);
    public long blockingGcCount;
    public long blockingGcTime;
    public boolean isFirstAppear;
    public boolean isFirstCustomVisible;
    public boolean isFirstDraw;
    public boolean isFirstFullUsable;
    public boolean isFirstFullVisible;
    public boolean isFirstLeave;
    public boolean isFirstSession;
    public boolean isFirstTouch;
    public long lastAppearTime;
    public long lastBlockingGcCount;
    public long lastBlockingGcTime;
    public int lastPageRenderError;
    public TaskStat lastProcessStat;
    public final LinuxTaskTracker linuxTaskTracker;

    @Deprecated
    public long loadStartTime;
    public final Map<String, Long> maxRuntimeRecord;
    public long processCpuJiffy;
    public final JSONObject runtimeInfo;
    public long[] tempTraffic;
    public final long[] totalTraffic;
    public long totalVisibleDuration;

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void screenChanged(@NonNull String str) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorRegister(String str, int i, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorUnRegister(String str) {
    }

    static {
        ArrayList arrayList = new ArrayList();
        VALID_PROPERTY_PAGE_PARAM = arrayList;
        ArrayList arrayList2 = new ArrayList();
        VALID_STAGE_PAGE_PARAM = arrayList2;
        arrayList.add("isFragmentModel");
        arrayList.add("lastJumpPageSchemaUrl");
        arrayList.add("fullPageName");
        arrayList.add("activityName");
        arrayList2.add("constructPageTime");
        arrayList2.add("navStartTime");
        arrayList2.add("navStartActivityTime");
        arrayList2.add("navStartPageTime");
        arrayList2.add("jumpTime");
    }

    public PageProcessor(Page page) {
        super(page);
        this.totalVisibleDuration = 0L;
        this.runtimeInfo = new JSONObject();
        this.totalTraffic = new long[2];
        this.blockingGcCount = 0L;
        this.blockingGcTime = 0L;
        this.lastBlockingGcCount = 0L;
        this.lastBlockingGcTime = 0L;
        this.linuxTaskTracker = new LinuxTaskTracker(Global.instance().context().getPackageName());
        this.lastProcessStat = null;
        this.processCpuJiffy = 0L;
        this.isFirstSession = true;
        this.maxRuntimeRecord = new HashMap();
        this.isFirstLeave = true;
        this.isFirstAppear = true;
        this.isFirstDraw = true;
        this.isFirstCustomVisible = true;
        this.isFirstFullVisible = true;
        this.isFirstFullUsable = true;
        this.lastPageRenderError = 1;
        this.isFirstTouch = true;
    }

    @Override // com.taobao.monitor.impl.processor.AbsProcessor
    public void startProcessor(long j) {
        WindowManager windowManager;
        Display defaultDisplay;
        super.startProcessor(j);
        this.procedure.stage("procedureStartTime", j);
        this.procedure.addProperty("errorCode", 1);
        this.procedure.addProperty(UpdateKey.MARKET_INSTALL_TYPE, GlobalStats.installType);
        this.procedure.addProperty("timestampInterval", Long.valueOf(System.currentTimeMillis() - SystemClock.uptimeMillis()));
        this.procedure.addProperty("leaveType", "other");
        this.procedure.addProperty("saveMode", Boolean.valueOf(AppPreferencesImpl.instance().getBoolean("saveMode", false)));
        ProcedureUtils.addPropertyIfNotNull(this.procedure, "groupRelatedId", this.page.getGroupRelatedId());
        if (TBDeviceUtils.isFoldDevice(Global.instance().context())) {
            this.procedure.addProperty("foldStatus", Integer.valueOf(TBDeviceUtils.getFoldStatus(Global.instance().context())));
        }
        Window window = this.page.getWindow();
        if (window == null || (windowManager = window.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return;
        }
        this.procedure.addProperty("pageRefreshRate", Integer.valueOf((int) defaultDisplay.getRefreshRate()));
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageCreate(String str, String str2, Map<String, Object> map, long j) {
        DataLoggerUtils.log("PageProcessor", "onPageCreate", str, str2, map);
        this.loadStartTime = TimeUtils.currentTimeMillis();
        long[] jArr = this.totalTraffic;
        jArr[0] = 0;
        jArr[1] = 0;
        this.tempTraffic = TrafficTracker.getFlowBean();
        List<String> list = linksPage;
        if (list.size() < 10) {
            list.add(str);
        }
        autoAddPageParams(map);
        addPageCreateData(str, str2, this.loadStartTime, j);
        if (DynamicConstants.runtimeFlag) {
            setNavReferrerUrl(this.page.getActivity());
            try {
                this.runtimeInfo.put("onCreate", DeviceRuntimeInfo.getSnapshot(false, j));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setNavReferrerUrl(Activity activity) {
        String message;
        if (activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra(Nav.KExtraReferrer);
            if (!TextUtils.isEmpty(stringExtra)) {
                try {
                    Uri uri = Uri.parse(stringExtra);
                    message = uri.getHost() + uri.getPath();
                } catch (Exception e) {
                    message = e.getMessage();
                }
            } else {
                message = "null";
            }
        }
        this.procedure.addProperty("referer", message);
    }

    public final void autoAddPageParams(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && VALID_PROPERTY_PAGE_PARAM.contains(entry.getKey()) && entry.getValue() != null) {
                    this.procedure.addProperty(entry.getKey(), entry.getValue());
                }
                if (!TextUtils.isEmpty(entry.getKey()) && VALID_STAGE_PAGE_PARAM.contains(entry.getKey()) && entry.getValue() != null) {
                    this.procedure.stage(entry.getKey(), ParseUtil.parseLong(entry.getValue(), -1L));
                }
            }
            this.page.setNavStartTime(ParseUtil.parseLong(map.get("navStartTime"), -1L));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void addPageCreateData(String str, String str2, long j, long j2) {
        this.procedure.addProperty("isFirstLoad", Boolean.valueOf(GlobalStats.activityStatusManager.isFirst(this.page.getFullPageName())));
        this.procedure.addProperty("pageName", str);
        this.procedure.addProperty("isFirstInstall", Boolean.valueOf(GlobalStats.isFirstInstall));
        this.procedure.addProperty("isFirstLaunch", Boolean.valueOf(GlobalStats.isFirstLaunch));
        this.procedure.addProperty("lastValidTime", Long.valueOf(GlobalStats.lastValidTime));
        this.procedure.addProperty("lastValidLinksPage", linksPage.toString());
        this.procedure.addProperty("lastValidPage", GlobalStats.lastValidPage);
        this.procedure.addProperty("loadType", AtomString.ATOM_EXT_push);
        ProcedureUtils.addPropertyIfNotNullStr(this.procedure, "fromPageName", lastPage);
        ProcedureUtils.addPropertyIfNotNullStr(this.procedure, "lastJumpPage", lastJumpPage);
        ProcedureUtils.addPropertyIfNotNullStr(this.procedure, "schemaUrl", str2);
        ProcedureUtils.addPropertyIfNotNullStr(this.procedure, "deviceType", GlobalStats.getDeviceType());
        this.procedure.stage("processStartTime", GlobalStats.processStartTime);
        this.procedure.stage("launchStartTime", GlobalStats.launchStartTime);
        this.procedure.stage("pageStartTime", j2);
        this.procedure.stage("loadStartTime", j);
        HashMap map = new HashMap(1);
        map.put("timestamp", Long.valueOf(j2));
        this.procedure.event("onPageCreate", map);
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageAppear(long j) {
        DataLoggerUtils.log("PageProcessor", "onPageAppear", this.page.getPageName());
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        this.lastAppearTime = jCurrentTimeMillis;
        this.lastProcessStat = this.linuxTaskTracker.m78559of();
        HashMap map = new HashMap(1);
        map.put("timestamp", Long.valueOf(j));
        this.procedure.event("onPageAppear", map);
        lastPage = this.page.getPageName();
        if (this.page.isActivityPage()) {
            lastJumpPage = this.page.getPageName();
        }
        if (this.isFirstAppear && this.tempTraffic != null) {
            this.isFirstAppear = false;
            long[] flowBean = TrafficTracker.getFlowBean();
            long[] jArr = this.totalTraffic;
            long j2 = jArr[0];
            long j3 = flowBean[0];
            long[] jArr2 = this.tempTraffic;
            jArr[0] = j2 + (j3 - jArr2[0]);
            jArr[1] = jArr[1] + (flowBean[1] - jArr2[1]);
        }
        this.tempTraffic = TrafficTracker.getFlowBean();
        GlobalStats.lastValidPage = this.page.getPageName();
        GlobalStats.lastValidTime = jCurrentTimeMillis;
        if (DynamicConstants.runtimeFlag) {
            try {
                this.runtimeInfo.put("onAppear", DeviceRuntimeInfo.getSnapshot(true, j));
                this.procedure.addProperty("plugged", Integer.valueOf(DeviceRuntimeInfo.lastPlugged));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        Map<String, String> runtimeStats = Debug.getRuntimeStats();
        if (runtimeStats != null) {
            this.lastBlockingGcCount = ParseUtil.parseLong(runtimeStats.get("art.gc.blocking-gc-count"), 0L);
            this.lastBlockingGcTime = ParseUtil.parseLong(runtimeStats.get("art.gc.blocking-gc-time"), 0L);
        } else {
            this.lastBlockingGcCount = -1L;
            this.lastBlockingGcTime = -1L;
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageDisappear(long j) {
        DataLoggerUtils.log("PageProcessor", "onPageDisappear", this.page.getPageName());
        this.totalVisibleDuration += TimeUtils.currentTimeMillis() - this.lastAppearTime;
        TaskStat taskStatM78559of = this.linuxTaskTracker.m78559of();
        if (taskStatM78559of != null && this.lastProcessStat != null) {
            this.processCpuJiffy += taskStatM78559of.getJiffies() - this.lastProcessStat.getJiffies();
        }
        HashMap map = new HashMap(1);
        map.put("timestamp", Long.valueOf(j));
        this.procedure.event("onPageDisappear", map);
        if (this.tempTraffic != null) {
            long[] flowBean = TrafficTracker.getFlowBean();
            long[] jArr = this.totalTraffic;
            long j2 = jArr[0];
            long j3 = flowBean[0];
            long[] jArr2 = this.tempTraffic;
            jArr[0] = j2 + (j3 - jArr2[0]);
            jArr[1] = jArr[1] + (flowBean[1] - jArr2[1]);
            this.tempTraffic = flowBean;
        }
        if (DynamicConstants.runtimeFlag) {
            try {
                this.runtimeInfo.put("onDisappear", DeviceRuntimeInfo.getSnapshot(true, j));
                int i = DeviceRuntimeInfo.lastPlugged;
                if (i > 0) {
                    this.procedure.addProperty("plugged", Integer.valueOf(i));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        Map<String, String> runtimeStats = Debug.getRuntimeStats();
        if (runtimeStats == null || this.lastBlockingGcCount < 0 || this.lastBlockingGcTime < 0) {
            return;
        }
        this.blockingGcCount += Math.max(ParseUtil.parseLong(runtimeStats.get("art.gc.blocking-gc-count"), 0L) - this.lastBlockingGcCount, 0L);
        this.blockingGcTime += Math.max(ParseUtil.parseLong(runtimeStats.get("art.gc.blocking-gc-time"), 0L) - this.lastBlockingGcTime, 0L);
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageDestroy(long j) {
        DataLoggerUtils.log("PageProcessor", "onPageDestroy", this.page.getPageName());
        HashMap map = new HashMap(1);
        map.put("timestamp", Long.valueOf(j));
        this.procedure.event("onPageDestroy", map);
        if (this.tempTraffic != null) {
            long[] flowBean = TrafficTracker.getFlowBean();
            long[] jArr = this.totalTraffic;
            long j2 = jArr[0];
            long j3 = flowBean[0];
            long[] jArr2 = this.tempTraffic;
            jArr[0] = j2 + (j3 - jArr2[0]);
            jArr[1] = jArr[1] + (flowBean[1] - jArr2[1]);
        }
        if (DynamicConstants.runtimeFlag) {
            try {
                this.runtimeInfo.put(MessageID.onDestroy, DeviceRuntimeInfo.getSnapshot(false, j));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void onLeave(String str, long j) {
        if (this.isFirstLeave) {
            this.isFirstLeave = false;
            this.procedure.addProperty("leaveType", str);
            this.procedure.stage("leaveTime", j);
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor, com.taobao.monitor.impl.processor.AbsProcessor
    public void stopProcessor() {
        super.stopProcessor();
        if (this.procedure.isAlive()) {
            if (this.isFirstSession) {
                this.procedure.addProperty("utSession", UTSessionProxy.getInstance().getUtsid());
            }
            if (this.page.getMasterView() != null) {
                this.procedure.addProperty("pageCalculateType", "view_manual_calculate");
            }
            IAppPreferences appPreferences = ApmManager.getAppPreferences();
            DataLoggerUtils.log("PageProcessor", "errorCode", Integer.valueOf(this.lastPageRenderError));
            this.procedure.addProperty("totalProcessCpuJiffy", Long.valueOf(this.processCpuJiffy));
            this.procedure.addProperty("totalVisibleDuration", Long.valueOf(this.totalVisibleDuration));
            this.procedure.addProperty("deviceLevel", Integer.valueOf(appPreferences.getInt("deviceLevel", -1)));
            this.procedure.addProperty("totalScrollTime", Long.valueOf(this.page.getTotalScrollDuration()));
            ProcedureUtils.addStageIfGreaterZero(this.procedure, "firstFrameTime", this.page.getFirstFrameTime());
            this.procedure.addStatistic("fps", this.fpsList.toString());
            this.procedure.addStatistic("blockFps", this.blockFps.toString());
            this.procedure.addStatistic("scrollHitchRate", this.hitchRateList.toString());
            this.procedure.addStatistic("scrollFps", this.scrollFpsList.toString());
            this.procedure.addStatistic("frozenFrameCount", Integer.valueOf(this.frozenFrameCount));
            this.procedure.addStatistic("slowFrameCount", Integer.valueOf(this.slowFrameCount));
            this.procedure.addStatistic("jankCount", Integer.valueOf(this.jankCount));
            this.procedure.addStatistic("movieJankCount", Integer.valueOf(this.movieJankCount));
            this.procedure.addStatistic("movieBigJankCount", Integer.valueOf(this.movieBigJankCount));
            this.procedure.addStatistic("image", Integer.valueOf(this.imageRequestedCount));
            this.procedure.addStatistic("imageOnRequest", Integer.valueOf(this.imageRequestedCount));
            this.procedure.addStatistic("imageSuccessCount", Integer.valueOf(this.imageSuccessCount));
            this.procedure.addStatistic("imageFailedCount", Integer.valueOf(this.imageFailedCount));
            this.procedure.addStatistic("imageCanceledCount", Integer.valueOf(this.imageCanceledCount));
            this.procedure.addStatistic("network", Integer.valueOf(this.networkRequestedCount));
            this.procedure.addStatistic("networkOnRequest", Integer.valueOf(this.networkRequestedCount));
            this.procedure.addStatistic("networkSuccessCount", Integer.valueOf(this.networkSuccessCount));
            this.procedure.addStatistic("networkFailedCount", Integer.valueOf(this.networkFailedCount));
            this.procedure.addStatistic("networkCanceledCount", Integer.valueOf(this.networkCanceledCount));
            this.procedure.addStatistic("renderFrameCount", Integer.valueOf(this.page.getFrameMetricsCount()));
            this.procedure.addStatistic("dropRenderFrameCount", Integer.valueOf(this.page.getFrameMetricsDropCount()));
            this.procedure.addStatistic("scrollRenderFrameCount", Integer.valueOf(this.page.getScrollFrameMetricsCount()));
            this.procedure.addStatistic("blockRenderFrameCount", Integer.valueOf(this.page.getBlockFrameMetricsCount()));
            this.procedure.addStatistic("frozenRenderFrameCount", Integer.valueOf(this.page.getFrozenFrameMetricsCount()));
            this.procedure.addStatistic("mainBlockFrameCauses", parseMap2JsonObject(this.page.getMainBlockFrameCauses()));
            this.procedure.addStatistic("importantBlockFrameCauses", parseMap2JsonObject(this.page.getImportantBlockFrameCauses()));
            this.procedure.addStatistic("mainThreadBlock", Integer.valueOf(this.mainThreadBlockCount));
            this.procedure.addStatistic("totalTrafficRxBytes", Long.valueOf(this.totalTraffic[0]));
            this.procedure.addStatistic("totalTrafficTxBytes", Long.valueOf(this.totalTraffic[1]));
            this.procedure.addStatistic("blocking-gc-count", Long.valueOf(this.blockingGcCount));
            this.procedure.addStatistic("blocking-gc-time", Long.valueOf(this.blockingGcTime));
            if (DynamicConstants.runtimeFlag) {
                try {
                    for (Map.Entry<String, Long> entry : this.maxRuntimeRecord.entrySet()) {
                        this.runtimeInfo.put(entry.getKey(), entry.getValue());
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                this.procedure.addProperty("runtimeInfo", this.runtimeInfo);
            }
            this.procedure.stage("procedureEndTime", TimeUtils.currentTimeMillis());
            this.procedure.end();
        }
        resetCached();
    }

    public final JSONObject parseMap2JsonObject(Map map) {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Object obj : map.keySet()) {
                jSONObject.put(String.valueOf(obj), map.get(obj));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Override // com.taobao.monitor.procedure.IPage.PageBeginStandard
    public void onPageClickTime(long j) {
        DataLoggerUtils.log("PageProcessor", "onPageClickTime", Long.valueOf(j));
        this.procedure.stage("clickTime", j);
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageRenderStart(long j) {
        DataLoggerUtils.log("PageProcessor", "onPageRenderStart", Long.valueOf(j));
        if (this.isFirstDraw) {
            this.procedure.addProperty("pageInitDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.stage("renderStartTime", j);
            this.isFirstDraw = false;
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageRenderPercent(float f, long j) {
        DataLoggerUtils.log("PageProcessor", "onPageRenderPercent", Float.valueOf(f), Long.valueOf(j));
        if (this.isFirstFullVisible) {
            this.procedure.addProperty("onRenderPercent", Float.valueOf(f));
            this.procedure.addProperty("drawPercentTime", Long.valueOf(j));
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageVisible(long j) {
        DataLoggerUtils.log("PageProcessor", "onPageVisible", Long.valueOf(j));
        if (this.isFirstFullVisible) {
            this.isFirstFullVisible = false;
            this.procedure.addProperty("displayDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.stage("displayedTime", j);
            this.procedure.stage("firstScreenPaint", j);
            if (!this.isFirstSession || TextUtils.isEmpty(UTSessionProxy.getInstance().getUtsid())) {
                return;
            }
            this.procedure.addProperty("utSession", UTSessionProxy.getInstance().getUtsid());
            this.isFirstSession = false;
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageCustomVisible(long j) {
        this.procedure.stage("customFirstScreenPaint", j);
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageInteractive(long j) {
        DataLoggerUtils.log("PageProcessor", "onPageInteractive", Long.valueOf(j));
        if (this.isFirstFullUsable) {
            this.isFirstFullUsable = false;
            this.lastPageRenderError = 0;
            this.procedure.addProperty("interactiveDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.addProperty("loadDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.stage("interactiveTime", j);
            this.procedure.addProperty("errorCode", 0);
            this.procedure.addStatistic("totalRx", Long.valueOf(this.totalTraffic[0]));
            this.procedure.addStatistic("totalTx", Long.valueOf(this.totalTraffic[1]));
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageLoadError(int i) {
        DataLoggerUtils.log("PageProcessor", "onPageLoadError", Integer.valueOf(i));
        if (this.lastPageRenderError == 1) {
            this.procedure.addProperty("errorCode", Integer.valueOf(i));
            this.lastPageRenderError = i;
        }
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.BackgroundChangedListener
    public void onChanged(int i, long j) {
        DataLoggerUtils.log("PageProcessor", "onChanged", Integer.valueOf(i), Long.valueOf(j));
        if (i == 1) {
            HashMap map = new HashMap(1);
            map.put("timestamp", Long.valueOf(j));
            this.procedure.event("foreground2Background", map);
        } else {
            HashMap map2 = new HashMap(1);
            map2.put("timestamp", Long.valueOf(j));
            this.procedure.event("background2Foreground", map2);
        }
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationLowMemoryDispatcher.LowMemoryListener
    public void onLowMemory() {
        HashMap map = new HashMap(1);
        map.put("timestamp", Long.valueOf(TimeUtils.currentTimeMillis()));
        this.procedure.event("onLowMemory", map);
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onKey(Activity activity, KeyEvent keyEvent, long j) {
        if (ViewUtils.inOneActivity(activity, this.page.getPageRootView())) {
            int action = keyEvent.getAction();
            int keyCode = keyEvent.getKeyCode();
            if (action == 0) {
                if (keyCode == 4 || keyCode == 3) {
                    HashMap map = new HashMap(2);
                    map.put("timestamp", Long.valueOf(j));
                    map.put("key", Integer.valueOf(keyEvent.getKeyCode()));
                    this.procedure.event("keyEvent", map);
                }
            }
        }
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onTouch(Activity activity, int i, float f, float f2, long j) {
        if (ViewUtils.inOneActivity(activity, this.page.getPageRootView())) {
            if (this.isFirstTouch) {
                this.procedure.stage("firstInteractiveTime", j);
                this.procedure.addProperty("firstInteractiveDuration", Long.valueOf(j - this.loadStartTime));
                this.isFirstTouch = false;
            }
            List<String> list = linksPage;
            list.clear();
            list.add(PageUtils.getSimpleName(activity));
            GlobalStats.lastValidPage = PageUtils.getSimpleName(activity);
            GlobalStats.lastValidTime = j;
        }
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void batteryChanged(float f, int i, int i2) {
        DeviceRuntimeInfo.lastPlugged = i;
        if (i > 0) {
            this.procedure.addProperty("plugged", Integer.valueOf(i));
        }
    }
}
