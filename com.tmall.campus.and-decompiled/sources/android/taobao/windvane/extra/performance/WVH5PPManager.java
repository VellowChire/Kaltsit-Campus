package android.taobao.windvane.extra.performance;

import android.annotation.TargetApi;
import android.os.SystemClock;
import android.taobao.windvane.WVPerformanceManager;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.exp.GlobalExperimentManager;
import android.taobao.windvane.export.adapter.IAPMAdapter;
import android.taobao.windvane.export.adapter.WVAdapterManager;
import android.taobao.windvane.export.webview.IWebViewPageModel;
import android.taobao.windvane.extra.core.WVRunningCoreInfo;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.pool.PreCreateInfo;
import android.taobao.windvane.extra.performance2.IPerformance;
import android.taobao.windvane.jsbridge.APMUtils;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.startup.UCInitializerInfo;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.DeviceUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.utils.TimeUtils;
import android.taobao.windvane.webview.IPreRenderWebView;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.p1574uc.webview.export.WebView;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVH5PPManager {
    public String errorCode;
    public String errorMessage;
    public long h5_PP_T1;
    public long h5_PP_T1_uptime;
    public long h5_PP_TTI;
    public long h5_PP_initEnd;
    public long h5_PP_initEnd_uptime;
    public long h5_PP_initStart;
    public long h5_PP_initStart_uptime;
    public long h5_PP_loadRequest;
    public long h5_PP_loadRequest_uptime;
    public long h5_PP_startLoad;
    public long h5_PP_startLoad_uptime;
    public String h5_sys_core_version;
    public String htmlUrl;
    public int htmlZCacheState;
    public WVPagePerformance pagePerformance;
    public IWVWebView webView;
    public boolean webViewPreCreated = false;

    public WVH5PPManager(IWVWebView iWVWebView) {
        this.webView = iWVWebView;
    }

    public void setWebViewPreCreated(boolean z) {
        this.webViewPreCreated = z;
    }

    public String jsCodeForUserPP() {
        return "javascript:(function(){var observer=new PerformanceObserver(function(list,obj){for(var entry of list.getEntries()){if(entry.entryType=='paint'&&entry.name=='first-paint'){console.log('hybrid://WVPerformance:FP/receiveFPTime?{\"time\":'+entry.startTime+'}')}if(entry.entryType=='longtask'){console.log('hybrid://WVPerformance:TTI/receiveTTITime?{\"time\":'+(entry.startTime+entry.duration)+'}')}}});observer.observe({entryTypes:['longtask','paint']})})()";
    }

    public void receiveFPTime(long j) {
        WVPagePerformance wVPagePerformance = this.pagePerformance;
        if (wVPagePerformance == null) {
            return;
        }
        wVPagePerformance.setH5_PP_FP(j);
    }

    public void receiveTTITime(long j) {
        if (j - this.h5_PP_TTI <= 5000) {
            this.h5_PP_TTI = j;
        }
    }

    public void receiveHtmlZCacheState(int i, String str) {
        String str2 = this.htmlUrl;
        if (str2 != null && str2.equals(str)) {
            this.htmlZCacheState = i;
        }
    }

    public void receiveHtmlUrl(String str) {
        this.htmlUrl = str;
    }

    public void webViewDidStartInit() {
        this.h5_PP_initStart = System.currentTimeMillis();
        this.h5_PP_initStart_uptime = SystemClock.uptimeMillis();
    }

    public void webViewDidFinishInit() {
        this.h5_PP_initEnd = System.currentTimeMillis();
        this.h5_PP_initEnd_uptime = SystemClock.uptimeMillis();
    }

    public void pageDidLoadRequest() {
        this.h5_PP_loadRequest = System.currentTimeMillis();
        this.h5_PP_loadRequest_uptime = SystemClock.uptimeMillis();
    }

    public void pageDidStartLoad() {
        WVPagePerformance wVPagePerformance = this.pagePerformance;
        if (wVPagePerformance != null) {
            wVPagePerformance.setH5_PP_TTI(this.h5_PP_TTI);
            this.h5_PP_TTI = 0L;
        }
        this.h5_PP_startLoad = System.currentTimeMillis();
        this.h5_PP_startLoad_uptime = SystemClock.uptimeMillis();
    }

    public void pageDidFinishLoad(String str, WebView webView) {
        uploadInfo();
        WVPagePerformance wVPagePerformance = new WVPagePerformance();
        this.pagePerformance = wVPagePerformance;
        wVPagePerformance.setH5_PP_startLoad(this.h5_PP_startLoad);
        this.pagePerformance.setH5_PP_startLoad_uptime(this.h5_PP_startLoad_uptime);
        this.pagePerformance.setH5_PP_finishLoad(System.currentTimeMillis());
        this.pagePerformance.setH5_PP_finishLoad_uptime(SystemClock.uptimeMillis());
        this.pagePerformance.setUrl(str);
        this.pagePerformance.setH5_PP_T1(this.h5_PP_T1);
        this.pagePerformance.setH5_PP_T1_uptime(this.h5_PP_T1_uptime);
        this.pagePerformance.setH5_PP_errorCode(this.errorCode);
        this.pagePerformance.setH5_PP_errorMessage(this.errorMessage);
        this.pagePerformance.setH5_Core_Type_Str(getH5CoreTypeString(webView.getCurrentViewCoreType()));
        this.pagePerformance.setH5_Core_Type(webView.getCurrentViewCoreType());
        takeW3CPP();
        this.pagePerformance.setH5_PP_isFinished(true);
        WVCommonConfig.getInstance();
        if (!WVCommonConfig.commonConfig.uploadPPAfterJs) {
            uploadPPInfo(webView);
        }
        this.errorCode = null;
        this.errorMessage = null;
    }

    public void uploadPPInfo(View view) {
        uploadToNativeApm(view);
    }

    public final String getH5CoreTypeString(int i) {
        if (i == 2) {
            return "Sys";
        }
        return "U4";
    }

    public void recordFSP(long j) {
        WVPagePerformance wVPagePerformance = this.pagePerformance;
        if (wVPagePerformance == null) {
            return;
        }
        wVPagePerformance.setH5_PP_FSP(j);
        this.pagePerformance.setH5_PP_FSP_uptime(TimeUtils.generateUptimeFromCurrentTime(j));
    }

    public void recordUCT1(long j) {
        this.h5_PP_T1 = j;
        this.h5_PP_T1_uptime = TimeUtils.generateUptimeFromCurrentTime(j);
    }

    public void recordUCT2(long j) {
        WVPagePerformance wVPagePerformance = this.pagePerformance;
        if (wVPagePerformance == null) {
            return;
        }
        wVPagePerformance.setH5_PP_T2(j);
        this.pagePerformance.setH5_PP_T2_uptime(TimeUtils.generateUptimeFromCurrentTime(j));
    }

    public void setH5SysCoreVersion(String str) {
        this.h5_sys_core_version = str;
    }

    @TargetApi(7)
    public final void takeW3CPP() {
        if (this.pagePerformance == null) {
            return;
        }
        this.webView.evaluateJavascript("(function(performance){var timing=performance&&performance.timing;return timing&&JSON.stringify({ns:timing.navigationStart,fs:timing.fetchStart,rs:timing.requestStart,re:timing.responseEnd,dl:timing.domLoading,dc:timing.domComplete,ds:timing.domContentLoadedEventStart,ls:timing.loadEventStart,le:timing.loadEventEnd})})(window.performance)", new ValueCallback<String>() { // from class: android.taobao.windvane.extra.performance.WVH5PPManager.1
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str) {
                if (TextUtils.isEmpty(str)) {
                    str = "{}";
                }
                if (str.startsWith("\"") && str.endsWith("\"")) {
                    str = str.substring(1, str.length() - 1);
                }
                try {
                    JSONObject jSONObject = new JSONObject(str.replace("\\", ""));
                    WVH5PPManager.this.pagePerformance.setH5_PP_navigationStart(jSONObject.optLong(NotificationStyle.NOTIFICATION_STYLE));
                    WVH5PPManager.this.pagePerformance.setH5_PP_fetchStart(jSONObject.optLong("fs"));
                    WVH5PPManager.this.pagePerformance.setH5_PP_responseEnd(jSONObject.optLong("re"));
                    WVH5PPManager.this.pagePerformance.setH5_PP_domContentLoadedEventStart(jSONObject.optLong("ds"));
                    WVH5PPManager.this.pagePerformance.setH5_PP_loadEventStart(jSONObject.optLong("ls"));
                    WVH5PPManager.this.pagePerformance.setH5_PP_loadEventEnd(jSONObject.optLong("le"));
                    WVH5PPManager.this.pagePerformance.setH5_PP_requestStart(jSONObject.optLong("rs"));
                    WVH5PPManager.this.pagePerformance.setH5_PP_domLoading(jSONObject.optLong("dl"));
                    WVH5PPManager.this.pagePerformance.setH5_PP_domComplete(jSONObject.optLong("dc"));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                if (WVH5PPManager.this.webView instanceof View) {
                    WVCommonConfig.getInstance();
                    if (WVCommonConfig.commonConfig.uploadPPAfterJs) {
                        WVH5PPManager wVH5PPManager = WVH5PPManager.this;
                        wVH5PPManager.uploadPPInfo((View) wVH5PPManager.webView);
                    }
                }
            }
        });
    }

    public void pageDidFailLoadWithError(String str, String str2) {
        this.errorCode = str;
        this.errorMessage = str2;
    }

    public void uploadInfo() {
        if (this.pagePerformance == null) {
            return;
        }
        uploadHSCInfo();
        if (WVPerformanceManager.getInstance().getConfig().isOpenH5PP() && !WVPerformanceManager.getInstance().getConfig().isOpenH5_2()) {
            Log.i("H5PP", "URL: " + this.pagePerformance.getUrl());
            Log.i("H5PP", "isFinished: " + this.pagePerformance.getH5_PP_isFinished());
            Log.i("H5PP", "errorCode: " + this.pagePerformance.getH5_PP_errorCode());
            Log.i("H5PP", "errorMessage: " + this.pagePerformance.getH5_PP_errorMessage());
            Log.i("H5PP", "initStart: " + this.h5_PP_initStart);
            Log.i("H5PP", "initEnd: " + this.h5_PP_initEnd);
            Log.i("H5PP", "loadRequest: " + this.h5_PP_loadRequest);
            Log.i("H5PP", "startLoad: " + this.pagePerformance.getH5_PP_startLoad());
            Log.i("H5PP", "navigationStart: " + this.pagePerformance.getH5_PP_navigationStart());
            Log.i("H5PP", "fetchStart: " + this.pagePerformance.getH5_PP_fetchStart());
            Log.i("H5PP", "responseEnd: " + this.pagePerformance.getH5_PP_responseEnd());
            Log.i("H5PP", "domContentLoadedEventStart: " + this.pagePerformance.getH5_PP_domContentLoadedEventStart());
            Log.i("H5PP", "loadEventStart: " + this.pagePerformance.getH5_PP_loadEventStart());
            Log.i("H5PP", "loadEventEnd: " + this.pagePerformance.getH5_PP_loadEventEnd());
            Log.i("H5PP", "firstPaint: " + this.pagePerformance.getH5_PP_FP());
            Log.i("H5PP", "firstScreenPaint: " + this.pagePerformance.getH5_PP_FSP());
            Log.i("H5PP", "timeToInteractive: " + this.pagePerformance.getH5_PP_TTI());
            Log.i("H5PP", "T1: " + this.pagePerformance.getH5_PP_T1());
            Log.i("H5PP", "T2: " + this.pagePerformance.getH5_PP_T2());
            Log.i("H5PP", "finishLoad: " + this.pagePerformance.getH5_PP_finishLoad());
        }
    }

    public final void uploadHSCInfo() {
        if (WVMonitorService.getWvPerformanceMonitorInterface() != null) {
            WVMonitorService.getWvPerformanceMonitorInterface().recordFSP(this.pagePerformance.getUrl(), this.pagePerformance.getH5_PP_T2() - this.h5_PP_loadRequest);
            WVMonitorService.getWvPerformanceMonitorInterface().recordTTI(this.pagePerformance.getUrl(), this.h5_PP_TTI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void uploadToNativeApm(View view) {
        try {
            if ((view instanceof IPerformance) && ((IPerformance) view).isPreInit()) {
                return;
            }
            if ((view instanceof IPreRenderWebView) && ((IPreRenderWebView) view).isPreRender()) {
                return;
            }
            if (!WVCommonConfig.commonConfig.enableRefactorPageModel && !APMUtils.enableReportApm(view)) {
                TaoLog.m19e("H5PP", "enableReportApm is false");
                return;
            }
            IAPMAdapter iAPMAdapter = (IAPMAdapter) WVAdapterManager.getInstance().getAdapter(IAPMAdapter.class);
            if (iAPMAdapter != null) {
                if (view instanceof WVUCWebView) {
                    IWebViewPageModel webViewPageModel = ((WVUCWebView) view).getWebViewContext().getWebViewPageModel();
                    webViewPageModel.onProperty("H5_URL", this.pagePerformance.getUrl());
                    webViewPageModel.onProperty("H5_process", CommonUtils.getProcessName(GlobalConfig.context));
                    webViewPageModel.onProperty("H5_isFinished", Boolean.valueOf(this.pagePerformance.getH5_PP_isFinished()));
                    webViewPageModel.onProperty("H5_errorCode", this.pagePerformance.getH5_PP_errorCode());
                    webViewPageModel.onProperty("H5_errorMessage", this.pagePerformance.getH5_PP_errorMessage());
                    webViewPageModel.onProperty("H5_htmlZCacheState", Integer.valueOf(this.htmlZCacheState));
                    webViewPageModel.onProperty("H5_coreType", Integer.valueOf(this.pagePerformance.getH5_Core_Type()));
                    webViewPageModel.onProperty("H5_coreTypeStr", this.pagePerformance.getH5_Core_Type_Str());
                    webViewPageModel.onProperty("H5_sysCoreVersion", this.h5_sys_core_version);
                    webViewPageModel.onProperty("H5_isPreCreatedWebView", Boolean.valueOf(this.webViewPreCreated));
                    String coreVersion = WVRunningCoreInfo.getCoreVersion();
                    if (coreVersion != null) {
                        webViewPageModel.onProperty("H5_sdkCoreVersion", coreVersion);
                    }
                    try {
                        webViewPageModel.onProperty("H5_deviceScore", Integer.valueOf(DeviceUtils.getDeviceScore()));
                        for (Map.Entry<String, String> entry : GlobalExperimentManager.getAllFeatureDetails().entrySet()) {
                            if (entry != null) {
                                webViewPageModel.onPropertyIfAbsent(entry.getKey(), entry.getValue());
                            }
                        }
                    } catch (Exception unused) {
                    }
                    PreCreateInfo preCreateInfo = ((WVUCWebView) view).getWebViewContext().getPreCreateInfo();
                    if (preCreateInfo != null) {
                        webViewPageModel.onStageIfAbsent("H5_preCreateStart", preCreateInfo.getCreateStartTime());
                        webViewPageModel.onStageIfAbsent("H5_preCreateEnd", preCreateInfo.getCreateEndTime());
                        webViewPageModel.onPropertyIfAbsent("H5_isFirstCreate", Boolean.valueOf(preCreateInfo.getIsFirst()));
                        if (preCreateInfo.getLoadUrlStartTime() != null) {
                            webViewPageModel.onStageIfAbsent("H5_preCreateLoadUrlStart", preCreateInfo.getLoadUrlStartTime().longValue());
                        }
                        if (preCreateInfo.getLoadUrlEndTime() != null) {
                            webViewPageModel.onStageIfAbsent("H5_preCreateLoadUrlEnd", preCreateInfo.getLoadUrlEndTime().longValue());
                        }
                    }
                }
                stageIfNonZero(iAPMAdapter, view, "H5_initStart", this.h5_PP_initStart_uptime);
                stageIfNonZero(iAPMAdapter, view, "H5_initEnd", this.h5_PP_initEnd_uptime);
                stageIfNonZero(iAPMAdapter, view, "H5_loadRequest", this.h5_PP_loadRequest_uptime);
                stageIfNonZero(iAPMAdapter, view, "H5_startLoad", this.pagePerformance.getH5_PP_startLoad_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_navigationStart", this.pagePerformance.getH5_PP_navigationStart_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_fetchStart", this.pagePerformance.getH5_PP_fetchStart_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_responseEnd", this.pagePerformance.getH5_PP_responseEnd_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_domLoading", this.pagePerformance.h5_PP_domLoading_uptime);
                stageIfNonZero(iAPMAdapter, view, "H5_domContentLoadedEventStart", this.pagePerformance.getH5_PP_domContentLoadedEventStart_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_loadEventStart", this.pagePerformance.getH5_PP_loadEventStart_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_loadEventEnd", this.pagePerformance.getH5_PP_loadEventEnd_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_firstPaint", this.pagePerformance.getH5_PP_FP_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_firstScreenPaint", this.pagePerformance.getH5_PP_FSP_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_timeToInteractive", this.pagePerformance.getH5_PP_TTI_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_finishLoad", this.pagePerformance.getH5_PP_finishLoad_uptime());
                stageIfNonZero(iAPMAdapter, view, "H5_coreInitStart", UCInitializerInfo.getInstance().getStage(0));
                stageIfNonZero(iAPMAdapter, view, "H5_coreInitSuccess", UCInitializerInfo.getInstance().getStage(7));
                stageIfNonZero(iAPMAdapter, view, "H5_coreInitFail", UCInitializerInfo.getInstance().getStage(8));
                stageIfNonZero(iAPMAdapter, view, "ucRenderProcessReady", UCInitializerInfo.getInstance().getStage(9));
                stageIfNonZero(iAPMAdapter, view, "ucGpuProcessReady", UCInitializerInfo.getInstance().getStage(10));
                stageIfNonZero(iAPMAdapter, view, "H5_firstPreCreateStart", UCInitializerInfo.getInstance().getStage(11));
                stageIfNonZero(iAPMAdapter, view, "H5_firstPreCreateEnd", UCInitializerInfo.getInstance().getStage(12));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void stageIfNonZero(@NonNull IAPMAdapter iAPMAdapter, View view, String str, long j) {
        if (j <= 0 || !(view instanceof WVUCWebView)) {
            return;
        }
        IWebViewPageModel webViewPageModel = ((WVUCWebView) view).getWebViewContext().getWebViewPageModel();
        if ("H5_navigationStart".equals(str)) {
            webViewPageModel.onStageIfAbsent("H5_first_navigationStart", j);
        }
        webViewPageModel.onStage(str, j);
    }
}
