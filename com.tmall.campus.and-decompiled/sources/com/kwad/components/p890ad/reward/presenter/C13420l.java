package com.kwad.components.p890ad.reward.presenter;

import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p954n.C13370r;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13359g;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13364l;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.C13440d;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.InterfaceC13437a;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C13420l extends C13385b implements InterfaceC13437a {

    /* JADX INFO: renamed from: sB */
    private RewardActionBarControl f57366sB;

    /* JADX INFO: renamed from: wJ */
    @Nullable
    private ViewOnClickListenerC13359g f57367wJ;

    /* JADX INFO: renamed from: wL */
    private KsLogoView f57369wL;

    /* JADX INFO: renamed from: wM */
    @Nullable
    private ViewOnClickListenerC13364l f57370wM;

    /* JADX INFO: renamed from: wK */
    private boolean f57368wK = false;

    /* JADX INFO: renamed from: kf */
    private C14012m f57365kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.l.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            C13420l.this.m61881iR();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iR */
    public void m61881iR() {
        if (this.f57368wK) {
            return;
        }
        ViewOnClickListenerC13359g viewOnClickListenerC13359g = this.f57367wJ;
        if (viewOnClickListenerC13359g == null) {
            this.f57366sB.m61948Q(false);
        } else {
            viewOnClickListenerC13359g.m61428a(new ViewOnClickListenerC13359g.a() { // from class: com.kwad.components.ad.reward.presenter.l.2
                @Override // com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13359g.a
                /* JADX INFO: renamed from: iS */
                public final void mo61430iS() {
                    C13420l.this.f57366sB.m61948Q(true);
                }
            }, 500L);
        }
        this.f57368wK = true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57369wL = (KsLogoView) findViewById(C14385R.id.ksad_ad_label_play_bar);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13290g c13290g = this.f57143uj;
        this.f57366sB = c13290g.f56606sB;
        c13290g.f56633sz.m61281a(this.f57365kf);
        AdTemplate adTemplate = this.f57143uj.mAdTemplate;
        boolean z = C15133b.m69035dU(adTemplate).displayWeakCard;
        this.f57143uj.m61039B(z);
        if (z) {
            if (this.f57367wJ == null) {
                this.f57367wJ = new ViewOnClickListenerC13359g(this.f57143uj);
            }
            this.f57367wJ.m61429h((AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_container));
            this.f57367wJ.m61413b(C13370r.m61501ah(adTemplate));
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15132a.m68914cN(adTemplate)) {
            if (this.f57370wM == null) {
                this.f57370wM = new ViewOnClickListenerC13364l(this.f57143uj);
            }
            this.f57370wM.m61477j(this.f57143uj.mRootContainer);
            this.f57370wM.m61413b(C13370r.m61501ah(adTemplate));
            C13440d.m61998a(getContext(), adInfoM69168eO, this.f57369wL, C14385R.dimen.ksad_live_subscribe_card_logo_margin_bottom, false);
        }
        this.f57143uj.f56606sB.m61952a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f57365kf);
        this.f57143uj.f56606sB.m61953b(this);
        ViewOnClickListenerC13364l viewOnClickListenerC13364l = this.f57370wM;
        if (viewOnClickListenerC13364l != null) {
            viewOnClickListenerC13364l.onUnbind();
        }
    }

    @Override // com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.InterfaceC13437a
    /* JADX INFO: renamed from: a */
    public final void mo61576a(RewardActionBarControl.ShowActionBarResult showActionBarResult, View view) {
        ViewOnClickListenerC13364l viewOnClickListenerC13364l = this.f57370wM;
        if (viewOnClickListenerC13364l != null) {
            viewOnClickListenerC13364l.m61478lF();
        }
    }
}
