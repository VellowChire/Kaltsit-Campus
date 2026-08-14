package com.kwad.components.p890ad.reward.p954n;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14039af;
import com.kwad.components.core.webview.jshandler.C14042ai;
import com.kwad.components.core.webview.jshandler.C14045al;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14063bc;
import com.kwad.components.core.webview.jshandler.C14066bf;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.components.core.webview.jshandler.C14084o;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.tachikoma.p1043b.C14110f;
import com.kwad.components.p890ad.reward.C13257b;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.components.p890ad.reward.p946i.C13299b;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.utils.C15592br;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.e */
/* JADX INFO: loaded from: classes5.dex */
public class C13357e extends AbstractC15004a implements C14045al.b, C14052as.b {

    /* JADX INFO: renamed from: Dk */
    private View f56979Dk;

    /* JADX INFO: renamed from: Dl */
    private C14066bf f56980Dl;

    /* JADX INFO: renamed from: Dm */
    private InterfaceC13358f f56981Dm;

    /* JADX INFO: renamed from: ff */
    private KsAdWebView f56982ff;

    /* JADX INFO: renamed from: fh */
    private C14013a f56983fh;

    /* JADX INFO: renamed from: fi */
    private C15229b f56984fi;

    /* JADX INFO: renamed from: fl */
    private InterfaceC15249a f56985fl;

    @Nullable
    private AdTemplate mAdTemplate;

    @Nullable
    private C13609d mApkDownloadHelper;
    private final InterfaceC13284l mRewardVerifyListener = new InterfaceC13284l() { // from class: com.kwad.components.ad.reward.n.e.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13284l
        public final void onRewardVerify() {
            if (C13357e.this.f56980Dl != null) {
                C13357e.this.f56980Dl.m65106aj(true);
            }
        }
    };

    public C13357e(KsAdWebView ksAdWebView, View view, @Nullable C13609d c13609d, InterfaceC15249a interfaceC15249a) {
        this.f56979Dk = view;
        this.f56982ff = ksAdWebView;
        this.mApkDownloadHelper = c13609d;
        this.f56985fl = interfaceC15249a;
    }

    /* JADX INFO: renamed from: a */
    public final void m61423a(InterfaceC13358f interfaceC13358f) {
        this.f56981Dm = interfaceC13358f;
    }

    /* JADX INFO: renamed from: a */
    public final void m61424a(AdTemplate adTemplate, ViewGroup viewGroup) {
        KsAdWebView ksAdWebView = this.f56982ff;
        if (ksAdWebView != null) {
            ksAdWebView.setBackgroundColor(0);
            if (this.f56982ff.getBackground() != null) {
                this.f56982ff.getBackground().setAlpha(0);
            }
        }
        C13257b.m60914gw().m60916a(this.mRewardVerifyListener);
        this.mAdTemplate = adTemplate;
        m61419b(adTemplate, viewGroup);
        m61416ac(C15133b.m68998cV(this.mAdTemplate));
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.m63299b(this);
        }
    }

    /* JADX INFO: renamed from: ly */
    public final void m61425ly() {
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.m63302c(this);
        }
        C13257b.m60914gw().m60917b(this.mRewardVerifyListener);
    }

    /* JADX INFO: renamed from: ae */
    private void m61417ae(boolean z) {
        C14994c.m68247d("BottomCardWebViewHelper", "switchWebView: " + z);
        KsAdWebView ksAdWebView = this.f56982ff;
        if (ksAdWebView == null) {
            return;
        }
        ksAdWebView.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lz */
    public void m61422lz() {
        View view = this.f56979Dk;
        if (view != null) {
            view.setVisibility(0);
        }
        m61417ae(false);
    }

    /* JADX INFO: renamed from: b */
    private void m61419b(AdTemplate adTemplate, ViewGroup viewGroup) {
        C15229b c15229b = new C15229b();
        this.f56984fi = c15229b;
        c15229b.setAdTemplate(adTemplate);
        C15229b c15229b2 = this.f56984fi;
        c15229b2.mScreenOrientation = 0;
        c15229b2.bbV = null;
        c15229b2.adW = viewGroup;
        c15229b2.ade = this.f56982ff;
        c15229b2.mReportExtData = null;
        c15229b2.bbX = true;
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: ac */
    private void m61416ac(String str) {
        if (C15592br.isNullString(str)) {
            m61422lz();
            return;
        }
        m61420bl();
        this.f56982ff.setClientConfig(this.f56982ff.getClientConfig().m69495fo(this.mAdTemplate).m69485b(getWebErrorListener()));
        C14013a c14013a = new C14013a(this.f56982ff);
        this.f56983fh = c14013a;
        m61415a(c14013a, str);
        this.f56982ff.addJavascriptInterface(this.f56983fh, "KwaiAd");
        this.f56982ff.loadUrl(str);
    }

    @NonNull
    private KsAdWebView.InterfaceC15224e getWebErrorListener() {
        return new KsAdWebView.InterfaceC15224e() { // from class: com.kwad.components.ad.reward.n.e.2
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageFinished() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onReceivedHttpError(int i, String str, String str2) {
                C14994c.m68247d("BottomCardWebViewHelper", "onReceivedHttpError: " + i + ", " + str);
                C13357e.this.m61422lz();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private void m61415a(C14013a c14013a, String str) {
        c14013a.m64923a(new C14095z(this.f56984fi, this.mApkDownloadHelper, this.f56985fl));
        c14013a.m64923a(new C14039af(this.f56984fi));
        c14013a.m64923a(new C14038ae(this.f56984fi));
        c14013a.m64923a(new C14052as(this, str));
        C14066bf c14066bf = new C14066bf();
        this.f56980Dl = c14066bf;
        c14013a.m64923a(c14066bf);
        c14013a.m64923a(new C14046am(this.f56984fi));
        c14013a.m64924b(new C14084o(this.f56984fi));
        c14013a.m64924b(new C14083n(this.f56984fi));
        c14013a.m64923a(new C14042ai(this.f56984fi));
        c14013a.m64923a(new C14110f());
        c14013a.m64923a(new C14045al(this.f56984fi, this));
        c14013a.m64923a(new C14063bc(this.f56984fi, this.mApkDownloadHelper));
        c14013a.m64923a(new C13299b(this.f56982ff.getContext(), this.mAdTemplate, PlayableSource.ACTIONBAR_CLICK));
    }

    /* JADX INFO: renamed from: bl */
    private void m61420bl() {
        C14013a c14013a = this.f56983fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f56983fh = null;
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.C14052as.b
    /* JADX INFO: renamed from: a */
    public final void mo59366a(C14052as.a aVar) {
        C14994c.m68247d("BottomCardWebViewHelper", getClass().getName() + " updatePageStatus: " + aVar);
        if (aVar.status == 1) {
            m61417ae(true);
        } else {
            m61422lz();
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.C14045al.b
    /* JADX INFO: renamed from: a */
    public final void mo59364a(@NonNull C14045al.a aVar) {
        C14994c.m68247d("BottomCardWebViewHelper", "onAdFrameValid : " + aVar.toJson());
    }

    /* JADX INFO: renamed from: k */
    private void m61421k(String str, int i) {
        InterfaceC13358f interfaceC13358f = this.f56981Dm;
        if (interfaceC13358f != null) {
            interfaceC13358f.mo61426i(str, i);
        }
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onIdle() {
        String strM68801aK;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            strM68801aK = "立即下载";
        } else {
            strM68801aK = C15132a.m68801aK(C15136e.m69168eO(adTemplate));
        }
        m61421k(strM68801aK, 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onProgressUpdate(int i) {
        if (i != 0) {
            m61421k(C15132a.m68987eF(i), i);
        }
    }

    @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
    public final void onPaused(int i) {
        m61421k(C15132a.m68988eG(i), i);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFinished() {
        AdTemplate adTemplate = this.mAdTemplate;
        m61421k(adTemplate == null ? "" : C15132a.m68907cK(adTemplate), 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onInstalled() {
        String strM68822af;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            strM68822af = "立即打开";
        } else {
            strM68822af = C15132a.m68822af(C15136e.m69168eO(adTemplate));
        }
        m61421k(strM68822af, 100);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFailed() {
        String strM68801aK;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            strM68801aK = "立即下载";
        } else {
            strM68801aK = C15132a.m68801aK(C15136e.m69168eO(adTemplate));
        }
        m61421k(strM68801aK, 100);
    }
}
