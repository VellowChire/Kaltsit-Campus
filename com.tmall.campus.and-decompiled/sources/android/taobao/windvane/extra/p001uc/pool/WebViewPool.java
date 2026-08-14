package android.taobao.windvane.extra.p001uc.pool;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.export.adapter.IAPMAdapter;
import android.taobao.windvane.export.adapter.WVAdapterManager;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.p001uc.WVGlobalState;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.startup.UCInitializerInfo;
import android.taobao.windvane.trace.TraceUtils;
import androidx.annotation.Nullable;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.export.WebView;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.themis.kernel.utils.GlobalContainerOptimizationExp;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class WebViewPool {
    public static volatile Context sApplicationContext;
    public static final LinkedList<WVUCWebView> sWebViewPool = new LinkedList<>();
    public static final AtomicBoolean sInitialized = new AtomicBoolean(false);
    public static CancelableTask sLastTask = null;
    public static boolean sIsFirstPreCreate = true;
    public static final AtomicBoolean sReportedSystemWebViewInitCost = new AtomicBoolean(false);

    @Nullable
    public static WVUCWebView acquirePreCreateWebView(Context context) {
        boolean z;
        WVUCWebView wVUCWebViewPoll = sWebViewPool.poll();
        if (wVUCWebViewPoll != null) {
            Context context2 = wVUCWebViewPoll.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context);
            }
            z = true;
        } else {
            z = false;
        }
        RVLLog.build(RVLLevel.Info, "Themis/Performance/Render").event("acquire").append("type", "webview").append("hitCache", Boolean.valueOf(z)).done();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("hitCache", (Object) Boolean.valueOf(z));
        AppMonitorUtil.commitSuccess("WVWebViewPreCreate", jSONObject.toJSONString());
        preCreateWebViewWithDelay(WVCommonConfig.commonConfig.webViewCreateDelayTimeMs, true);
        return wVUCWebViewPoll;
    }

    public static void preCreateWebView() {
        Long lValueOf;
        Long lValueOf2;
        if (sApplicationContext == null) {
            return;
        }
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enablePreCreateWebView) {
            int i = wVCommonConfigData.webViewPoolSizeLimit;
            if (i <= 0) {
                i = 1;
            }
            LinkedList<WVUCWebView> linkedList = sWebViewPool;
            if (linkedList.size() < i && WVCore.getInstance().isUCSupport()) {
                boolean zUrlHasBeenLoaded = WVGlobalState.urlHasBeenLoaded();
                long jUptimeMillis = SystemClock.uptimeMillis();
                boolean z = sIsFirstPreCreate;
                if (z) {
                    UCInitializerInfo.getInstance().markStage(11);
                }
                sIsFirstPreCreate = false;
                MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(sApplicationContext);
                TraceUtils.beginSection("WVUCWebView#preCreateWebView");
                final WVUCWebView wVUCWebView = new WVUCWebView(mutableContextWrapper);
                TraceUtils.endSection();
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                wVUCWebView.setPreCreated(true);
                if (zUrlHasBeenLoaded) {
                    linkedList.push(wVUCWebView);
                    lValueOf = null;
                    lValueOf2 = null;
                } else {
                    lValueOf = Long.valueOf(SystemClock.uptimeMillis());
                    wVUCWebView.setWebViewClient(new WVUCWebViewClient(mutableContextWrapper) { // from class: android.taobao.windvane.extra.uc.pool.WebViewPool.2
                        @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
                        public void onPageFinished(WebView webView, String str) {
                            TraceUtils.beginSection("WVUCWebView#preCreateWebView#onPageFinished");
                            super.onPageFinished(webView, str);
                            RVLLog.build(RVLLevel.Info, "Themis/Performance/Render").event("onPageFinished").done();
                            WebViewPool.preCreateWebView();
                            try {
                                wVUCWebView.destroy();
                            } catch (Exception e) {
                                RVLLog.build(RVLLevel.Error, "Themis/Performance/Render").event("destroy").append("error", e.getMessage()).done();
                            }
                            TraceUtils.endSection();
                        }
                    });
                    TraceUtils.beginSection("WVUCWebView#preCreateWebView#loadDataWithBaseURL");
                    wVUCWebView.loadDataWithBaseURL(null, "<!DOCTYPE html>\n<html lang=\"en\">\n  <head>\n    <meta charset=\"UTF-8\" />\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />\n    <title>Document</title>\n  </head>\n  <script>\n    console.log(\"hello world\");\n  </script>\n  <body></body>\n</html>\n", "text/html", SymbolExpUtil.CHARSET_UTF8, null);
                    TraceUtils.endSection();
                    lValueOf2 = Long.valueOf(SystemClock.uptimeMillis());
                }
                wVUCWebView.getWebViewContext().setPreCreateInfo(new PreCreateInfo(jUptimeMillis, jUptimeMillis2, z, lValueOf, lValueOf2));
                RVLLog.build(RVLLevel.Info, "Themis/Performance/Render").event("preCreate").append("createCost", Long.valueOf(jUptimeMillis2 - jUptimeMillis)).append("loadUrlCost", Long.valueOf((lValueOf == null || lValueOf2 == null) ? 0L : lValueOf2.longValue() - lValueOf.longValue())).append("isFirstCreate", Boolean.valueOf(z)).append("type", "webview").append("urlHasBeenLoaded", Boolean.valueOf(zUrlHasBeenLoaded)).done();
                if (z) {
                    UCInitializerInfo.getInstance().markStage(12);
                    reportWebViewCreateInfo();
                }
            }
        }
    }

    public static void preCreateWebViewWithDelay(long j, boolean z) {
        if (j < 0) {
            return;
        }
        if (z) {
            try {
                CancelableTask cancelableTask = sLastTask;
                if (cancelableTask != null) {
                    cancelableTask.cancel();
                }
            } catch (Exception e) {
                RVLLog.build(RVLLevel.Error, "Themis/Performance/Render").event("preCreate").append("error", e.getMessage()).done();
                return;
            }
        }
        CancelableTask cancelableTask2 = new CancelableTask() { // from class: android.taobao.windvane.extra.uc.pool.WebViewPool.3
            @Override // android.taobao.windvane.extra.p001uc.pool.CancelableTask
            public void doRun() {
                WebViewPool.preCreateWebView();
            }

            @Override // android.taobao.windvane.extra.p001uc.pool.CancelableTask
            public void onCancel() {
                RVLLog.build(RVLLevel.Info, "Themis/Performance/Render").event(EventBusEnum.ResultType.RESULT_CANCEL).done();
            }
        };
        sLastTask = cancelableTask2;
        if (j == 0 && GlobalContainerOptimizationExp.enable(sApplicationContext) && Thread.currentThread() == Looper.getMainLooper().getThread()) {
            cancelableTask2.run();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(cancelableTask2, j);
        }
    }

    public static void reportWebViewCreateInfo() {
        try {
            IAPMAdapter iAPMAdapter = (IAPMAdapter) WVAdapterManager.getInstance().getAdapter(IAPMAdapter.class);
            if (iAPMAdapter != null) {
                iAPMAdapter.addStage(null, "H5_ucParamStart", UCInitializerInfo.getInstance().getStage(14));
                iAPMAdapter.addStage(null, "H5_ucParamEnd", UCInitializerInfo.getInstance().getStage(15));
                iAPMAdapter.addStage(null, "H5_beforeInit", UCInitializerInfo.getInstance().getStage(13));
                iAPMAdapter.addStage(null, "H5_extractStart", UCInitializerInfo.getInstance().getStage(3));
                iAPMAdapter.addStage(null, "H5_extractFinish", UCInitializerInfo.getInstance().getStage(4));
                iAPMAdapter.addStage(null, "H5_dexReady", UCInitializerInfo.getInstance().getStage(5));
                iAPMAdapter.addStage(null, "H5_nativeReady", UCInitializerInfo.getInstance().getStage(6));
                iAPMAdapter.addStage(null, "H5_initSuccess", UCInitializerInfo.getInstance().getStage(7));
                iAPMAdapter.addStage(null, "H5_precreateTaskScheduled", UCInitializerInfo.getInstance().getStage(16));
                iAPMAdapter.addStage(null, "H5_firstPreCreateStart", UCInitializerInfo.getInstance().getStage(11));
                iAPMAdapter.addStage(null, "H5_firstPreCreateEnd", UCInitializerInfo.getInstance().getStage(12));
            }
        } catch (Throwable unused) {
        }
    }
}
