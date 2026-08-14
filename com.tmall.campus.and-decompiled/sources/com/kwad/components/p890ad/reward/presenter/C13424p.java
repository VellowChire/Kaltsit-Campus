package com.kwad.components.p890ad.reward.presenter;

import androidx.annotation.Nullable;
import com.kwad.components.core.page.DownloadLandPageActivity;
import com.kwad.components.core.playable.C13907a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p942e.C13283k;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13282j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C13424p extends C13385b {

    /* JADX INFO: renamed from: sA */
    private C13907a f57398sA;

    /* JADX INFO: renamed from: xc */
    private PlayableSource f57399xc;

    /* JADX INFO: renamed from: xd */
    private final InterfaceC13282j f57400xd = new C13283k() { // from class: com.kwad.components.ad.reward.presenter.p.1
        @Override // com.kwad.components.p890ad.reward.p942e.C13283k, com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
        /* JADX INFO: renamed from: a */
        public final void mo60059a(PlayableSource playableSource, @Nullable InterfaceC13286n interfaceC13286n) {
            C13424p.this.f57399xc = playableSource;
            if (C13424p.this.f57398sA == null || !C13424p.this.f57398sA.m64513vz()) {
                if (C13424p.this.f57398sA != null) {
                    C13424p.this.f57398sA.m64510iW();
                }
                if (interfaceC13286n != null) {
                    interfaceC13286n.mo61000ip();
                    C14994c.m68247d("RewardPlayablePresenter", "onEnterPlayable outer handled");
                    return;
                } else {
                    if (C15132a.m68802aL(C15136e.m69168eO(C13424p.this.f57143uj.mAdTemplate))) {
                        DownloadLandPageActivity.launch(C13424p.this.getActivity(), C13424p.this.f57143uj.mAdTemplate, true);
                        return;
                    }
                    return;
                }
            }
            C13424p.this.f57398sA.m64509e(playableSource);
            C13290g c13290g = C13424p.this.f57143uj;
            if (c13290g != null) {
                c13290g.m61079d(playableSource);
                C13424p.this.f57143uj.m61040C(true);
                if (C13424p.this.f57143uj.f56633sz.m61287ls()) {
                    C13424p.this.f57143uj.f56633sz.m61288lt().pause();
                }
            }
            C13254a.m60886gs().m60891b(playableSource);
        }

        @Override // com.kwad.components.p890ad.reward.p942e.C13283k, com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
        /* JADX INFO: renamed from: dq */
        public final void mo60060dq() {
            C13424p.this.f57398sA.m64510iW();
            C13290g c13290g = C13424p.this.f57143uj;
            if (c13290g != null) {
                c13290g.m61079d((PlayableSource) null);
                if (C13424p.this.f57143uj.f56633sz.m61287ls()) {
                    C13424p.this.f57143uj.f56633sz.m61288lt().resume();
                }
            }
        }
    };

    /* JADX INFO: renamed from: e */
    public final void m61894e(@Nullable PlayableSource playableSource) {
        C13907a c13907a = this.f57398sA;
        if (c13907a != null) {
            if (playableSource != null) {
                c13907a.m64509e(playableSource);
            } else {
                c13907a.m64509e(this.f57399xc);
            }
        }
    }

    /* JADX INFO: renamed from: iW */
    public final void m61895iW() {
        C13907a c13907a = this.f57398sA;
        if (c13907a != null) {
            c13907a.m64510iW();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        ((KsAdWebView) findViewById(C14385R.id.ksad_playable_webview)).setVisibility(4);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13290g c13290g = this.f57143uj;
        C13907a c13907a = c13290g.f56605sA;
        this.f57398sA = c13907a;
        if (c13907a == null) {
            return;
        }
        c13907a.m64506a(c13290g.mAdTemplate, c13290g.mRootContainer, c13290g.mApkDownloadHelper);
        C13290g c13290g2 = this.f57143uj;
        C13350d.m61335a(c13290g2.mAdTemplate, c13290g2.f56619sO, "playable");
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
        C13290g c13290g3 = this.f57143uj;
        C13350d.m61336a(c13290g3.mAdTemplate, c13290g3.f56619sO, "playable", C15132a.m68868bX(adInfoM69168eO));
        this.f57398sA.m64512vy();
        this.f57398sA.m64505a(new C14052as.b() { // from class: com.kwad.components.ad.reward.presenter.p.2
            @Override // com.kwad.components.core.webview.jshandler.C14052as.b
            /* JADX INFO: renamed from: a */
            public final void mo59366a(C14052as.a aVar) {
                if (aVar.isSuccess()) {
                    return;
                }
                AdInfo adInfoM69168eO2 = C15136e.m69168eO(C13424p.this.f57143uj.mAdTemplate);
                long loadTime = C13424p.this.f57143uj.f56605sA.getLoadTime();
                if (loadTime == -1) {
                    return;
                }
                C13290g c13290g4 = C13424p.this.f57143uj;
                C13350d.m61338a(c13290g4.mAdTemplate, c13290g4.f56619sO, "playable", C15132a.m68868bX(adInfoM69168eO2), System.currentTimeMillis() - loadTime, 3);
            }
        });
        this.f57398sA.m64507a(new KsAdWebView.InterfaceC15224e() { // from class: com.kwad.components.ad.reward.presenter.p.3
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onReceivedHttpError(int i, String str, String str2) {
                C13290g c13290g4 = C13424p.this.f57143uj;
                AdTemplate adTemplate = c13290g4.mAdTemplate;
                C13350d.m61338a(adTemplate, c13290g4.f56619sO, "playable", C15132a.m68868bX(C15136e.m69168eO(adTemplate)), System.currentTimeMillis() - C13424p.this.f57143uj.f56605sA.getLoadTime(), 2);
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageFinished() {
                AdInfo adInfoM69168eO2 = C15136e.m69168eO(C13424p.this.f57143uj.mAdTemplate);
                long loadTime = C13424p.this.f57143uj.f56605sA.getLoadTime();
                if (loadTime == -1) {
                    return;
                }
                C13290g c13290g4 = C13424p.this.f57143uj;
                C13350d.m61337a(c13290g4.mAdTemplate, c13290g4.f56619sO, "playable", C15132a.m68868bX(adInfoM69168eO2), System.currentTimeMillis() - loadTime);
            }
        });
        C13254a.m60886gs().m60888a(this.f57400xd);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13907a c13907a = this.f57398sA;
        if (c13907a == null) {
            return;
        }
        c13907a.m64511vx();
        this.f57398sA.m64510iW();
        C13254a.m60886gs().m60890b(this.f57400xd);
    }
}
