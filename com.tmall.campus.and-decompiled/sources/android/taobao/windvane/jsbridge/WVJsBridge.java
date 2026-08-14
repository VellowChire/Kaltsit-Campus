package android.taobao.windvane.jsbridge;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.p003id.InterfaceC0121ID;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class WVJsBridge implements Handler.Callback {
    public static boolean enableGetParamByJs = true;
    public static Handler mHandler;
    public static WVJsBridge mJsBridge;
    public static Pattern pattern;
    public boolean enabled = true;
    public boolean isInit = false;
    public ArrayList<WVCallMethodContext> mTailBridges = null;

    public synchronized void tryToRunTailBridges() {
        try {
            ArrayList<WVCallMethodContext> arrayList = this.mTailBridges;
            if (arrayList != null) {
                for (WVCallMethodContext wVCallMethodContext : arrayList) {
                    aftercallMethod(wVCallMethodContext, "");
                    TaoLog.m22i("WVJsBridge", "excute TailJSBridge : " + wVCallMethodContext.objectName + " : " + wVCallMethodContext.methodName);
                }
                this.mTailBridges.clear();
                this.mTailBridges = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized WVJsBridge getInstance() {
        try {
            if (mJsBridge == null) {
                mJsBridge = new WVJsBridge();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mJsBridge;
    }

    public WVJsBridge() {
        mHandler = new Handler(Looper.getMainLooper(), this);
    }

    public synchronized void init() {
        if (this.isInit) {
            return;
        }
        this.isInit = true;
    }

    public void exCallMethod(WVPluginEntryManager wVPluginEntryManager, WVCallMethodContext wVCallMethodContext, IJsApiFailedCallBack iJsApiFailedCallBack, IJsApiSucceedCallBack iJsApiSucceedCallBack) {
        if (wVCallMethodContext != null) {
            wVCallMethodContext.failedCallBack = iJsApiFailedCallBack;
            wVCallMethodContext.succeedCallBack = iJsApiSucceedCallBack;
            if (TextUtils.isEmpty(wVCallMethodContext.params)) {
                wVCallMethodContext.params = "{}";
            }
            TaoLog.m22i("WVJsBridge", "before call object=[" + wVCallMethodContext.objectName + "].");
            String str = wVCallMethodContext.objectName;
            if (str != null && wVPluginEntryManager != null) {
                Object entry = wVPluginEntryManager.getEntry(str);
                wVCallMethodContext.classinstance = entry;
                if (entry instanceof WVApiPlugin) {
                    startCall(0, wVCallMethodContext);
                    return;
                } else {
                    startCall(2, wVCallMethodContext);
                    return;
                }
            }
            TaoLog.m22i("WVJsBridge", "before call param is null");
        }
    }

    public void callMethod(IWVWebView iWVWebView, String str, @Nullable InterfaceC0121ID interfaceC0121ID) {
        callMethod(iWVWebView, str, null, null, interfaceC0121ID);
    }

    public void callMethod(IWVWebView iWVWebView, String str) {
        callMethod(iWVWebView, str, null, null, null);
    }

    public final void callMethod(IWVWebView iWVWebView, String str, IJsApiSucceedCallBack iJsApiSucceedCallBack, IJsApiFailedCallBack iJsApiFailedCallBack, @Nullable InterfaceC0121ID interfaceC0121ID) {
        TaoLog.m22i("WVJsBridge", "callMethod: url=" + str);
        if (!this.isInit) {
            TaoLog.m25w("WVJsBridge", "jsbridge is not init.");
            return;
        }
        final WVCallMethodContext request = getRequest(str);
        if (request == null) {
            TaoLog.m25w("WVJsBridge", "url format error and call canceled. url=" + str);
            return;
        }
        request.webview = iWVWebView;
        if (interfaceC0121ID != null) {
            request.pid = interfaceC0121ID.getCurId();
        }
        request.updateCurId();
        if (iJsApiSucceedCallBack != null) {
            request.succeedCallBack = iJsApiSucceedCallBack;
        }
        if (iJsApiFailedCallBack != null) {
            request.failedCallBack = iJsApiFailedCallBack;
        }
        final String url = request.webview.getUrl();
        if (enableGetParamByJs) {
            try {
                JSON.parse(request.params);
            } catch (Throwable th) {
                if (WVMonitorService.getJsBridgeMonitor() != null) {
                    WVMonitorService.getJsBridgeMonitor().commitParamParseError(url, th.getMessage(), request.params, request.objectName + "." + request.methodName);
                }
                iWVWebView.evaluateJavascript(String.format("javascript:window.WindVane&&window.WindVane.getParam(%s);", request.token), new ValueCallback<String>() { // from class: android.taobao.windvane.jsbridge.WVJsBridge.1
                    @Override // android.webkit.ValueCallback
                    public void onReceiveValue(String str2) {
                        if (str2.startsWith("\"")) {
                            str2 = JSON.parse(str2).toString();
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            request.params = str2;
                        }
                        new AsyncTask<Void, Integer, Void>() { // from class: android.taobao.windvane.jsbridge.WVJsBridge.1.1
                            @Override // android.os.AsyncTask
                            public Void doInBackground(Void... voidArr) {
                                C01291 c01291 = C01291.this;
                                WVJsBridge.this.callMethod(request, url);
                                return null;
                            }
                        }.execute(new Void[0]);
                    }
                });
                return;
            }
        }
        new AsyncTask<Void, Integer, Void>() { // from class: android.taobao.windvane.jsbridge.WVJsBridge.2
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                WVJsBridge.this.callMethod(request, url);
                return null;
            }
        }.execute(new Void[0]);
    }

    public void callMethod(WVCallMethodContext wVCallMethodContext, String str) {
        TaoLog.m22i("WVJsBridge", "callMethod-obj:" + wVCallMethodContext.objectName + " method:" + wVCallMethodContext.methodName + " param:" + wVCallMethodContext.params + " sid:" + wVCallMethodContext.token);
        if (!this.enabled || wVCallMethodContext.webview == null) {
            try {
                if (pattern == null) {
                    pattern = Pattern.compile(WVCommonConfig.commonConfig.alwaysAllowJSAPIPermission);
                }
                Matcher matcher = pattern.matcher(str);
                if (matcher != null && matcher.matches()) {
                    TaoLog.m19e("WVJsBridge", wVCallMethodContext.objectName + " always allow jsapi permission " + str);
                }
                TaoLog.m19e("WVJsBridge", "jsbridge is closed.");
                startCall(4, wVCallMethodContext);
                return;
            } catch (Throwable th) {
                TaoLog.m19e("WVJsBridge", "jsbridge is closed. e：" + th);
                startCall(4, wVCallMethodContext);
                return;
            }
        }
        if (WVCommonConfig.commonConfig.enableFixAPIAuthentication) {
            WVJsPreprocessor wVJsPreprocessor = WVJsPreprocessor.getInstance();
            if (wVJsPreprocessor.needAuth(wVCallMethodContext.webview)) {
                if (wVJsPreprocessor.apiAuthCheck(str, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.params)) {
                    aftercallMethod(wVCallMethodContext, str);
                    return;
                } else {
                    startCall(3, wVCallMethodContext);
                    return;
                }
            }
        } else if (WVJsbridgeService.getPagePreprocessors() != null && !WVJsbridgeService.getPagePreprocessors().isEmpty()) {
            for (WVJSAPIPageAuth wVJSAPIPageAuth : WVJsbridgeService.getPagePreprocessors()) {
                if (wVJSAPIPageAuth.needAuth(wVCallMethodContext.webview)) {
                    if (wVJSAPIPageAuth.apiAuthCheck(str, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.params)) {
                        aftercallMethod(wVCallMethodContext, str);
                        return;
                    } else {
                        startCall(3, wVCallMethodContext);
                        return;
                    }
                }
            }
        }
        if (WVJsbridgeService.getJSBridgePreprocessors() != null && !WVJsbridgeService.getJSBridgePreprocessors().isEmpty()) {
            for (WVJSAPIAuthCheck wVJSAPIAuthCheck : WVJsbridgeService.getJSBridgePreprocessors()) {
                if (!wVJSAPIAuthCheck.apiAuthCheck(str, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.params)) {
                    TaoLog.m25w("WVJsBridge", "preprocessor call fail, callMethod cancel.");
                    RVLLog.build(RVLLevel.Warn, "Bridge").event("apiAuthCheck", wVCallMethodContext.getCurId()).parentId(wVCallMethodContext.getPId()).error("3", "NO PERMISSION With Preprocessor.apiAuthCheck, processor is " + wVJSAPIAuthCheck.getClass().getName()).append(wVCallMethodContext.objectName + "#" + wVCallMethodContext.methodName, wVCallMethodContext.params).done();
                    startCall(3, wVCallMethodContext);
                    return;
                }
            }
        }
        if (WVJsbridgeService.getJSBridgeayncPreprocessors() != null && !WVJsbridgeService.getJSBridgeayncPreprocessors().isEmpty()) {
            for (WVAsyncAuthCheck wVAsyncAuthCheck : WVJsbridgeService.getJSBridgeayncPreprocessors()) {
                if (wVAsyncAuthCheck.AsyncapiAuthCheck(str, wVCallMethodContext, new WVAsyncAuthCheckCallBackforJsBridge())) {
                    TaoLog.m25w("WVJsBridge", "enter  WVAsyncAuthCheck preprocessor  ");
                    RVLLog.build(RVLLevel.Warn, "Bridge").event("AsyncApiAuthCheck", wVCallMethodContext.getCurId()).parentId(wVCallMethodContext.getPId()).error("3", "Preprocessor.AsyncapiAuthCheck success and then return, processor is " + wVAsyncAuthCheck.getClass().getName()).append(wVCallMethodContext.objectName + "#" + wVCallMethodContext.methodName, wVCallMethodContext.params).done();
                    return;
                }
            }
        }
        aftercallMethod(wVCallMethodContext, str);
    }

    public static void aftercallMethod(WVCallMethodContext wVCallMethodContext, String str) {
        Map<String, String> originalPlugin = WVPluginManager.getOriginalPlugin(wVCallMethodContext.objectName, wVCallMethodContext.methodName);
        if (originalPlugin != null) {
            if (TaoLog.getLogStatus()) {
                TaoLog.m22i("WVJsBridge", "call method through alias name. newObject: " + originalPlugin.get("name") + " newMethod: " + originalPlugin.get("method"));
            }
            wVCallMethodContext.objectName = originalPlugin.get("name");
            wVCallMethodContext.methodName = originalPlugin.get("method");
            startCall(7, wVCallMethodContext);
        }
        Object jsObject = wVCallMethodContext.webview.getJsObject(wVCallMethodContext.objectName);
        if (jsObject != null) {
            if (jsObject instanceof WVApiPlugin) {
                wVCallMethodContext.classinstance = jsObject;
                startCall(0, wVCallMethodContext);
                return;
            }
            if (jsObject instanceof String) {
                TaoLog.m19e("WVJsBridge", "cannot call method for context is null");
                startCall(8, wVCallMethodContext);
                return;
            }
            try {
                if (wVCallMethodContext.methodName != null) {
                    Method method = jsObject.getClass().getMethod(wVCallMethodContext.methodName, Object.class, String.class);
                    if (method.isAnnotationPresent(WindVaneInterface.class)) {
                        wVCallMethodContext.classinstance = jsObject;
                        wVCallMethodContext.method = method;
                        startCall(1, wVCallMethodContext);
                        return;
                    } else {
                        TaoLog.m25w("WVJsBridge", "callMethod: Method " + wVCallMethodContext.methodName + " didn't has @WindVaneInterface annotation, obj=" + wVCallMethodContext.objectName);
                        return;
                    }
                }
                return;
            } catch (NoSuchMethodException unused) {
                TaoLog.m19e("WVJsBridge", "callMethod: Method " + wVCallMethodContext.methodName + " didn't found. It must has two parameter, Object.class and String.class, obj=" + wVCallMethodContext.objectName);
                return;
            }
        }
        TaoLog.m19e("WVJsBridge", "callMethod: Plugin " + wVCallMethodContext.objectName + " didn't found, you should call WVPluginManager.registerPlugin first.");
        startCall(5, wVCallMethodContext);
    }

    public static void startCall(int i, WVCallMethodContext wVCallMethodContext) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.obj = wVCallMethodContext;
        if (Looper.myLooper() == mHandler.getLooper() || (wVCallMethodContext != null && !wVCallMethodContext.forceRunOnUIThread)) {
            getInstance().handleMessage(messageObtain);
        } else {
            mHandler.sendMessage(messageObtain);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        String str;
        WVCallMethodContext wVCallMethodContext = (WVCallMethodContext) message.obj;
        if (wVCallMethodContext == null) {
            TaoLog.m19e("WVJsBridge", "CallMethodContext is null, and do nothing.");
            return false;
        }
        WVCallBackContext wVCallBackContext = new WVCallBackContext(wVCallMethodContext.webview, wVCallMethodContext.token, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.succeedCallBack, wVCallMethodContext.failedCallBack);
        Object obj = wVCallMethodContext.classinstance;
        if (obj != null) {
            wVCallBackContext.setInstancename(obj.getClass().getName());
        }
        wVCallBackContext.setPid(wVCallMethodContext.pid);
        str = "{}";
        switch (message.what) {
            case 0:
                Object obj2 = wVCallMethodContext.classinstance;
                TaoLog.m19e("WVJsBridge", "call method=[" + wVCallMethodContext.objectName + "." + wVCallMethodContext.methodName + "]. class=" + wVCallMethodContext.classinstance);
                if (!((WVApiPlugin) obj2).executeSafe(wVCallMethodContext.methodName, TextUtils.isEmpty(wVCallMethodContext.params) ? "{}" : wVCallMethodContext.params, wVCallBackContext)) {
                    TaoLog.m19e("WVJsBridge", "WVApiPlugin execute failed.object:" + wVCallMethodContext.objectName + ", method: " + wVCallMethodContext.methodName);
                    startCall(6, wVCallMethodContext);
                } else {
                    try {
                        ConcurrentHashMap<String, Integer> concurrentHashMap = IWVWebView.JsbridgeHis;
                        int iValueOf = 1;
                        String str2 = wVCallMethodContext.objectName + "." + wVCallMethodContext.methodName;
                        if (concurrentHashMap.containsKey(str2)) {
                            iValueOf = Integer.valueOf(concurrentHashMap.get(str2).intValue() + 1);
                        }
                        concurrentHashMap.put(str2, iValueOf);
                        break;
                    } catch (Exception unused) {
                    }
                }
                if (WVCommonConfig.commonConfig.enableReportWVAPICall) {
                    IWVWebView iWVWebView = wVCallMethodContext.webview;
                    if (iWVWebView instanceof WVUCWebView) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("module", (Object) wVCallMethodContext.objectName);
                            jSONObject.put("method", (Object) wVCallMethodContext.methodName);
                            String cachedUrl = ((WVUCWebView) iWVWebView).getCachedUrl();
                            if (cachedUrl != null) {
                                jSONObject.put("url", (Object) cachedUrl);
                            }
                            jSONObject.put("isThemis", (Object) Boolean.valueOf(((WVUCWebView) iWVWebView).getWebViewContext().isThemis()));
                            AppMonitorUtil.commitSuccess("BridgeInvoke", jSONObject);
                        } catch (Exception unused2) {
                        }
                    }
                }
                break;
            case 1:
                Object obj3 = wVCallMethodContext.classinstance;
                try {
                    Method method = wVCallMethodContext.method;
                    Object[] objArr = new Object[2];
                    objArr[0] = wVCallBackContext;
                    if (!TextUtils.isEmpty(wVCallMethodContext.params)) {
                        str = wVCallMethodContext.params;
                    }
                    objArr[1] = str;
                    method.invoke(obj3, objArr);
                } catch (Exception e) {
                    TaoLog.m19e("WVJsBridge", "call method " + wVCallMethodContext.method + " exception. " + e.getMessage());
                }
                break;
            case 2:
                WVResult wVResult = new WVResult();
                wVResult.setResult("HY_NO_HANDLER");
                StringBuilder sb = new StringBuilder();
                sb.append("No Method Error: method=[");
                sb.append(wVCallMethodContext.objectName);
                sb.append(".");
                sb.append(wVCallMethodContext.methodName);
                sb.append("],url=[");
                sb.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb.append("]");
                wVResult.addData("msg", sb.toString());
                wVCallBackContext.error(wVResult);
                break;
            case 3:
                WVResult wVResult2 = new WVResult();
                wVResult2.setResult("HY_NO_PERMISSION");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("method=[");
                sb2.append(wVCallMethodContext.objectName);
                sb2.append(".");
                sb2.append(wVCallMethodContext.methodName);
                sb2.append("],url=[");
                sb2.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb2.append("]");
                wVResult2.addData("msg", sb2.toString());
                wVCallBackContext.error(wVResult2);
                break;
            case 4:
                WVResult wVResult3 = new WVResult();
                wVResult3.setResult("HY_CLOSED");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("method=[");
                sb3.append(wVCallMethodContext.objectName);
                sb3.append(".");
                sb3.append(wVCallMethodContext.methodName);
                sb3.append("],url=[");
                sb3.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb3.append("]");
                wVResult3.addData("msg", sb3.toString());
                wVCallBackContext.error(wVResult3);
                break;
            case 5:
                WVResult wVResult4 = new WVResult();
                wVResult4.setResult("HY_NO_HANDLER");
                StringBuilder sb4 = new StringBuilder();
                sb4.append("No Class Error: method=[");
                sb4.append(wVCallMethodContext.objectName);
                sb4.append(".");
                sb4.append(wVCallMethodContext.methodName);
                sb4.append("],url=[");
                sb4.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb4.append("]");
                wVResult4.addData("msg", sb4.toString());
                wVCallBackContext.error(wVResult4);
                break;
            case 6:
                WVResult wVResult5 = new WVResult();
                wVResult5.setResult("HY_ERROR_EXECUTE");
                StringBuilder sb5 = new StringBuilder();
                sb5.append("Execute error:method=[");
                sb5.append(wVCallMethodContext.objectName);
                sb5.append(".");
                sb5.append(wVCallMethodContext.methodName);
                sb5.append("],url=[");
                sb5.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb5.append("]");
                wVResult5.addData("msg", sb5.toString());
                wVCallBackContext.error(wVResult5);
                break;
            case 7:
                WVResult wVResult6 = new WVResult();
                wVResult6.setResult("CALL_ALIAS");
                wVResult6.addData("msg", wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                wVResult6.setSuccess();
                wVCallBackContext.commitJsBridgeReturn(wVResult6);
                break;
            case 8:
                WVResult wVResult7 = new WVResult();
                wVResult7.setResult("HY_FAILED");
                StringBuilder sb6 = new StringBuilder();
                sb6.append("Null Context Error:");
                sb6.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                wVResult7.addData("msg", sb6.toString());
                wVCallBackContext.error(wVResult7);
                break;
        }
        return false;
        return true;
        return true;
    }

    public final WVCallMethodContext getRequest(String str) {
        if (str != null && str.startsWith("hybrid://")) {
            try {
                WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
                int iIndexOf = str.indexOf(58, 9);
                wVCallMethodContext.objectName = str.substring(9, iIndexOf);
                int iIndexOf2 = str.indexOf(47, iIndexOf);
                wVCallMethodContext.token = str.substring(iIndexOf + 1, iIndexOf2);
                int iIndexOf3 = str.indexOf(63, iIndexOf2);
                if (iIndexOf3 > 0) {
                    wVCallMethodContext.methodName = str.substring(iIndexOf2 + 1, iIndexOf3);
                    wVCallMethodContext.params = str.substring(iIndexOf3 + 1);
                } else {
                    wVCallMethodContext.methodName = str.substring(iIndexOf2 + 1);
                }
                if (wVCallMethodContext.objectName.length() > 0 && wVCallMethodContext.token.length() > 0) {
                    if (wVCallMethodContext.methodName.length() > 0) {
                        return wVCallMethodContext;
                    }
                }
            } catch (StringIndexOutOfBoundsException unused) {
            }
        }
        return null;
    }
}
