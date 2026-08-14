package p007cj.mobile.p013jt.core.p014ui;

import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.TextView;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2553d extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2552c f3936a;

    public C2553d(InterfaceC2552c interfaceC2552c) {
        this.f3936a = interfaceC2552c;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(str, callback);
        callback.invoke(str, true, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        jsResult.confirm();
        return super.onJsConfirm(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        InterfaceC2552c interfaceC2552c = this.f3936a;
        if (interfaceC2552c != null) {
            ((JuTuiWebActivity) interfaceC2552c).m1743a(i, true, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        InterfaceC2552c interfaceC2552c = this.f3936a;
        if (interfaceC2552c != null) {
            ((TextView) ((JuTuiWebActivity) interfaceC2552c).findViewById(10005)).setText(str);
        }
    }
}
