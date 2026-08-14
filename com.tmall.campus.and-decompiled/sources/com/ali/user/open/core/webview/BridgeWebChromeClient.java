package com.ali.user.open.core.webview;

import android.annotation.TargetApi;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.ali.user.open.core.model.SystemMessageConstants;
import com.ali.user.open.core.trace.SDKLogger;
import java.lang.reflect.Method;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BridgeWebChromeClient extends WebChromeClient {
    private static final String TAG = "BridgeWebChromeClient";
    private static boolean evaluateJavascriptSupported = true;

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str3 == null) {
            return false;
        }
        String str4 = TAG;
        SDKLogger.m1851d(str4, "onJsPrompt() called with: view = [" + webView + "], url = [" + str + "], message = [" + str2 + "], defaultValue = [" + str3 + "], result = [" + jsPromptResult + "]");
        if (str3.equals("wv_hybrid:")) {
            handleWindVaneNoHandler(webView, str2);
            jsPromptResult.confirm("");
            return true;
        }
        if (!TextUtils.equals(str3, "hv_hybrid:") || !(webView instanceof MemberWebView)) {
            return false;
        }
        MemberWebView memberWebView = (MemberWebView) webView;
        HavanaBridgeProtocal message = parseMessage(str2);
        BridgeCallbackContext bridgeCallbackContext = new BridgeCallbackContext();
        bridgeCallbackContext.requestId = message.requestId;
        bridgeCallbackContext.webView = memberWebView;
        Object bridgeObj = memberWebView.getBridgeObj(message.objName);
        if (bridgeObj == null) {
            SDKLogger.m1852e(str4, message.objName + " JS_BRIDGE_MODULE_NOT_FOUND");
            bridgeCallbackContext.onFailure(10000, message.objName);
            jsPromptResult.confirm("");
            return true;
        }
        try {
            Method method = bridgeObj.getClass().getMethod(message.methodName, BridgeCallbackContext.class, String.class);
            if (method.isAnnotationPresent(BridgeMethod.class)) {
                try {
                    Object[] objArr = new Object[2];
                    objArr[0] = bridgeCallbackContext;
                    objArr[1] = TextUtils.isEmpty(message.param) ? "{}" : message.param;
                    method.invoke(bridgeObj, objArr);
                } catch (Exception e) {
                    SDKLogger.m1852e(TAG, e.toString());
                    bridgeCallbackContext.onFailure(10010, e.getMessage());
                }
            } else {
                SDKLogger.m1852e(str4, message.objName + SymbolExpUtil.SYMBOL_COMMA + message.methodName + "  JS_BRIDGE_ANNOTATION_NOT_PRESENT");
                bridgeCallbackContext.onFailure(952, message.objName);
            }
            jsPromptResult.confirm("");
            return true;
        } catch (NoSuchMethodException e2) {
            SDKLogger.m1852e(TAG, message.objName + SymbolExpUtil.SYMBOL_COMMA + message.methodName + SymbolExpUtil.SYMBOL_COMMA + e2.toString());
            bridgeCallbackContext.onFailure(SystemMessageConstants.JS_BRIDGE_METHOD_NOT_FOUND, message.objName);
            jsPromptResult.confirm("");
            return true;
        }
    }

    private HavanaBridgeProtocal parseMessage(String str) {
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        int port = uri.getPort();
        String lastPathSegment = uri.getLastPathSegment();
        uri.getQuery();
        int iIndexOf = str.indexOf("?");
        String strSubstring = iIndexOf == -1 ? null : str.substring(iIndexOf + 1);
        HavanaBridgeProtocal havanaBridgeProtocal = new HavanaBridgeProtocal();
        havanaBridgeProtocal.methodName = lastPathSegment;
        havanaBridgeProtocal.objName = host;
        havanaBridgeProtocal.param = strSubstring;
        havanaBridgeProtocal.requestId = port;
        return havanaBridgeProtocal;
    }

    private void handleWindVaneNoHandler(WebView webView, String str) {
        try {
            int iIndexOf = str.indexOf(58, 9);
            webView.post(new JavaScriptTask(webView, String.format("window.WindVane&&window.WindVane.onFailure(%s,'{\"ret\":\"HY_NO_HANDLER\"');", str.substring(iIndexOf + 1, str.indexOf(47, iIndexOf)))));
        } catch (Exception e) {
            SDKLogger.m1853e("ui", "fail to handler windvane request, the error message is " + e.getMessage(), e);
        }
    }

    public static class JavaScriptTask implements Runnable {
        public String script;
        public WebView webView;

        public JavaScriptTask(WebView webView, String str) {
            this.webView = webView;
            this.script = str;
            if (webView != null) {
                try {
                    webView.getSettings().setSavePassword(false);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        @Override // java.lang.Runnable
        @TargetApi(19)
        public void run() {
            try {
                if (BridgeWebChromeClient.evaluateJavascriptSupported) {
                    try {
                        this.webView.evaluateJavascript(this.script, null);
                        return;
                    } catch (Exception e) {
                        SDKLogger.m1853e("ui", "fail to evaluate the script " + e.getMessage(), e);
                    }
                }
                String str = "javascript:" + this.script;
                WebView webView = this.webView;
                if (webView instanceof MemberWebView) {
                    ((MemberWebView) webView).loadUrl(str);
                } else {
                    webView.loadUrl(str);
                }
            } catch (Exception unused) {
            }
        }
    }
}
