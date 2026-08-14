package com.kwad.components.p890ad.reward.presenter.platdetail.actionbar;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kwad.components.core.p1037t.C13970m;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.reward.p954n.C13353a;
import com.kwad.components.p890ad.reward.p954n.C13370r;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13366n;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.actionbar.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13441e extends C13385b implements RewardActionBarControl.InterfaceC13435c {
    private ViewGroup mRootContainer;

    /* JADX INFO: renamed from: wL */
    private KsLogoView f57499wL;

    /* JADX INFO: renamed from: zn */
    private ViewOnClickListenerC13366n f57500zn;

    /* JADX INFO: renamed from: zo */
    private int f57501zo;

    /* JADX INFO: renamed from: zp */
    private FrameLayout.LayoutParams f57502zp;

    /* JADX INFO: renamed from: zq */
    private ViewOnClickListenerC13366n.a f57503zq;

    public C13441e(ViewGroup viewGroup, ViewOnClickListenerC13366n.a aVar) {
        this.mRootContainer = viewGroup;
        this.f57503zq = aVar;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57499wL = (KsLogoView) findViewById(C14385R.id.ksad_ad_label_play_bar);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.f56606sB.m61950a(this);
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
        this.f57501zo = this.f57499wL.getVisibility();
        this.f57502zp = C13440d.m61998a(getContext(), adInfoM69168eO, this.f57499wL, C14385R.dimen.ksad_reward_order_logo_margin_bottom, !this.f57143uj.f56633sz.m61287ls());
        ViewOnClickListenerC13366n viewOnClickListenerC13366n = new ViewOnClickListenerC13366n(this.mRootContainer, new C13353a(getContext(), this.f57143uj) { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.e.1
            @Override // com.kwad.components.p890ad.reward.p954n.C13353a, com.kwad.components.p890ad.reward.p954n.InterfaceC13354b
            /* JADX INFO: renamed from: jE */
            public final void mo61392jE() {
                C13441e.this.f57143uj.m61046a(1, C13441e.this.getContext(), 10, 2);
            }

            @Override // com.kwad.components.p890ad.reward.p954n.C13353a, com.kwad.components.p890ad.reward.p954n.InterfaceC13354b
            /* JADX INFO: renamed from: jF */
            public final void mo61393jF() {
                C13441e.this.f57143uj.m61046a(1, C13441e.this.getContext(), 10, 2);
            }
        });
        this.f57500zn = viewOnClickListenerC13366n;
        viewOnClickListenerC13366n.m61486a(this.f57503zq);
        this.f57500zn.m61413b(C13370r.m61501ah(this.f57143uj.mAdTemplate));
        C13970m.m64723a(new C14209e(), this.f57500zn.mo60933ib());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57499wL.setVisibility(this.f57501zo);
        FrameLayout.LayoutParams layoutParams = this.f57502zp;
        if (layoutParams != null) {
            this.f57499wL.setLayoutParams(layoutParams);
        }
    }

    @Override // com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.InterfaceC13435c
    /* JADX INFO: renamed from: e */
    public final void mo61960e(InterfaceC13437a interfaceC13437a) {
        this.mRootContainer.setVisibility(0);
        RewardActionBarControl.m61940a(interfaceC13437a, this.mRootContainer, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_ORDER);
    }
}
