package com.unionpay;

import android.app.Activity;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.weex_framework.util.AtomString;
import com.unionpay.utils.C23900j;
import java.io.InputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class WebViewJavascriptBridge implements Serializable {
    InterfaceC23843ae _messageHandler;
    Activity mContext;
    WebView mWebView;
    private boolean mAllowScheme = false;
    Map _messageHandlers = new HashMap();
    Map _responseCallbacks = new HashMap();
    long _uniqueId = 0;

    public WebViewJavascriptBridge(Activity activity, WebView webView, InterfaceC23843ae interfaceC23843ae) {
        byte b = 0;
        this.mContext = activity;
        this.mWebView = webView;
        this._messageHandler = interfaceC23843ae;
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        settings.setDomStorageEnabled(true);
        try {
            this.mWebView.removeJavascriptInterface("accessibility");
            this.mWebView.removeJavascriptInterface("accessibilityTraversal");
            this.mWebView.removeJavascriptInterface("searchBoxJavaBridge_");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.mWebView.addJavascriptInterface(this, "_WebViewJavascriptBridge");
        this.mWebView.setWebViewClient(new C23842ad(this, b));
        this.mWebView.setWebChromeClient(new C23841ac(this, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _callbackJs(String str, String str2) {
        HashMap map = new HashMap();
        map.put(ChannelProtocol.ResponseId, str);
        map.put("responseData", str2);
        _dispatchMessage(map);
    }

    private void _dispatchMessage(Map map) {
        String string = new JSONObject((Map<?, ?>) map).toString();
        C23900j.m83304a(AtomString.ATOM_EXT_test, "sending:" + string);
        this.mContext.runOnUiThread(new RunnableC23839aa(this, String.format("javascript:WebViewJavascriptBridge._handleMessageFromJava('%s');", doubleEscapeString(string))));
    }

    private void _sendData(String str, InterfaceC23844af interfaceC23844af, String str2) {
        HashMap map = new HashMap();
        map.put("data", str);
        if (interfaceC23844af != null) {
            StringBuilder sb = new StringBuilder("java_cb_");
            long j = this._uniqueId + 1;
            this._uniqueId = j;
            sb.append(j);
            String string = sb.toString();
            this._responseCallbacks.put(string, interfaceC23844af);
            map.put("callbackId", string);
        }
        if (str2 != null) {
            map.put("handlerName", str2);
        }
        _dispatchMessage(map);
    }

    public static String convertStreamToString(InputStream inputStream) {
        String next;
        next = "";
        try {
            Scanner scannerUseDelimiter = new Scanner(inputStream, "UTF-8").useDelimiter("\\A");
            next = scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
            inputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return next;
    }

    private String doubleEscapeString(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"").replace(DXBindingXConstant.SINGLE_QUOTE, "\\'").replace("\n", "\\n").replace("\r", "\\r").replace("\f", "\\f");
    }

    private void loadWebViewJavascriptBridgeJs(WebView webView) {
        webView.loadUrl("javascript:" + convertStreamToString(getClass().getResourceAsStream("res/webviewjavascriptbridge.js")));
    }

    @JavascriptInterface
    public void _handleMessageFromJs(String str, String str2, String str3, String str4, String str5) {
        InterfaceC23843ae interfaceC23843ae;
        if (str2 != null) {
            ((InterfaceC23844af) this._responseCallbacks.get(str2)).mo83185a(str3);
            this._responseCallbacks.remove(str2);
            return;
        }
        C23840ab c23840ab = str4 != null ? new C23840ab(this, str4) : null;
        if (str5 != null) {
            interfaceC23843ae = (InterfaceC23843ae) this._messageHandlers.get(str5);
            if (interfaceC23843ae == null) {
                C23900j.m83306c(AtomString.ATOM_EXT_test, "WVJB Warning: No handler for " + str5);
                return;
            }
        } else {
            interfaceC23843ae = this._messageHandler;
        }
        try {
            this.mContext.runOnUiThread(new RunnableC23908z(this, interfaceC23843ae, str, c23840ab));
        } catch (Exception e) {
            C23900j.m83306c(AtomString.ATOM_EXT_test, "WebViewJavascriptBridge: WARNING: java handler threw. " + e.getMessage());
        }
    }

    public void callHandler(String str) {
        callHandler(str, null, null);
    }

    public void callHandler(String str, String str2) {
        callHandler(str, str2, null);
    }

    public void callHandler(String str, String str2, InterfaceC23844af interfaceC23844af) {
        _sendData(str2, interfaceC23844af, str);
    }

    public void registerHandler(String str, InterfaceC23843ae interfaceC23843ae) {
        this._messageHandlers.put(str, interfaceC23843ae);
    }

    public void send(String str) {
        send(str, null);
    }

    public void send(String str, InterfaceC23844af interfaceC23844af) {
        _sendData(str, interfaceC23844af, null);
    }

    public void setAllowScheme(boolean z) {
        this.mAllowScheme = z;
    }
}
