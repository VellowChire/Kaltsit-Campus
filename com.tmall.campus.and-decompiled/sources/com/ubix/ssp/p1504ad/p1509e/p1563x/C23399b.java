package com.ubix.ssp.p1504ad.p1509e.p1563x;

import android.content.Context;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.x.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23399b extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    private Context f73268a;

    /* JADX INFO: renamed from: b */
    private a f73269b;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.x.b$a */
    public interface a {
        void setTitle(String str);

        void setWebViewProgress(int i, boolean z, boolean z2);
    }

    public C23399b(Context context, a aVar) {
        this.f73268a = context;
        this.f73269b = aVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(str, callback);
        callback.invoke(str, true, false);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        jsResult.confirm();
        return super.onJsConfirm(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        a aVar = this.f73269b;
        if (aVar != null) {
            aVar.setWebViewProgress(i, true, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        a aVar = this.f73269b;
        if (aVar != null) {
            aVar.setTitle(str);
        }
    }
}
