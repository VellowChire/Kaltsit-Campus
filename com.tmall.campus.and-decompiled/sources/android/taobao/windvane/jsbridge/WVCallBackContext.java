package android.taobao.windvane.jsbridge;

import android.os.Looper;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.export.adapter.IAPMAdapter;
import android.taobao.windvane.export.adapter.WVAdapterManager;
import android.taobao.windvane.extra.jsbridge.WVMegaBridgeContext;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.p003id.InterfaceC0121ID;
import android.taobao.windvane.service.WVEventService;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.util.Log;
import com.ali.user.mobile.exception.ErrorCode;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVCallBackContext {
    public String currentUrlFromAsyncChannel;
    public IJsApiFailedCallBack failedCallBack;
    public String instancename;
    public String mCallBackContextUrl;
    public String methodname;
    public String objectname;
    public IJsApiSucceedCallBack succeedCallBack;
    public String token;
    public IWVWebView webview;
    public WVMegaBridgeContext wvMegaBridgeContext;
    public boolean mNotiNavtive = false;
    public String mAction = null;
    public String pid = "";
    public String uid = "";
    public boolean isUpload = false;

    public String getPid() {
        return this.pid;
    }

    public void setPid(String str) {
        this.pid = str;
    }

    public WVCallBackContext(IWVWebView iWVWebView) {
        this.webview = iWVWebView;
        safeSetUrl(iWVWebView);
    }

    public WVCallBackContext(IWVWebView iWVWebView, String str, String str2, String str3, IJsApiSucceedCallBack iJsApiSucceedCallBack, IJsApiFailedCallBack iJsApiFailedCallBack) {
        this.webview = iWVWebView;
        this.token = str;
        this.objectname = str2;
        this.methodname = str3;
        this.failedCallBack = iJsApiFailedCallBack;
        this.succeedCallBack = iJsApiSucceedCallBack;
        safeSetUrl(iWVWebView);
    }

    public void setInstancename(String str) {
        this.instancename = str;
    }

    public IWVWebView getWebview() {
        return this.webview;
    }

    public void fireEvent(String str, String str2) {
        String str3;
        TaoLog.m17d("WVCallBackContext", "call fireEvent, eventName = [" + str + "], eventParam = [" + str2 + "]");
        WVEventService.getInstance().onEvent(ErrorCode.MOBILE_VERIFY_LOGIN_GET_TOKEN_FAIL, this.mAction, str, str2);
        if (GlobalConfig.newFireEvent) {
            str3 = "(function(d){var n='%s',t='%%s';if(window.WindVane){window.WindVane.fireEvent(n,t,%s);}else{var e=d.createEvent('HTMLEvents');e.initEvent(n,!1,!0);try{e.data=e.param=JSON.parse(t)}catch(i){e.data=e.param={ret:'HY_RESULT_PARSE_ERROR',originValue:t}}d.dispatchEvent(e);}})(window.document)";
        } else {
            str3 = "window.WindVane && window.WindVane.fireEvent('%s', '%%s', %s);";
        }
        onLoggerJSEvent(getWebview(), str, str2);
        callback(this.webview, String.format(str3, str, null), str2);
    }

    public static void fireEvent(IWVWebView iWVWebView, String str, String str2) {
        String str3;
        TaoLog.m17d("WVCallBackContext", "call fireEvent ");
        WVEventService.getInstance().onEvent(ErrorCode.MOBILE_VERIFY_LOGIN_GET_TOKEN_FAIL, null, str, str2);
        if (GlobalConfig.newFireEvent) {
            str3 = "(function(d){var n='%s',t='%%s';if(window.WindVane){window.WindVane.fireEvent(n,t,%s);}else{var e=d.createEvent('HTMLEvents');e.initEvent(n,!1,!0);try{e.data=e.param=JSON.parse(t)}catch(i){e.data=e.param={ret:'HY_RESULT_PARSE_ERROR',originValue:t}}d.dispatchEvent(e);}})(window.document)";
        } else {
            str3 = "window.WindVane && window.WindVane.fireEvent('%s', '%%s', %s);";
        }
        onLoggerJSEvent(iWVWebView, str, str2);
        callback(iWVWebView, String.format(str3, str, null), str2);
    }

    public static void onLoggerJSEvent(IWVWebView iWVWebView, String str, String str2) {
        if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
            try {
                String curId = "";
                if (iWVWebView instanceof InterfaceC0121ID) {
                    curId = ((InterfaceC0121ID) iWVWebView).getCurId();
                }
                RVLLog.build(RVLLevel.Info, "JS/Event").event("event").parentId(curId).append("name", str).append("data", new JSONObject(str2)).done();
            } catch (Exception unused) {
                TaoLog.m19e("WVCallBackContext", "JS Event JOSNObject error failed!");
            }
        }
    }

    public void success() {
        success(WVResult.RET_SUCCESS);
    }

    public void success(WVResult wVResult) {
        if (wVResult != null) {
            wVResult.setSuccess();
            String jsonString = wVResult.toJsonString();
            this.isUpload = true;
            success(jsonString);
            commitJsBridgeReturn(wVResult);
        }
    }

    public void success(String str) {
        String str2;
        TaoLog.m22i("WVCallBackContext", "call method success, msg = " + str);
        IJsApiSucceedCallBack iJsApiSucceedCallBack = this.succeedCallBack;
        if (iJsApiSucceedCallBack != null) {
            iJsApiSucceedCallBack.succeed(str);
            if (this.isUpload) {
                return;
            }
            commitJsBridgeReturn(str);
            return;
        }
        if (this.mNotiNavtive) {
            String url = "UNKNOWN";
            if (Looper.getMainLooper() == Looper.myLooper()) {
                IWVWebView iWVWebView = this.webview;
                if (iWVWebView != null) {
                    url = iWVWebView.getUrl();
                }
            } else {
                String str3 = this.mCallBackContextUrl;
                if (str3 != null) {
                    url = str3;
                }
            }
            WVEventService.getInstance().onEvent(ErrorCode.OAUTH_CODE_CANCEL, null, url, this.mAction, str);
            this.mNotiNavtive = false;
            this.mAction = null;
        }
        try {
            Integer.valueOf(this.token);
            str2 = "javascript:window.WindVane&&window.WindVane.onSuccess(%s,'%%s');";
        } catch (Throwable unused) {
            str2 = "javascript:window.WindVane&&window.WindVane.onSuccess('%s','%%s');";
        }
        callback(this.webview, String.format(str2, this.token), str);
        if (this.isUpload) {
            return;
        }
        commitJsBridgeReturn(str);
    }

    public void successAndKeepAlive(String str) {
        TaoLog.m22i("WVCallBackContext", "call success and keep alive, msg = " + str);
        IJsApiSucceedCallBack iJsApiSucceedCallBack = this.succeedCallBack;
        if (iJsApiSucceedCallBack != null && (iJsApiSucceedCallBack instanceof IExtJsApiSuccessCallBack)) {
            ((IExtJsApiSuccessCallBack) iJsApiSucceedCallBack).successAndKeepAlive(str);
        } else {
            callback(this.webview, String.format("javascript:window.WindVane&&window.WindVane.onSuccess('%s','%%s', true);", this.token), str);
        }
    }

    public void error() {
        error("{}");
    }

    public void error(WVResult wVResult) {
        if (wVResult != null) {
            error(wVResult.toJsonString());
            commitJsBridgeReturn(wVResult);
        }
    }

    public void error(String str, String str2) {
        WVResult wVResult = new WVResult("HY_FAILED");
        wVResult.addData(str, str2);
        error(wVResult);
    }

    public void onSuccess(WVResult wVResult) {
        onCallBack(wVResult, true);
    }

    public final void onCallBack(WVResult wVResult, boolean z) {
        IJsApiFailedCallBack iJsApiFailedCallBack;
        IJsApiSucceedCallBack iJsApiSucceedCallBack;
        if (wVResult == null) {
            return;
        }
        if (z) {
            wVResult.setSuccess();
        }
        boolean keepAlive = wVResult.getKeepAlive();
        String jsonString = wVResult.toJsonString();
        if (z && (iJsApiSucceedCallBack = this.succeedCallBack) != null) {
            if (keepAlive && (iJsApiSucceedCallBack instanceof IExtJsApiSuccessCallBack)) {
                ((IExtJsApiSuccessCallBack) iJsApiSucceedCallBack).successAndKeepAlive(jsonString);
            } else {
                iJsApiSucceedCallBack.succeed(jsonString);
            }
        }
        if (z || (iJsApiFailedCallBack = this.failedCallBack) == null) {
            return;
        }
        if (keepAlive && (iJsApiFailedCallBack instanceof IExtJsApiFailedCallBack)) {
            ((IExtJsApiFailedCallBack) iJsApiFailedCallBack).failAndKeepAlive(jsonString);
        } else {
            iJsApiFailedCallBack.fail(jsonString);
        }
    }

    public void error(String str) {
        String str2;
        TaoLog.m19e("WVCallBackContext", "call error, ret = [" + str + "]");
        IJsApiFailedCallBack iJsApiFailedCallBack = this.failedCallBack;
        if (iJsApiFailedCallBack != null) {
            iJsApiFailedCallBack.fail(str);
            if (this.isUpload) {
                return;
            }
            commitJsBridgeReturn(str);
            return;
        }
        if (this.mNotiNavtive) {
            String url = "UNKNOWN";
            if (Looper.getMainLooper() == Looper.myLooper()) {
                IWVWebView iWVWebView = this.webview;
                if (iWVWebView != null) {
                    url = iWVWebView.getUrl();
                }
            } else {
                String str3 = this.mCallBackContextUrl;
                if (str3 != null) {
                    url = str3;
                }
            }
            WVEventService.getInstance().onEvent(ErrorCode.OAUTH_CODE_FAIL, null, url, this.mAction, str);
            this.mNotiNavtive = false;
            this.mAction = null;
        }
        try {
            Integer.valueOf(this.token);
            str2 = "javascript:window.WindVane&&window.WindVane.onFailure(%s,'%%s');";
        } catch (Throwable unused) {
            str2 = "javascript:window.WindVane&&window.WindVane.onSuccess('%s','%%s');";
        }
        callback(this.webview, String.format(str2, this.token), str);
        if (this.isUpload) {
            return;
        }
        commitJsBridgeReturn(str);
    }

    public static void runOnUiThread(IWVWebView iWVWebView, Runnable runnable) {
        if (iWVWebView == null || iWVWebView.getView() == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        try {
            iWVWebView._post(runnable);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void callback(final IWVWebView iWVWebView, String str, String str2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (TaoLog.getLogStatus() && EnvUtil.isDebug() && !TextUtils.isEmpty(str2)) {
            try {
                new JSONObject(str2);
            } catch (JSONException unused) {
                TaoLog.m19e("WVCallBackContext", "return param is not a valid json!\n" + str + "\n" + str2);
            }
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "{}";
        }
        try {
            final String str3 = String.format(str, formatJsonString(str2));
            try {
                runOnUiThread(iWVWebView, new Runnable() { // from class: android.taobao.windvane.jsbridge.WVCallBackContext.1
                    @Override // java.lang.Runnable
                    public void run() {
                        iWVWebView.evaluateJavascript(str3);
                        TaoLog.m19e("WVCallBackContext", "callback use time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                });
            } catch (Exception e) {
                TaoLog.m25w("WVCallBackContext", e.getMessage());
            }
        } catch (Exception e2) {
            TaoLog.m19e("WVCallBackContext", "callback error. " + e2.getMessage());
        }
    }

    public static String formatJsonString(String str) {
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

    public void commitJsBridgeReturn(WVResult wVResult) {
        if (WVCommonConfig.commonConfig.jsBridgeMonitorEnable) {
            try {
                String str = "" + this.objectname + "." + this.methodname;
                String str2 = this.instancename;
                String str3 = wVResult.get("ret", "HY_FAILED_EMPTY");
                String str4 = wVResult.get("msg", "");
                String url = "UNKNOWN";
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    IWVWebView iWVWebView = this.webview;
                    if (iWVWebView != null) {
                        url = iWVWebView.getUrl();
                    }
                } else {
                    String str5 = this.mCallBackContextUrl;
                    if (str5 != null) {
                        url = str5;
                    }
                }
                String str6 = url;
                if (TextUtils.equals(str, "MtopWVPlugin.send")) {
                    String str7 = wVResult.get("api", "UNKNOWN_MTOP_API");
                    if (WVMonitorService.getWvJsBridgeMonitorInterface() != null) {
                        WVMonitorService.getWvJsBridgeMonitorInterface().onMtopJsBridgeReturn(str7, str3, str4, str6);
                        return;
                    }
                    return;
                }
                if (WVMonitorService.getJsBridgeMonitor() != null) {
                    WVMonitorService.getJsBridgeMonitor().onJsBridgeReturn(str, str2, str3, str4, str6);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void commitJsBridgeReturn(String str) {
        IAPMAdapter iAPMAdapter;
        if (WVCommonConfig.commonConfig.jsBridgeMonitorEnable) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String str2 = "" + this.objectname + "." + this.methodname;
                String str3 = this.instancename;
                String strOptString = jSONObject.optString("ret", "HY_FAILED_EMPTY");
                String strOptString2 = jSONObject.optString("msg", "");
                String url = "UNKNOWN";
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    IWVWebView iWVWebView = this.webview;
                    if (iWVWebView != null) {
                        url = iWVWebView.getUrl();
                    }
                } else {
                    String str4 = this.mCallBackContextUrl;
                    if (str4 != null) {
                        url = str4;
                    }
                }
                String str5 = url;
                if (TextUtils.equals(str2, "MtopWVPlugin.send")) {
                    String strOptString3 = jSONObject.optString("api", "UNKNOWN_MTOP_API");
                    if (WVMonitorService.getWvJsBridgeMonitorInterface() != null) {
                        WVMonitorService.getWvJsBridgeMonitorInterface().onMtopJsBridgeReturn(strOptString3, strOptString, strOptString2, str5);
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("stat");
                    if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.optBoolean("isPrefetch", false) || (iAPMAdapter = (IAPMAdapter) WVAdapterManager.getInstance().getAdapter(IAPMAdapter.class)) == null) {
                        return;
                    }
                    iAPMAdapter.addProperty(this.webview.getView(), "H5_Prefetch", Boolean.TRUE);
                    return;
                }
                if (WVMonitorService.getJsBridgeMonitor() != null) {
                    WVMonitorService.getJsBridgeMonitor().onJsBridgeReturn(str2, str3, strOptString, strOptString2, str5);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public final void safeSetUrl(IWVWebView iWVWebView) {
        if (Looper.getMainLooper() != Looper.myLooper() || iWVWebView == null) {
            return;
        }
        try {
            this.mCallBackContextUrl = iWVWebView.getUrl();
        } catch (Throwable th) {
            Log.e("WVCallBackContext", "safeSetUrl: ");
            th.printStackTrace();
        }
    }
}
