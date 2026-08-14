package com.kwad.components.core.page.p1025d;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.jshandler.C14036ac;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14039af;
import com.kwad.components.core.webview.jshandler.C14042ai;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14050aq;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14063bc;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.components.core.webview.jshandler.C14084o;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.p1039a.C14015b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13867g extends AbstractC13864d {
    private int adV = -1;
    private ViewGroup adW;
    private final a adX;
    private WebView ade;

    /* JADX INFO: renamed from: fh */
    private C14013a f59358fh;

    /* JADX INFO: renamed from: fi */
    private C15229b f59359fi;
    private AdTemplate mAdTemplate;
    private final boolean mIsRewardLandPage;

    /* JADX INFO: renamed from: com.kwad.components.core.page.d.g$a */
    public interface a {
        /* JADX INFO: renamed from: bw */
        void mo64185bw(int i);
    }

    public C13867g(a aVar, boolean z) {
        this.adX = aVar;
        this.mIsRewardLandPage = z;
    }

    @Override // com.kwad.components.core.page.p1025d.AbstractC13864d, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdTemplate adTemplate = this.adT.mAdTemplate;
        this.mAdTemplate = adTemplate;
        String strM69054dh = C15133b.m69054dh(adTemplate);
        if (!TextUtils.isEmpty(strM69054dh)) {
            m64296bi();
            m64295bb(strM69054dh);
        } else {
            a aVar = this.adX;
            if (aVar != null) {
                aVar.mo64185bw(this.adV);
            }
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        m64298bl();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.ade = (WebView) findViewById(C14385R.id.ksad_landing_page_webview);
        this.adW = (ViewGroup) findViewById(C14385R.id.ksad_web_card_container);
        this.ade.setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: bi */
    private void m64296bi() {
        C15229b c15229b = new C15229b();
        this.f59359fi = c15229b;
        c15229b.setAdTemplate(this.mAdTemplate);
        C15229b c15229b2 = this.f59359fi;
        c15229b2.adW = this.adW;
        c15229b2.ade = this.ade;
    }

    /* JADX INFO: renamed from: bb */
    private void m64295bb(String str) {
        m64297bk();
        this.ade.loadUrl(str);
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: bk */
    private void m64297bk() {
        m64298bl();
        C14013a c14013a = new C14013a(this.ade);
        this.f59358fh = c14013a;
        m64293a(c14013a);
        this.ade.addJavascriptInterface(this.f59358fh, "KwaiAd");
    }

    /* JADX INFO: renamed from: a */
    private void m64293a(C14013a c14013a) {
        C14994c.m68247d("LandPageWebViewPresenter", "registerWebCardHandler");
        C13609d c13609d = new C13609d(this.adT.mAdTemplate);
        c14013a.m64923a(new C14039af(this.f59359fi));
        c14013a.m64923a(new C14042ai(this.f59359fi));
        c14013a.m64923a(new C14063bc(this.f59359fi, c13609d));
        c14013a.m64923a(new C14038ae(this.f59359fi));
        c14013a.m64923a(new C14059az());
        c14013a.m64923a(new C14052as(m64301uj(), C15133b.m69054dh(this.mAdTemplate)));
        c14013a.m64923a(new C14046am(this.f59359fi));
        c14013a.m64924b(new C14084o(this.f59359fi));
        c14013a.m64924b(new C14083n(this.f59359fi));
        c14013a.m64923a(new C14050aq(getOpenNewPageListener()));
        c14013a.m64923a(new C14036ac(this.f59359fi, c13609d, null, (byte) 0));
        c14013a.m64923a(new C14095z(this.f59359fi, c13609d, null, 2, this.mIsRewardLandPage));
    }

    /* JADX INFO: renamed from: uj */
    private C14052as.b m64301uj() {
        return new C14052as.b() { // from class: com.kwad.components.core.page.d.g.1
            @Override // com.kwad.components.core.webview.jshandler.C14052as.b
            /* JADX INFO: renamed from: a */
            public final void mo59366a(C14052as.a aVar) {
                C13867g.this.adV = aVar.status;
                if (C13867g.this.adX != null) {
                    C13867g.this.adX.mo64185bw(aVar.status);
                }
                if (aVar.status == 1) {
                    C13867g.this.adW.setVisibility(0);
                } else {
                    C13867g.this.ade.setVisibility(8);
                }
            }
        };
    }

    private C14050aq.a getOpenNewPageListener() {
        return new C14050aq.a() { // from class: com.kwad.components.core.page.d.g.2
            @Override // com.kwad.components.core.webview.jshandler.C14050aq.a
            /* JADX INFO: renamed from: a */
            public final void mo59866a(C14015b c14015b) {
                AdWebViewActivityProxy.launch(C13867g.this.ade.getContext(), new AdWebViewActivityProxy.C13832a.a().m64179aY(c14015b.title).m64180aZ(c14015b.url).m64175aQ(true).m64178aY(C13867g.this.mAdTemplate).m64184ua());
            }
        };
    }

    /* JADX INFO: renamed from: bl */
    private void m64298bl() {
        C14013a c14013a = this.f59358fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f59358fh = null;
        }
    }
}
