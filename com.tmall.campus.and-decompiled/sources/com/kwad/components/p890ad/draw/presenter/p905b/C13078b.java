package com.kwad.components.p890ad.draw.presenter.p905b;

import android.view.ViewGroup;
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.components.p890ad.draw.presenter.p905b.C13077a;
import com.kwad.components.p890ad.draw.view.playcard.DrawCardApp;
import com.kwad.components.p890ad.draw.view.playcard.DrawCardH5;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13078b extends C13069a {

    /* JADX INFO: renamed from: eY */
    private C13077a.a f55155eY = new C13077a.a() { // from class: com.kwad.components.ad.draw.presenter.b.b.1
        @Override // com.kwad.components.p890ad.draw.presenter.p905b.C13077a.a
        /* JADX INFO: renamed from: bb */
        public final void mo59329bb() {
            C13078b.this.m59333bb();
        }
    };

    /* JADX INFO: renamed from: ee */
    private ViewGroup f55156ee;

    /* JADX INFO: renamed from: fb */
    private DrawCardApp f55157fb;

    /* JADX INFO: renamed from: fc */
    private DrawCardH5 f55158fc;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55156ee = (ViewGroup) findViewById(C14385R.id.ksad_ad_normal_container);
        this.f55157fb = (DrawCardApp) findViewById(C14385R.id.ksad_card_app_container);
        this.f55158fc = (DrawCardH5) findViewById(C14385R.id.ksad_card_h5_container);
    }

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdTemplate adTemplate = this.f55094dQ.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.f55094dQ.f55100dV.m59326a(this.f55155eY);
        this.f55157fb.setVisibility(8);
        this.f55158fc.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f55157fb.release();
        this.f55158fc.release();
        this.f55094dQ.f55100dV.m59326a((C13077a.a) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bb */
    public void m59333bb() {
        if (C15132a.m68802aL(this.mAdInfo)) {
            m59334bd();
        } else {
            m59335be();
        }
    }

    /* JADX INFO: renamed from: bd */
    private void m59334bd() {
        this.f55156ee.setVisibility(8);
        this.f55157fb.m59509a(this.mAdTemplate, new DrawCardApp.InterfaceC13095a() { // from class: com.kwad.components.ad.draw.presenter.b.b.2
            @Override // com.kwad.components.p890ad.draw.view.playcard.DrawCardApp.InterfaceC13095a
            /* JADX INFO: renamed from: bg */
            public final void mo59338bg() {
                C13078b.this.f55156ee.setVisibility(0);
            }

            @Override // com.kwad.components.p890ad.draw.view.playcard.DrawCardApp.InterfaceC13095a
            /* JADX INFO: renamed from: bh */
            public final void mo59339bh() {
                C13078b.this.m59336bf();
            }
        });
        this.f55157fb.setVisibility(0);
        this.f55157fb.m59510bZ();
    }

    /* JADX INFO: renamed from: be */
    private void m59335be() {
        this.f55156ee.setVisibility(8);
        this.f55158fc.m59516a(this.mAdTemplate, new DrawCardH5.InterfaceC13097a() { // from class: com.kwad.components.ad.draw.presenter.b.b.3
            @Override // com.kwad.components.p890ad.draw.view.playcard.DrawCardH5.InterfaceC13097a
            /* JADX INFO: renamed from: bg */
            public final void mo59340bg() {
                C13078b.this.f55156ee.setVisibility(0);
            }

            @Override // com.kwad.components.p890ad.draw.view.playcard.DrawCardH5.InterfaceC13097a
            /* JADX INFO: renamed from: bh */
            public final void mo59341bh() {
                C13078b.this.m59336bf();
            }
        });
        this.f55158fc.setVisibility(0);
        this.f55158fc.m59517bZ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bf */
    public void m59336bf() {
        C14552c.m67123a(this.mAdTemplate, 29, this.f55094dQ.mRootContainer.getTouchCoords());
        KsDrawAd.AdInteractionListener adInteractionListener = this.f55094dQ.f55095dB;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
    }
}
