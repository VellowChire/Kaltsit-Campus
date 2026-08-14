package com.kwad.components.p890ad.reward.p954n;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.widget.KsAuthorIconView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.o */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13367o extends AbstractC13371s implements View.OnClickListener {

    /* JADX INFO: renamed from: EA */
    private RelativeLayout f57096EA;

    /* JADX INFO: renamed from: Ez */
    private KsAuthorIconView f57097Ez;

    /* JADX INFO: renamed from: fL */
    private TextView f57099fL;

    /* JADX INFO: renamed from: fM */
    private TextView f57100fM;

    /* JADX INFO: renamed from: fN */
    private TextView f57101fN;

    /* JADX INFO: renamed from: fO */
    private KsLogoView f57102fO;

    /* JADX INFO: renamed from: fR */
    private String f57103fR;

    /* JADX INFO: renamed from: fS */
    private KsLogoView f57104fS;

    /* JADX INFO: renamed from: uj */
    private C13290g f57106uj;

    /* JADX INFO: renamed from: fJ */
    private boolean f57098fJ = false;

    /* JADX INFO: renamed from: gc */
    private Runnable f57105gc = new Runnable() { // from class: com.kwad.components.ad.reward.n.o.2
        @Override // java.lang.Runnable
        public final void run() {
            try {
                C14445a.m66638a(ViewOnClickListenerC13367o.this.f57100fM, ViewOnClickListenerC13367o.this.f57103fR, KsLogoView.m65450a(ViewOnClickListenerC13367o.this.f57104fS));
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
                ViewOnClickListenerC13367o.this.f57100fM.setText(ViewOnClickListenerC13367o.this.f57103fR);
                ViewOnClickListenerC13367o.this.f57100fM.setVisibility(0);
            }
        }
    };

    public ViewOnClickListenerC13367o(C13290g c13290g) {
        this.f57106uj = c13290g;
    }

    /* JADX INFO: renamed from: b */
    public final void m61494b(ViewGroup viewGroup, int i) {
        if (i == 8) {
            super.m61503a(viewGroup, C14385R.id.ksad_reward_origin_live_shop_stub, C14385R.id.ksad_reward_origin_live_root);
            this.f57098fJ = true;
        } else {
            super.m61503a(viewGroup, C14385R.id.ksad_reward_origin_live_base_stub, C14385R.id.ksad_reward_origin_live_root);
            this.f57098fJ = false;
        }
        initView();
    }

    private void initView() {
        ViewGroup viewGroup = this.f57118wT;
        if (viewGroup == null) {
            return;
        }
        this.f57097Ez = (KsAuthorIconView) viewGroup.findViewById(C14385R.id.ksad_live_author_icon);
        this.f57099fL = (TextView) this.f57118wT.findViewById(C14385R.id.kwad_actionbar_title);
        this.f57100fM = (TextView) this.f57118wT.findViewById(C14385R.id.kwad_actionbar_des_text);
        this.f57101fN = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_live_actionbar_btn);
        this.f57102fO = (KsLogoView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_kwai_logo);
        if (!this.f57098fJ) {
            this.f57096EA = (RelativeLayout) this.f57118wT.findViewById(C14385R.id.ksad_reward_origin_live_relative);
        }
        this.f57118wT.setOnClickListener(this);
        this.f57101fN.setOnClickListener(this);
        this.f57097Ez.setOnClickListener(this);
        this.f57100fM.setOnClickListener(this);
        this.f57099fL.setOnClickListener(this);
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: a */
    public final void mo60932a(C13370r c13370r) {
        super.mo60932a(c13370r);
        m61493n(c13370r.getAdTemplate());
    }

    /* JADX INFO: renamed from: n */
    private void m61493n(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.f57099fL.setText(C15132a.m68945cs(adInfoM69168eO));
        C14209e c14209e = new C14209e();
        this.f57097Ez.setVisibility(0);
        this.f57097Ez.m62179n(adTemplate);
        this.f57097Ez.m62178a(c14209e);
        this.f57101fN.setText(C15132a.m68801aK(adInfoM69168eO));
        if (C15132a.m68882bl(adInfoM69168eO) == 8) {
            this.f57102fO.setVisibility(0);
            this.f57102fO.m65454bl(adTemplate);
            this.f57100fM.setText(C15132a.m68791aA(adInfoM69168eO));
        } else {
            this.f57103fR = C15132a.m68791aA(adInfoM69168eO);
            KsLogoView ksLogoView = new KsLogoView(this.f57118wT.getContext(), false);
            this.f57104fS = ksLogoView;
            ksLogoView.setLogoLoadFinishListener(new KsLogoView.InterfaceC14201a() { // from class: com.kwad.components.ad.reward.n.o.1
                @Override // com.kwad.components.core.widget.KsLogoView.InterfaceC14201a
                /* JADX INFO: renamed from: bK */
                public final void mo59446bK() {
                    ViewOnClickListenerC13367o.this.f57100fM.post(ViewOnClickListenerC13367o.this.f57105gc);
                }
            });
            this.f57104fS.m65454bl(adTemplate);
            this.f57102fO.setVisibility(8);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ad */
    public final void mo61412ad(boolean z) {
        super.mo61412ad(z);
        Context context = this.f57118wT.getContext();
        if (C15564as.m71004VM()) {
            return;
        }
        if (!this.f57098fJ) {
            this.f57118wT.findViewById(C14385R.id.ksad_reward_origin_live_base1).setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.f57096EA.getLayoutParams();
            layoutParams.width = context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_live_subscribe_card_width_horizontal);
            this.f57096EA.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f57101fN.getLayoutParams();
            layoutParams2.width = context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_live_subscribe_card_width_horizontal);
            this.f57101fN.setLayoutParams(layoutParams2);
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = this.f57118wT.getLayoutParams();
        layoutParams3.width = context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_live_subscribe_card_width_horizontal);
        this.f57118wT.setLayoutParams(layoutParams3);
        m61492i(this.f57118wT, 85);
    }

    /* JADX INFO: renamed from: i */
    private static void m61492i(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 85;
            layoutParams2.bottomMargin = C14445a.m66635a(view.getContext(), 20.0f);
            view.requestLayout();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.f57101fN)) {
            this.f57106uj.m61046a(1, view.getContext(), 29, 1);
            return;
        }
        if (view.equals(this.f57097Ez)) {
            this.f57106uj.m61046a(1, view.getContext(), 30, 2);
            return;
        }
        if (view.equals(this.f57100fM)) {
            this.f57106uj.m61046a(1, view.getContext(), 32, 2);
        } else if (view.equals(this.f57099fL)) {
            this.f57106uj.m61046a(1, view.getContext(), 31, 2);
        } else if (view.equals(this.f57118wT)) {
            this.f57106uj.m61046a(1, view.getContext(), 53, 2);
        }
    }
}
