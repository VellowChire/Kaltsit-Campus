package com.kwad.components.p890ad.reward.presenter.p963g;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.reward.C13257b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.components.p890ad.reward.p950l.C13336d;
import com.kwad.components.p890ad.reward.p950l.p951a.C13332a;
import com.kwad.components.p890ad.reward.p954n.C13355c;
import com.kwad.components.p890ad.reward.p954n.C13357e;
import com.kwad.components.p890ad.reward.p954n.C13369q;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.g.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13413a extends C13385b implements C13355c.a, InterfaceC15249a, InterfaceC15645d {

    /* JADX INFO: renamed from: Bf */
    @Nullable
    private ViewGroup f57318Bf;

    /* JADX INFO: renamed from: Bg */
    @Nullable
    private C13369q f57319Bg;

    /* JADX INFO: renamed from: Bh */
    private ViewGroup f57320Bh;

    /* JADX INFO: renamed from: Bi */
    private C13357e f57321Bi;

    /* JADX INFO: renamed from: Bj */
    private C13355c f57322Bj;

    /* JADX INFO: renamed from: Bk */
    @Nullable
    private C13355c f57323Bk;
    private final InterfaceC13284l mRewardVerifyListener = new InterfaceC13284l() { // from class: com.kwad.components.ad.reward.presenter.g.a.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13284l
        public final void onRewardVerify() {
            if (C13413a.this.f57322Bj != null) {
                C13413a.this.f57322Bj.m61403lw();
            }
            if (C13413a.this.f57323Bk != null) {
                C13413a.this.f57323Bk.m61403lw();
            }
        }
    };

    /* JADX INFO: renamed from: tj */
    private C13332a f57324tj;

    @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
    /* JADX INFO: renamed from: a */
    public final void mo59194a(@Nullable C15252a c15252a) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14994c.m68247d("LandPageOpenTaskPresenter", "onBind");
        if (C13290g.m61015S(this.f57143uj.mAdTemplate)) {
            C13332a c13332aM61250lf = C13336d.m61250lf();
            this.f57324tj = c13332aM61250lf;
            this.f57143uj.f56643tj = c13332aM61250lf;
            C13257b.m60914gw().m60916a(this.mRewardVerifyListener);
            AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_container);
            ViewGroup viewGroup = (ViewGroup) findViewById(C14385R.id.ksad_activity_apk_info_area_native);
            this.f57318Bf = viewGroup;
            if (viewGroup != null) {
                viewGroup.setClickable(true);
                this.f57318Bf.setVisibility(8);
                new GestureDetectorOnGestureListenerC15649h(this.f57318Bf, this);
                C13355c c13355c = new C13355c(this.f57318Bf);
                this.f57323Bk = c13355c;
                c13355c.m61398a(this);
                this.f57323Bk.m61400c(this.f57143uj.mAdTemplate, false);
                ((KSFrameLayout) findViewById(C14385R.id.ksad_right_area_webview_container)).setWidthBasedRatio(false);
                C13369q c13369q = new C13369q((KsAdWebView) findViewById(C14385R.id.ksad_right_area_webview), this.f57318Bf, null, this);
                this.f57319Bg = c13369q;
                c13369q.m61424a(this.f57143uj.mAdTemplate, adBaseFrameLayout);
            }
            m61839a(adBaseFrameLayout);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m61839a(AdBaseFrameLayout adBaseFrameLayout) {
        getContext();
        if (!C15564as.m71004VM()) {
            C14994c.m68247d("LandPageOpenTaskPresenter", "initBottomActionBar screen is horizontal");
            return;
        }
        ((ViewStub) findViewById(C14385R.id.ksad_reward_apk_info_stub)).inflate();
        KSFrameLayout kSFrameLayout = (KSFrameLayout) findViewById(C14385R.id.ksad_reward_apk_info_card_root);
        kSFrameLayout.setRadius(getContext().getResources().getDimension(C14385R.dimen.ksad_reward_apk_info_card_step_icon_radius));
        if (C15135d.m69154eF(this.f57143uj.mAdTemplate).size() == 0) {
            kSFrameLayout.setRatio(0.0f);
            C14445a.m66664p(kSFrameLayout, C14445a.m66635a(getContext(), 136.0f));
        } else {
            kSFrameLayout.setRatio(0.0f);
            C14445a.m66664p(kSFrameLayout, C14445a.m66635a(getContext(), 155.0f));
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(C14385R.id.ksad_reward_apk_info_card_native_container);
        this.f57320Bh = viewGroup;
        viewGroup.setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(this.f57320Bh, this);
        C13355c c13355c = new C13355c(this.f57320Bh);
        this.f57322Bj = c13355c;
        c13355c.m61398a(this);
        this.f57322Bj.m61400c(this.f57143uj.mAdTemplate, true);
        C13357e c13357e = new C13357e((KsAdWebView) findViewById(C14385R.id.ksad_reward_apk_info_card_h5), this.f57320Bh, null, this);
        this.f57321Bi = c13357e;
        c13357e.m61424a(this.f57143uj.mAdTemplate, adBaseFrameLayout);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14994c.m68247d("LandPageOpenTaskPresenter", "onUnbind");
        C13357e c13357e = this.f57321Bi;
        if (c13357e != null) {
            c13357e.m61425ly();
            this.f57321Bi = null;
        }
        C13355c c13355c = this.f57323Bk;
        if (c13355c != null) {
            c13355c.m61402lv();
        }
        C13257b.m60914gw().m60917b(this.mRewardVerifyListener);
        this.f57143uj.f56643tj = null;
    }

    @Override // com.kwad.components.p890ad.reward.p954n.C13355c.a
    /* JADX INFO: renamed from: d */
    public final void mo61404d(boolean z, int i) {
        m61842e(z, 1);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m61841e(view, true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.f57143uj.mAdTemplate, f, f2, f3, f4)) {
            m61841e(view, false);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m61841e(View view, boolean z) {
        int id = view.getId();
        if (id == C14385R.id.ksad_reward_apk_info_card_native_container || id == C14385R.id.ksad_activity_apk_info_area_native) {
            m61842e(z, 2);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m61842e(boolean z, int i) {
        this.f57143uj.m61046a(1, getContext(), z ? 1 : 153, i);
    }
}
