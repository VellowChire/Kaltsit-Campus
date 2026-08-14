package com.byazt.p429ia;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ia.pw */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 34})
public class C8227pw extends AbstractC8231vf {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ boolean f35938g = true;

    /* JADX INFO: renamed from: mj */
    public String f35939mj;

    /* JADX INFO: renamed from: y */
    public InterfaceC9139dt f35940y;

    @Override // com.byazt.p429ia.AbstractC8231vf
    public Context getContext(C8216fo c8216fo) {
        Context context = c8216fo.f35889i;
        if (context != null) {
            return context;
        }
        InterfaceC9139dt interfaceC9139dt = c8216fo.f35896vf;
        if (interfaceC9139dt != null) {
            View view = interfaceC9139dt.getView();
            if (view != null) {
                return view.getContext();
            }
            WebView webView = c8216fo.f35896vf.getWebView();
            if (webView != null) {
                return webView.getContext();
            }
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.byazt.p429ia.AbstractC8231vf
    /* JADX INFO: renamed from: vf */
    public String mo37344vf() {
        return this.f35940y.getUrl();
    }

    @Override // com.byazt.p429ia.AbstractC8231vf
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    /* JADX INFO: renamed from: vf */
    public void mo37345vf(C8216fo c8216fo) {
        this.f35940y = c8216fo.f35896vf;
        this.f35939mj = c8216fo.f35895t;
        if (c8216fo.f35888h) {
            return;
        }
        mo37341dt();
    }

    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: dt */
    public void mo37341dt() {
        if (!f35938g && this.f35940y == null) {
            throw new AssertionError();
        }
        InterfaceC9139dt interfaceC9139dt = this.f35940y;
        if (interfaceC9139dt != null) {
            interfaceC9139dt.addJavascriptInterface(this, this.f35939mj);
        }
    }

    @Override // com.byazt.p429ia.AbstractC8231vf
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @Override // com.byazt.p429ia.AbstractC8231vf
    /* JADX INFO: renamed from: t */
    public void mo37343t() {
        super.mo37343t();
        mo37342i();
    }

    /* JADX INFO: renamed from: i */
    public void mo37342i() {
        InterfaceC9139dt interfaceC9139dt = this.f35940y;
        if (interfaceC9139dt != null) {
            interfaceC9139dt.removeJavascriptInterface(this.f35939mj);
        }
    }

    @Override // com.byazt.p429ia.AbstractC8231vf
    /* JADX INFO: renamed from: vf */
    public void mo37347vf(String str, C8228qa c8228qa) {
        if (c8228qa != null && !TextUtils.isEmpty(c8228qa.f35948y)) {
            String str2 = c8228qa.f35948y;
            m37340vf(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.mo37347vf(str, c8228qa);
    }

    @Override // com.byazt.p429ia.AbstractC8231vf
    /* JADX INFO: renamed from: vf */
    public void mo37346vf(String str) {
        m37340vf(str, "javascript:" + this.f35939mj + "._handleMessageFromToutiao(" + str + ")");
    }

    /* JADX INFO: renamed from: vf */
    private void m37340vf(String str, String str2) {
        if (this.f35963i || TextUtils.isEmpty(str2) || this.f35963i) {
            return;
        }
        try {
            this.f35940y.evaluateJavascript(str2, null);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
