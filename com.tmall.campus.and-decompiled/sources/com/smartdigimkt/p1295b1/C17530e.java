package com.smartdigimkt.p1295b1;

import android.net.http.SslError;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.smartdigimkt.sdk.basead.express.web.BaseWebView;

/* JADX INFO: renamed from: com.smartdigimkt.b1.e */
/* JADX INFO: loaded from: classes6.dex */
public class C17530e extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public InterfaceC17531f f65092a;

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC17531f interfaceC17531f = this.f65092a;
        if (interfaceC17531f != null) {
            interfaceC17531f.mo76504a(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        InterfaceC17531f interfaceC17531f = this.f65092a;
        if (interfaceC17531f != null) {
            interfaceC17531f.mo76502a(i, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        InterfaceC17531f interfaceC17531f = this.f65092a;
        if (interfaceC17531f != null) {
            interfaceC17531f.mo76503a(sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                if (webView instanceof BaseWebView) {
                    ((BaseWebView) webView).release();
                } else {
                    webView.destroy();
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
