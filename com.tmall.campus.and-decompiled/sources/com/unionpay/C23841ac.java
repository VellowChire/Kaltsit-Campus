package com.unionpay;

import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.Toast;

/* JADX INFO: renamed from: com.unionpay.ac */
/* JADX INFO: loaded from: classes8.dex */
final class C23841ac extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WebViewJavascriptBridge f75374a;

    private C23841ac(WebViewJavascriptBridge webViewJavascriptBridge) {
        this.f75374a = webViewJavascriptBridge;
    }

    public /* synthetic */ C23841ac(WebViewJavascriptBridge webViewJavascriptBridge, byte b) {
        this(webViewJavascriptBridge);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        jsResult.cancel();
        Toast.makeText(this.f75374a.mContext, str2, 0).show();
        return true;
    }
}
