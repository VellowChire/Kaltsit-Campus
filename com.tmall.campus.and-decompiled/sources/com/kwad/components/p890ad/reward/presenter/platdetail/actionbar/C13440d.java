package com.kwad.components.p890ad.reward.presenter.platdetail.actionbar;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p954n.C13370r;
import com.kwad.components.p890ad.reward.p954n.InterfaceC13354b;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13361i;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.actionbar.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13440d extends C13385b implements InterfaceC13354b {
    private ViewGroup mRootContainer;

    /* JADX INFO: renamed from: wL */
    private KsLogoView f57497wL;

    /* JADX INFO: renamed from: zm */
    private ViewOnClickListenerC13361i f57498zm;

    @Override // com.kwad.components.p890ad.reward.p954n.InterfaceC13354b
    /* JADX INFO: renamed from: if */
    public final void mo61391if() {
    }

    @Override // com.kwad.components.p890ad.reward.p954n.InterfaceC13354b
    /* JADX INFO: renamed from: jE */
    public final void mo61392jE() {
    }

    @Override // com.kwad.components.p890ad.reward.p954n.InterfaceC13354b
    /* JADX INFO: renamed from: jF */
    public final void mo61393jF() {
    }

    public C13440d(ViewGroup viewGroup) {
        this.mRootContainer = viewGroup;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57497wL = (KsLogoView) findViewById(C14385R.id.ksad_ad_label_play_bar);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        ViewOnClickListenerC13361i viewOnClickListenerC13361i = new ViewOnClickListenerC13361i(this.f57143uj, this.mRootContainer, this.f57497wL);
        this.f57498zm = viewOnClickListenerC13361i;
        viewOnClickListenerC13361i.m61413b(C13370r.m61501ah(this.f57143uj.mAdTemplate));
        m61998a(getContext(), C15136e.m69168eO(this.f57143uj.mAdTemplate), this.f57497wL, C14385R.dimen.ksad_reward_jinniu_logo_margin_bottom, false);
    }

    /* JADX INFO: renamed from: a */
    public static FrameLayout.LayoutParams m61998a(Context context, AdInfo adInfo, KsLogoView ksLogoView, int i, boolean z) {
        FrameLayout.LayoutParams layoutParamsM61999a = null;
        if (ksLogoView != null && context != null) {
            ViewGroup.LayoutParams layoutParams = ksLogoView.getLayoutParams();
            if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                return null;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParamsM61999a = m61999a(layoutParams2);
            if (z) {
                ksLogoView.setVisibility(0);
            }
            boolean z2 = (!C15564as.m71004VM() && (C13256b.m60911j(adInfo) || C15132a.m68919cS(adInfo))) || (C15564as.m71004VM() && C15132a.m68918cR(adInfo));
            layoutParams2.gravity = 85;
            if (z2) {
                i = C14385R.dimen.ksad_reward_follow_card_margin;
            }
            layoutParams2.bottomMargin = context.getResources().getDimensionPixelOffset(i);
            layoutParams2.rightMargin = context.getResources().getDimensionPixelOffset(C14385R.dimen.ksad_reward_follow_card_margin);
            ksLogoView.setLayoutParams(layoutParams2);
        }
        return layoutParamsM61999a;
    }

    /* JADX INFO: renamed from: a */
    private static FrameLayout.LayoutParams m61999a(FrameLayout.LayoutParams layoutParams) {
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        layoutParams2.gravity = layoutParams.gravity;
        return layoutParams2;
    }
}
