package com.kwad.components.core.page.p1025d;

import android.annotation.SuppressLint;
import com.kwad.components.core.page.recycle.C13878e;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.jshandler.C14039af;
import com.kwad.components.core.webview.jshandler.C14042ai;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.components.core.webview.jshandler.C14084o;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.mvp.Presenter;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13863c extends Presenter {

    /* JADX INFO: renamed from: fh */
    private C14013a f59355fh;

    /* JADX INFO: renamed from: fi */
    private C15229b f59356fi;

    /* JADX INFO: renamed from: fo */
    private C14052as.b f59357fo = new C14052as.b() { // from class: com.kwad.components.core.page.d.c.1
        @Override // com.kwad.components.core.webview.jshandler.C14052as.b
        /* JADX INFO: renamed from: a */
        public final void mo59366a(C14052as.a aVar) {
        }
    };
    private AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: bk */
    private void m64289bk() {
        m64290bl();
        C14013a c14013a = new C14013a(this.mAdWebView);
        this.f59355fh = c14013a;
        m64287a(c14013a);
        this.mAdWebView.addJavascriptInterface(this.f59355fh, "KwaiAd");
    }

    /* JADX INFO: renamed from: bl */
    private void m64290bl() {
        C14013a c14013a = this.f59355fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f59355fh = null;
        }
    }

    /* JADX INFO: renamed from: bi */
    private void m64288bi() {
        C15229b c15229b = new C15229b();
        this.f59356fi = c15229b;
        c15229b.setAdTemplate(this.mAdTemplate);
        C15229b c15229b2 = this.f59356fi;
        c15229b2.mScreenOrientation = 0;
        c15229b2.ade = this.mAdWebView;
    }

    /* JADX INFO: renamed from: a */
    private void m64287a(C14013a c14013a) {
        c14013a.m64923a(new C14039af(this.f59356fi));
        c14013a.m64923a(new C14042ai(this.f59356fi));
        c14013a.m64923a(new C14052as(this.f59357fo, C15132a.m68815aY(C15136e.m69168eO(this.mAdTemplate))));
        c14013a.m64923a(new C14046am(this.f59356fi));
        c14013a.m64924b(new C14084o(this.f59356fi));
        c14013a.m64924b(new C14083n(this.f59356fi));
    }

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.mAdTemplate = ((C13878e) m70400SB()).adTemplate;
        KsAdWebView ksAdWebView = (KsAdWebView) getRootView().findViewById(C14385R.id.ksad_video_webView);
        this.mAdWebView = ksAdWebView;
        this.mAdWebView.setClientConfig(ksAdWebView.getClientConfig().m69492bV(true).m69495fo(this.mAdTemplate));
        m64288bi();
        m64289bk();
        this.mAdWebView.loadUrl(C15132a.m68815aY(C15136e.m69168eO(this.mAdTemplate)));
        this.mAdWebView.onActivityCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        m64290bl();
        KsAdWebView ksAdWebView = this.mAdWebView;
        if (ksAdWebView != null) {
            ksAdWebView.onActivityDestroy();
            this.mAdWebView = null;
        }
    }
}
