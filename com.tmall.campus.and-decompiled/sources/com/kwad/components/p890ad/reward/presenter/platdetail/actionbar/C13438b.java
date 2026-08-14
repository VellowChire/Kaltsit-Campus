package com.kwad.components.p890ad.reward.presenter.platdetail.actionbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.p954n.C13370r;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13360h;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.p890ad.reward.widget.actionbar.ActionBarAppLandscape;
import com.kwad.components.p890ad.reward.widget.actionbar.ActionBarAppPortrait;
import com.kwad.components.p890ad.reward.widget.actionbar.ActionBarH5;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13438b extends C13385b {

    /* JADX INFO: renamed from: fp */
    @Nullable
    private ValueAnimator f57466fp;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: sB */
    private RewardActionBarControl f57467sB;

    /* JADX INFO: renamed from: wL */
    private KsLogoView f57468wL;

    /* JADX INFO: renamed from: yM */
    private ActionBarAppLandscape f57470yM;

    /* JADX INFO: renamed from: yN */
    private ActionBarAppPortrait f57471yN;

    /* JADX INFO: renamed from: yO */
    private ActionBarH5 f57472yO;

    /* JADX INFO: renamed from: yQ */
    private boolean f57474yQ;

    /* JADX INFO: renamed from: yR */
    @Nullable
    private ViewGroup f57475yR;

    /* JADX INFO: renamed from: yS */
    @Nullable
    private ViewGroup f57476yS;

    /* JADX INFO: renamed from: yT */
    @Nullable
    private ViewGroup f57477yT;

    /* JADX INFO: renamed from: yU */
    private ViewOnClickListenerC13360h f57478yU;

    /* JADX INFO: renamed from: yV */
    private boolean f57479yV;

    /* JADX INFO: renamed from: yP */
    private boolean f57473yP = false;

    /* JADX INFO: renamed from: wP */
    private final C14012m f57469wP = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14007h
        public final void onLivePlayEnd() {
            super.onLivePlayEnd();
            C13438b.this.f57479yV = true;
            if (!C15132a.m68925cY(C13438b.this.mAdInfo) || C13438b.this.f57477yT == null) {
                return;
            }
            C13438b.this.f57477yT.setVisibility(8);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            C13438b.this.f57479yV = false;
            if (!C15132a.m68925cY(C13438b.this.mAdInfo) || C13438b.this.f57477yT == null) {
                return;
            }
            C13438b.this.f57477yT.setVisibility(0);
        }
    };

    /* JADX INFO: renamed from: yW */
    private RewardActionBarControl.InterfaceC13434b f57480yW = new RewardActionBarControl.InterfaceC13434b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.4
        @Override // com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.InterfaceC13434b
        /* JADX INFO: renamed from: a */
        public final void mo61959a(boolean z, InterfaceC13437a interfaceC13437a) {
            C13438b.this.f57474yQ = true;
            C13438b.this.m61965a(z, interfaceC13437a);
        }
    };

    /* JADX INFO: renamed from: yX */
    private InterfaceC13279g f57481yX = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.5
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            C13438b.this.f57474yQ = false;
            C13438b.this.m61962N(false);
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57468wL = (KsLogoView) findViewById(C14385R.id.ksad_ad_label_play_bar);
        this.f57472yO = (ActionBarH5) findViewById(C14385R.id.ksad_video_play_bar_h5);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdTemplate adTemplate = this.f57143uj.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.f57143uj.f56633sz.m61281a(this.f57469wP);
        m61976ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m61976ds() {
        if (C15132a.m68919cS(this.mAdInfo)) {
            this.f57475yR = (ViewGroup) findViewById(C14385R.id.ksad_reward_jinniu_root);
        }
        this.f57468wL.m65454bl(this.mAdTemplate);
        C13290g c13290g = this.f57143uj;
        this.mApkDownloadHelper = c13290g.mApkDownloadHelper;
        RewardActionBarControl rewardActionBarControl = c13290g.f56606sB;
        this.f57467sB = rewardActionBarControl;
        rewardActionBarControl.m61949a(this.f57480yW);
        this.f57143uj.m61068b(this.f57481yX);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        RewardActionBarControl rewardActionBarControl = this.f57467sB;
        if (rewardActionBarControl != null) {
            rewardActionBarControl.m61949a((RewardActionBarControl.InterfaceC13434b) null);
        }
        this.f57143uj.f56633sz.m61283b(this.f57469wP);
        this.f57143uj.m61077c(this.f57481yX);
        m61970br();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61965a(boolean z, InterfaceC13437a interfaceC13437a) {
        ViewGroup viewGroup;
        if (this.f57473yP) {
            return;
        }
        this.f57473yP = true;
        this.f57468wL.setVisibility(C15132a.m68925cY(this.mAdInfo) ? 8 : 0);
        getContext();
        final boolean z2 = !C15564as.m71004VM();
        if (C15132a.m68880bj(this.mAdInfo)) {
            if (this.f57478yU == null) {
                ViewOnClickListenerC13360h viewOnClickListenerC13360h = new ViewOnClickListenerC13360h() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.6
                    @Override // com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13360h
                    /* JADX INFO: renamed from: jv */
                    public final int mo61437jv() {
                        if (z2) {
                            return C14385R.id.ksad_common_app_card_land_stub;
                        }
                        return super.mo61437jv();
                    }
                };
                this.f57478yU = viewOnClickListenerC13360h;
                viewOnClickListenerC13360h.m61435a(new ViewOnClickListenerC13360h.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.7
                    @Override // com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13360h.a
                    /* JADX INFO: renamed from: jw */
                    public final void mo61440jw() {
                        C13438b.this.f57143uj.m61046a(1, C13438b.this.getContext(), 29, 1);
                    }

                    @Override // com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13360h.a
                    /* JADX INFO: renamed from: jx */
                    public final void mo61441jx() {
                        C13438b.this.f57143uj.m61046a(1, C13438b.this.getContext(), 30, 2);
                    }

                    @Override // com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13360h.a
                    /* JADX INFO: renamed from: jy */
                    public final void mo61442jy() {
                        C13438b.this.f57143uj.m61046a(1, C13438b.this.getContext(), 31, 2);
                    }

                    @Override // com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13360h.a
                    /* JADX INFO: renamed from: jz */
                    public final void mo61443jz() {
                        C13438b.this.f57143uj.m61046a(1, C13438b.this.getContext(), 32, 2);
                    }

                    @Override // com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13360h.a
                    /* JADX INFO: renamed from: jA */
                    public final void mo61438jA() {
                        C13438b.this.f57143uj.m61046a(1, C13438b.this.getContext(), 84, 2);
                    }

                    @Override // com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13360h.a
                    /* JADX INFO: renamed from: jB */
                    public final void mo61439jB() {
                        C13438b.this.f57143uj.m61046a(1, C13438b.this.getContext(), 53, 2);
                    }
                });
                this.f57478yU.m61436h((ViewGroup) getRootView());
                this.f57478yU.m61413b(C13370r.m61500a(this.mAdTemplate, this.mApkDownloadHelper));
            }
            this.f57478yU.show();
            RewardActionBarControl.m61940a(interfaceC13437a, this.f57478yU.mo60933ib(), RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_PLAYABLE_PORTRAIT);
            return;
        }
        if (C15132a.m68941co(this.mAdInfo) == 1 && (viewGroup = this.f57475yR) != null) {
            viewGroup.setVisibility(0);
            RewardActionBarControl.m61940a(interfaceC13437a, this.f57475yR, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_JINNIU);
            return;
        }
        if (C15132a.m68925cY(this.mAdInfo)) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById(C14385R.id.ksad_reward_origin_live_root);
            this.f57477yT = viewGroup2;
            if (viewGroup2 != null) {
                if (!this.f57479yV) {
                    viewGroup2.setVisibility(0);
                }
                RewardActionBarControl.m61940a(interfaceC13437a, this.f57477yT, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_ORIGIN_LIVE);
                return;
            }
        }
        if (C15132a.m68914cN(this.mAdTemplate)) {
            ViewGroup viewGroup3 = (ViewGroup) findViewById(C14385R.id.ksad_reward_live_subscribe_root);
            this.f57476yS = viewGroup3;
            if (viewGroup3 != null) {
                Resources resources = viewGroup3.getResources();
                m61979f(this.f57476yS, (int) (resources.getDimension(C14385R.dimen.ksad_live_subscribe_card_full_height) + resources.getDimension(C14385R.dimen.ksad_live_subscribe_card_margin)));
                RewardActionBarControl.m61940a(interfaceC13437a, this.f57476yS, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_LIVE_SUBSCRIBE);
                return;
            }
        }
        if (C15132a.m68802aL(this.mAdInfo)) {
            if (this.f57143uj.mScreenOrientation == 1) {
                m61968b(z, interfaceC13437a);
                return;
            } else {
                m61973c(z, interfaceC13437a);
                return;
            }
        }
        m61975d(z, interfaceC13437a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public void m61962N(boolean z) {
        if (this.f57473yP) {
            this.f57473yP = false;
            this.f57468wL.setVisibility(8);
            ViewGroup viewGroup = this.f57475yR;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.f57477yT;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            if (!C15132a.m68802aL(this.mAdInfo)) {
                if (z) {
                    m61983h(this.f57472yO, C14445a.m66635a(getContext(), 90.0f));
                    return;
                } else {
                    this.f57472yO.setVisibility(8);
                    return;
                }
            }
            if (this.f57143uj.mScreenOrientation == 1) {
                if (z) {
                    m61988jt();
                    return;
                } else {
                    m61989ju();
                    return;
                }
            }
            if (z) {
                ActionBarAppPortrait actionBarAppPortrait = this.f57471yN;
                if (actionBarAppPortrait != null) {
                    m61983h(actionBarAppPortrait, C14445a.m66635a(getContext(), 90.0f));
                    return;
                }
                return;
            }
            ActionBarAppPortrait actionBarAppPortrait2 = this.f57471yN;
            if (actionBarAppPortrait2 != null) {
                actionBarAppPortrait2.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m61968b(boolean z, InterfaceC13437a interfaceC13437a) {
        m61986jr();
        this.f57470yM.m62204a(this.mAdTemplate, this.mApkDownloadHelper, new ActionBarAppLandscape.InterfaceC13470a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.8
            @Override // com.kwad.components.p890ad.reward.widget.actionbar.ActionBarAppLandscape.InterfaceC13470a
            /* JADX INFO: renamed from: P */
            public final void mo61996P(boolean z2) {
                C13438b.this.m61994O(z2);
            }
        });
        if (z) {
            m61981g(this.f57470yM, C14445a.m66635a(getContext(), 90.0f));
        } else {
            this.f57470yM.setVisibility(0);
        }
        RewardActionBarControl.m61940a(interfaceC13437a, this.f57470yM, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_DEFAULT);
    }

    /* JADX INFO: renamed from: c */
    private void m61973c(boolean z, InterfaceC13437a interfaceC13437a) {
        m61987js();
        this.f57471yN.m62212a(this.mAdTemplate, this.mApkDownloadHelper, new ActionBarAppPortrait.InterfaceC13473a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.9
            @Override // com.kwad.components.p890ad.reward.widget.actionbar.ActionBarAppPortrait.InterfaceC13473a
            /* JADX INFO: renamed from: P */
            public final void mo61997P(boolean z2) {
                C13438b.this.m61994O(z2);
            }
        });
        if (z) {
            m61981g(this.f57471yN, C14445a.m66635a(getContext(), 90.0f));
        } else {
            this.f57471yN.setVisibility(0);
        }
        RewardActionBarControl.m61940a(interfaceC13437a, this.f57471yN, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_DEFAULT);
    }

    /* JADX INFO: renamed from: jr */
    private void m61986jr() {
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.view_stub_action_bar_landscape);
        if (viewStub != null) {
            this.f57470yM = (ActionBarAppLandscape) viewStub.inflate();
        } else {
            this.f57470yM = (ActionBarAppLandscape) findViewById(C14385R.id.ksad_video_play_bar_app_landscape);
        }
    }

    /* JADX INFO: renamed from: js */
    private void m61987js() {
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.view_stub_action_bar);
        if (viewStub != null) {
            this.f57471yN = (ActionBarAppPortrait) viewStub.inflate();
        } else {
            this.f57471yN = (ActionBarAppPortrait) findViewById(C14385R.id.ksad_video_play_bar_app_portrait);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m61975d(boolean z, InterfaceC13437a interfaceC13437a) {
        this.f57472yO.m62216a(this.mAdTemplate, new ActionBarH5.InterfaceC13475a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.10
            @Override // com.kwad.components.p890ad.reward.widget.actionbar.ActionBarH5.InterfaceC13475a
            /* JADX INFO: renamed from: P */
            public final void mo61995P(boolean z2) {
                C13438b.this.m61994O(z2);
            }
        });
        if (z) {
            m61981g(this.f57472yO, C14445a.m66635a(getContext(), 90.0f));
        } else {
            this.f57472yO.setVisibility(0);
        }
        RewardActionBarControl.m61940a(interfaceC13437a, this.f57472yO, RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_DEFAULT);
    }

    /* JADX INFO: renamed from: f */
    private void m61979f(final View view, int i) {
        m61970br();
        view.setVisibility(0);
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        ValueAnimator valueAnimatorM64766c = C13981x.m64766c(view, i, 0);
        this.f57466fp = valueAnimatorM64766c;
        valueAnimatorM64766c.setInterpolator(interpolatorCreate);
        this.f57466fp.setDuration(500L);
        this.f57466fp.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.11
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setVisibility(0);
            }
        });
        this.f57466fp.start();
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    private void m61981g(final View view, int i) {
        m61970br();
        view.setVisibility(0);
        ValueAnimator valueAnimatorM64765b = C13981x.m64765b(view, 0, i);
        this.f57466fp = valueAnimatorM64765b;
        valueAnimatorM64765b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f57466fp.setDuration(500L);
        this.f57466fp.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setVisibility(0);
            }
        });
        this.f57466fp.start();
    }

    /* JADX INFO: renamed from: h */
    private void m61983h(final View view, int i) {
        m61970br();
        view.setVisibility(0);
        ValueAnimator valueAnimatorM64765b = C13981x.m64765b(view, i, 0);
        this.f57466fp = valueAnimatorM64765b;
        valueAnimatorM64765b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f57466fp.setDuration(300L);
        this.f57466fp.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.b.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setVisibility(8);
            }
        });
        this.f57466fp.start();
    }

    /* JADX INFO: renamed from: jt */
    private void m61988jt() {
        m61987js();
        m61981g(this.f57471yN, C14445a.m66635a(getContext(), 90.0f));
    }

    /* JADX INFO: renamed from: ju */
    private void m61989ju() {
        ActionBarAppPortrait actionBarAppPortrait = this.f57471yN;
        if (actionBarAppPortrait != null) {
            actionBarAppPortrait.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: br */
    private void m61970br() {
        ValueAnimator valueAnimator = this.f57466fp;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f57466fp.cancel();
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m61994O(boolean z) {
        C14554b c14554bM67225ec = new C14554b().m67245f(this.f57143uj.mRootContainer.getTouchCoords()).m67225ec(z ? 1 : 153);
        C13290g c13290g = this.f57143uj;
        C13302b.m61171a(c13290g.mAdTemplate, "native_id", (String) null, c14554bM67225ec, c13290g.mReportExtData);
        this.f57143uj.f56632sy.mo60066dc();
    }
}
