package android.taobao.windvane.jsbridge;

import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.p003id.InterfaceC0121ID;
import android.taobao.windvane.thread.WVThreadFactory;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.ali.user.mobile.rpc.ApiConstants;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.io.Serializable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVBridgeEngine implements Serializable, InterfaceC0121ID {
    private static final String FAILURE_CALLBACK_PREFIX = "javascript:window.__windvane__&&window.__windvane__.onFailure&&window.__windvane__.onFailure";
    private static final String SUCCESS_CALLBACK_PREFIX = "javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess";
    public static String WINDVANE_CORE_JS = "(function(f){try{if(f.__windvane__.nativeCall&&!f.__windvane__.call){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"});console.log('{\"WVReport.HY_TIMEOUT\":\"'+k+'\",\"name\":\"'+i+'\",\"param\":\"'+m+'\",\"url\":\"'+location.href+'\"}');},k);}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);" + MegaBridgeJS.getMegaBridgeJS();
    private static ExecutorService sExecutors;
    private IWVWebView mWebview;
    private String pid;
    private String uid;

    public WVBridgeEngine(IWVWebView iWVWebView) {
        this.mWebview = null;
        this.pid = "";
        this.uid = "";
        if (!WVCommonConfig.commonConfig.useNewWindvaneCoreJs) {
            WINDVANE_CORE_JS = "(function(f){try{if(f.__windvane__.nativeCall&&!f.__windvane__.call){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"})},k)}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);" + MegaBridgeJS.getMegaBridgeJS();
        }
        this.mWebview = iWVWebView;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new WVThreadFactory("WVBridgeEngine"));
        sExecutors = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public WVBridgeEngine(IWVWebView iWVWebView, InterfaceC0121ID interfaceC0121ID) {
        this(iWVWebView);
        this.pid = interfaceC0121ID.getCurId();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new WVThreadFactory("WVBridgeEngine"));
        sExecutors = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public void nativeCall(final String str, String str2, final String str3, final String str4) {
        final WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit != null && strArrSplit.length == 2) {
            wVCallMethodContext.objectName = strArrSplit[0];
            wVCallMethodContext.methodName = strArrSplit[1];
            wVCallMethodContext.webview = this.mWebview;
            wVCallMethodContext.token = str3;
            wVCallMethodContext.params = str2;
            if (TextUtils.isEmpty(str2)) {
                wVCallMethodContext.params = "{}";
            }
            TaoLog.m22i("WVJsBridge", "new bridge, reqId=[" + str3 + "]");
            if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
                IWVWebView iWVWebView = this.mWebview;
                if (iWVWebView instanceof InterfaceC0121ID) {
                    String curId = ((InterfaceC0121ID) iWVWebView).getCurId();
                    wVCallMethodContext.setPid(curId);
                    try {
                        RVLLog.build(RVLLevel.Info, "Bridge").event("invoke", wVCallMethodContext.getTraceID()).parentId(curId).append("name", str).append("params", new JSONObject(str2)).done();
                    } catch (Exception unused) {
                        TaoLog.m19e("WVBridgeEngine", " invoke JOSNObject error");
                    }
                }
            }
            wVCallMethodContext.succeedCallBack = new IExtJsApiSuccessCallBack() { // from class: android.taobao.windvane.jsbridge.WVBridgeEngine.1
                @Override // android.taobao.windvane.jsbridge.IJsApiSucceedCallBack
                public void succeed(String str5) {
                    succeed(str5, false);
                }

                @Override // android.taobao.windvane.jsbridge.IExtJsApiSuccessCallBack
                public void successAndKeepAlive(String str5) {
                    succeed(str5, true);
                }

                public final void succeed(String str5, boolean z) {
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "{}";
                    }
                    String jsonString = WVBridgeEngine.this.formatJsonString(str5);
                    if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
                        WVBridgeEngine.this.onSuccessLogger(str, str3, wVCallMethodContext, jsonString);
                    }
                    WVBridgeEngine.this.valuateJavascriptOnUiThread(WVBridgeEngine.this.getCallbackJs(true, str3, jsonString, z));
                }
            };
            wVCallMethodContext.failedCallBack = new IExtJsApiFailedCallBack() { // from class: android.taobao.windvane.jsbridge.WVBridgeEngine.2
                @Override // android.taobao.windvane.jsbridge.IExtJsApiFailedCallBack
                public void failAndKeepAlive(String str5) {
                    fail(str5, true);
                }

                @Override // android.taobao.windvane.jsbridge.IJsApiFailedCallBack
                public void fail(String str5) {
                    fail(str5, false);
                }

                public final void fail(String str5, boolean z) {
                    JSONObject jSONObject;
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "{}";
                    }
                    String jsonString = WVBridgeEngine.this.formatJsonString(str5);
                    WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
                    if (wVCommonConfigData.enableAddRiverLogger) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(jsonString);
                            String string = jSONObject2.getString("ret");
                            if (string.startsWith("HY_") || string.startsWith("WX_")) {
                                string = string.substring(3);
                            }
                            RVLBuilder rVLBuilderParentId = RVLLog.build(RVLLevel.Info, "Bridge").event("callback", wVCallMethodContext.getTraceID()).parentId(wVCallMethodContext.getPId());
                            rVLBuilderParentId.append("name", str).error(string, "").append("status", string);
                            if (wVCommonConfigData.enableRiverLoggerBridgeInfo && (jSONObject = jSONObject2.getJSONObject(ApiConstants.ApiField.INFO)) != null) {
                                rVLBuilderParentId.append(ApiConstants.ApiField.INFO, jSONObject);
                            }
                            if (RVLLog.getLogLevel().value >= RVLLevel.Debug.value) {
                                rVLBuilderParentId.append("result", jSONObject2.getJSONObject("data"));
                            }
                            rVLBuilderParentId.done();
                        } catch (Exception unused2) {
                            TaoLog.m19e("WVBridgeEngine", " log fail because of JOSNObject error");
                        }
                    }
                    WVBridgeEngine.this.valuateJavascriptOnUiThread(WVBridgeEngine.this.getCallbackJs(false, str3, jsonString, z));
                }
            };
            if (needVerification(wVCallMethodContext)) {
                if (WVCommonConfig.commonConfig.enableFixNativeCallVerification) {
                    final IWVWebView iWVWebView2 = this.mWebview;
                    if (iWVWebView2 != null) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: android.taobao.windvane.jsbridge.WVBridgeEngine.3
                            @Override // java.lang.Runnable
                            public void run() {
                                WVJsBridge.getInstance().callMethod(wVCallMethodContext, iWVWebView2.getUrl());
                            }
                        });
                        return;
                    }
                    return;
                }
                sExecutors.submit(new Runnable() { // from class: android.taobao.windvane.jsbridge.WVBridgeEngine.4
                    @Override // java.lang.Runnable
                    public void run() {
                        WVJsBridge.getInstance().callMethod(wVCallMethodContext, str4);
                    }
                });
                return;
            }
            wVCallMethodContext.forceRunOnUIThread = false;
            sExecutors.submit(new Runnable() { // from class: android.taobao.windvane.jsbridge.WVBridgeEngine.5
                @Override // java.lang.Runnable
                public void run() {
                    WVJsBridge.aftercallMethod(wVCallMethodContext, null);
                }
            });
            return;
        }
        WVResult wVResult = new WVResult();
        wVResult.setResult("HY_NO_HANDLER");
        new WVCallBackContext(this.mWebview, str3, "", "", null, null).error(wVResult);
    }

    public static boolean needVerification(WVCallMethodContext wVCallMethodContext) {
        return (WVCommonConfig.commonConfig.enableSkipVerification && wVCallMethodContext != null && "powermsg".equals(wVCallMethodContext.objectName) && "sendMessageByStream".equals(wVCallMethodContext.methodName)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSuccessLogger(String str, String str2, WVCallMethodContext wVCallMethodContext, String str3) {
        try {
            RVLLog.build(RVLLevel.Info, "Bridge").event("callback", wVCallMethodContext.getTraceID()).parentId(wVCallMethodContext.getPId()).append("name", str).append("status", "SUCCESS").done();
        } catch (Exception unused) {
            TaoLog.m19e("WVBridgeEngine", " callback success JOSNObject error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void valuateJavascriptOnUiThread(final String str) {
        runOnUiThread(new Runnable() { // from class: android.taobao.windvane.jsbridge.WVBridgeEngine.6
            @Override // java.lang.Runnable
            public void run() {
                WVBridgeEngine.this.mWebview.evaluateJavascript(str);
            }
        });
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public String version() {
        TaoLog.m19e("WVJSPlugin", "WVJSPlugin __windvane__ version 8.5.0");
        return "8.5.0";
    }

    private void runOnUiThread(Runnable runnable) {
        try {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                IWVWebView iWVWebView = this.mWebview;
                if (iWVWebView != null) {
                    iWVWebView.getView().post(runnable);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCallbackJs(boolean z, String str, String str2, boolean z2) {
        if (z) {
            return "javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess('" + str + "','" + str2 + "'," + z2 + ");";
        }
        return "javascript:window.__windvane__&&window.__windvane__.onFailure&&window.__windvane__.onFailure('" + str + "','" + str2 + "'," + z2 + ");";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatJsonString(String str) {
        if (str.contains("\u2028")) {
            try {
                str = str.replace("\u2028", "\\u2028");
            } catch (Exception unused) {
            }
        }
        if (str.contains("\u2029")) {
            try {
                str = str.replace("\u2029", "\\u2029");
            } catch (Exception unused2) {
            }
        }
        return str.replace("\\", "\\\\").replace(DXBindingXConstant.SINGLE_QUOTE, "\\'");
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public String windVaneCoreJs() {
        if (WVCommonConfig.commonConfig.useOldBridge) {
            return "";
        }
        return WINDVANE_CORE_JS;
    }

    public void updateCurId() {
        this.uid = "" + InterfaceC0121ID.f9id.addAndGet(1);
    }

    @Override // android.taobao.windvane.p003id.InterfaceC0121ID
    public String getCurId() {
        return "NewBridge_" + this.uid;
    }

    public String getPId() {
        return this.pid;
    }

    public void setPid(String str) {
        this.pid = str;
    }
}
