package com.smartdigimkt.p1403s2;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.s2.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18851m implements InterfaceC18841c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WTWebView f68846a;

    public C18851m(WTWebView wTWebView) {
        this.f68846a = wTWebView;
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: a */
    public final void mo77591a(WebView webView, String str, Bitmap bitmap) {
        WTWebView wTWebView = this.f68846a;
        if (wTWebView.f69919w == 0) {
            wTWebView.f69919w = System.currentTimeMillis();
        }
        InterfaceC18841c interfaceC18841c = this.f68846a.f69906j;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77591a(webView, str, bitmap);
        }
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: b */
    public final boolean mo77592b(WebView webView, String str) {
        InterfaceC18841c interfaceC18841c = this.f68846a.f69906j;
        if (interfaceC18841c != null) {
            return interfaceC18841c.mo77592b(webView, str);
        }
        return false;
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: b */
    public final void mo77596b(WebView webView) {
        InterfaceC18841c interfaceC18841c = this.f68846a.f69906j;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77596b(webView);
        }
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: a */
    public final void mo77594a(WebView webView, int i, String str, String str2) {
        WTWebView wTWebView = this.f68846a;
        String str3 = "onReceivedError:" + i + SymbolExpUtil.SYMBOL_COMMA + str;
        int i2 = WTWebView.f69897B;
        wTWebView.m77859a("", str3);
        InterfaceC18841c interfaceC18841c = this.f68846a.f69906j;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77594a(webView, i, str, str2);
        }
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: a */
    public final void mo77595a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        WTWebView wTWebView = this.f68846a;
        int i = WTWebView.f69897B;
        wTWebView.m77859a("", "onReceivedSslError");
        InterfaceC18841c interfaceC18841c = this.f68846a.f69906j;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77595a(webView, sslErrorHandler, sslError);
        }
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: a */
    public final void mo77590a(WebView webView, String str) {
        InterfaceC18841c interfaceC18841c = this.f68846a.f69906j;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77590a(webView, str);
        }
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: a */
    public final void mo77589a(WebView webView, int i) {
        InterfaceC18841c interfaceC18841c = this.f68846a.f69906j;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77589a(webView, i);
        }
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18841c
    /* JADX INFO: renamed from: a */
    public final void mo77593a(WebView webView) {
        WTWebView wTWebView = this.f68846a;
        int i = WTWebView.f69897B;
        wTWebView.m77859a("", "onRenderProcessGone");
        InterfaceC18841c interfaceC18841c = this.f68846a.f69906j;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77593a(webView);
        }
    }
}
