package com.kwad.components.p890ad.reward.presenter;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.ad.reward.presenter.RewardPreEndCardPresenter;
import com.kwad.components.core.p1001j.C13761a;
import com.kwad.components.core.p1001j.C13763c;
import com.kwad.components.core.p1001j.C13765e;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.webview.jshandler.C14094y;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.p932l.C13221b;
import com.kwad.components.p890ad.reward.C13269d;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.local.C15069a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C13447s extends C13385b implements InterfaceC13279g, C13761a.a, C14094y.b {

    /* JADX INFO: renamed from: bT */
    private List<C13763c> f57583bT;

    /* JADX INFO: renamed from: sE */
    @Nullable
    private C13269d f57586sE;

    /* JADX INFO: renamed from: ww */
    private ImageView f57587ww;

    /* JADX INFO: renamed from: xA */
    private int f57588xA;

    /* JADX INFO: renamed from: xB */
    private View f57589xB;

    /* JADX INFO: renamed from: xC */
    private FrameLayout f57590xC;

    /* JADX INFO: renamed from: xD */
    private Animator f57591xD;

    /* JADX INFO: renamed from: xE */
    private Animator f57592xE;

    /* JADX INFO: renamed from: xF */
    private Animator f57593xF;

    /* JADX INFO: renamed from: xG */
    private AdTemplate f57594xG;

    /* JADX INFO: renamed from: xO */
    private boolean f57602xO;

    /* JADX INFO: renamed from: xx */
    private View f57604xx;

    /* JADX INFO: renamed from: xy */
    private KsLogoView f57605xy;

    /* JADX INFO: renamed from: xz */
    private DetailVideoView f57606xz;

    /* JADX INFO: renamed from: xw */
    @RewardPreEndCardPresenter.PreEndPageStatus
    private int f57603xw = 1;

    /* JADX INFO: renamed from: xH */
    private long f57595xH = 500;

    /* JADX INFO: renamed from: xI */
    private long f57596xI = 50;

    /* JADX INFO: renamed from: xJ */
    private float f57597xJ = 1.2254902f;

    /* JADX INFO: renamed from: xK */
    private float f57598xK = 0.80472106f;

    /* JADX INFO: renamed from: xL */
    private float f57599xL = 0.0f;

    /* JADX INFO: renamed from: xM */
    private boolean f57600xM = false;
    private long showTime = -1;

    /* JADX INFO: renamed from: xN */
    private long f57601xN = -1;

    /* JADX INFO: renamed from: kf */
    private C14012m f57585kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.s.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            C13447s.this.m62105n(j2);
        }
    };

    /* JADX INFO: renamed from: fl */
    private InterfaceC15249a f57584fl = new InterfaceC15249a() { // from class: com.kwad.components.ad.reward.presenter.s.5
        @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
        /* JADX INFO: renamed from: a */
        public final void mo59194a(C15252a c15252a) {
            if (c15252a != null && !C15136e.m69158b(C13447s.this.mAdTemplate, c15252a.creativeId, c15252a.adStyle)) {
                C13763c c13763cM61017a = C13290g.m61017a((List<C13763c>) C13447s.this.f57583bT, c15252a.creativeId);
                if (c13763cM61017a != null) {
                    C13447s.this.f57143uj.m61060a(c13763cM61017a);
                    return;
                }
                return;
            }
            C13447s.this.f57143uj.f56632sy.mo60066dc();
        }
    };

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    public final int getPriority() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m62105n(long j) {
        AdTemplate adTemplate = this.f57594xG;
        if (adTemplate == null || this.f57602xO) {
            return;
        }
        if (this.showTime <= 0) {
            this.showTime = C15133b.m69048db(adTemplate);
            this.f57601xN = C15133b.m69047da(this.f57594xG) + this.showTime;
        }
        long j2 = this.showTime;
        if (j2 > 0 && !this.f57600xM && j > j2) {
            this.f57602xO = !m62090K(true);
            C14994c.m68247d("RewardPreEndCardPresenter", "showError: " + this.f57602xO);
            if (this.f57602xO) {
                return;
            } else {
                this.f57600xM = true;
            }
        }
        boolean z = this.f57603xw == 3;
        long j3 = this.f57601xN;
        if (j3 <= 0 || z || j <= j3) {
            return;
        }
        m62091L(true);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57604xx = findViewById(C14385R.id.ksad_middle_end_card);
        this.f57606xz = (DetailVideoView) findViewById(C14385R.id.ksad_video_player);
        this.f57605xy = (KsLogoView) findViewById(C14385R.id.ksad_splash_logo_container);
        this.f57587ww = (ImageView) findViewById(C14385R.id.ksad_blur_video_cover);
        this.f57589xB = findViewById(C14385R.id.ksad_play_web_card_webView);
        this.f57590xC = (FrameLayout) findViewById(C14385R.id.ksad_middle_end_card_webview_container);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.f56633sz.m61281a(this.f57585kf);
        this.f57143uj.m61068b((InterfaceC13279g) this);
        this.f57143uj.m61059a(this);
        this.f57588xA = C14445a.m66633M(this.f57606xz);
        C14445a.m66665q(this.f57606xz, 49);
        this.f57605xy.m65454bl(this.mAdTemplate);
    }

    /* JADX INFO: renamed from: f */
    private void m62101f(List<AdTemplate> list) {
        C13269d c13269d = new C13269d(list, this.f57143uj.mReportExtData, this);
        this.f57586sE = c13269d;
        this.f57143uj.f56609sE = c13269d;
        c13269d.setShowLandingPage(C15133b.m69051de(this.mAdTemplate));
        this.f57586sE.m60602a(this.f57584fl);
        C13269d c13269d2 = this.f57586sE;
        FrameLayout frameLayout = this.f57590xC;
        C13290g c13290g = this.f57143uj;
        c13269d2.mo60597a(frameLayout, c13290g.mRootContainer, this.mAdTemplate, c13290g.mApkDownloadHelper, c13290g.mScreenOrientation);
        C14994c.m68247d("RewardPreEndCardPresenter", "startPreloadWebView");
        this.f57586sE.m60600a(new C13221b.b() { // from class: com.kwad.components.ad.reward.presenter.s.2
            @Override // com.kwad.components.p890ad.p932l.C13221b.b
            /* JADX INFO: renamed from: jg */
            public final void mo60616jg() {
                C14994c.m68247d("RewardPreEndCardPresenter", "onPreloadSuccess");
                C13447s.this.f57143uj.f56641th = true;
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13290g c13290g = this.f57143uj;
        c13290g.f56641th = false;
        c13290g.f56633sz.m61283b(this.f57585kf);
        this.f57143uj.m61077c(this);
        this.f57143uj.m61075b((C13761a.a) this);
        C13269d c13269d = this.f57586sE;
        if (c13269d != null) {
            c13269d.m60612oe();
        }
        Animator animator = this.f57593xF;
        if (animator != null) {
            animator.cancel();
        }
        DetailVideoView detailVideoView = this.f57606xz;
        if (detailVideoView != null) {
            C14445a.m66665q(detailVideoView, this.f57588xA);
        }
        Animator animator2 = this.f57591xD;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.f57593xF = null;
        this.f57591xD = null;
    }

    /* JADX INFO: renamed from: K */
    private boolean m62090K(boolean z) {
        int iM62098b = m62098b(m62103je());
        m62097al(iM62098b);
        C13269d c13269d = this.f57586sE;
        boolean zM60605bc = c13269d != null ? c13269d.m60605bc() : false;
        C14994c.m68247d("RewardPreEndCardPresenter", "webLoadSuccess: " + zM60605bc);
        if (!zM60605bc) {
            return false;
        }
        int iM62092a = m62092a(m62103je());
        float f = -iM62098b;
        this.f57599xL = f;
        Animator animatorM62094a = m62094a(true, f, iM62092a, true, z);
        this.f57591xD = animatorM62094a;
        animatorM62094a.start();
        Animator animatorM62102jd = m62102jd();
        this.f57593xF = animatorM62102jd;
        animatorM62102jd.start();
        this.f57603xw = 2;
        return true;
    }

    /* JADX INFO: renamed from: al */
    private void m62097al(int i) {
        ViewGroup.LayoutParams layoutParams = this.f57604xx.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.height = i;
            layoutParams2.bottomMargin = -i;
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, i);
            layoutParams3.height = i;
            layoutParams3.bottomMargin = -i;
            this.f57604xx.setLayoutParams(layoutParams3);
        }
    }

    /* JADX INFO: renamed from: L */
    private void m62091L(boolean z) {
        Animator animatorM62094a = m62094a(false, (m62103je() - m62104jf()) + this.f57599xL, m62092a(m62104jf()), false, z);
        this.f57592xE = animatorM62094a;
        animatorM62094a.start();
        C15069a.m68549LY();
        C15069a.m68556cG(this.f57594xG);
        this.f57603xw = 3;
        C13269d c13269d = this.f57586sE;
        if (c13269d != null) {
            c13269d.m60971gG();
        }
    }

    /* JADX INFO: renamed from: jd */
    private Animator m62102jd() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f57589xB, "alpha", 255.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
        objectAnimatorOfFloat.setDuration(200L);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: a */
    private Animator m62094a(boolean z, float f, int i, boolean z2, boolean z3) {
        ValueAnimator valueAnimatorOfFloat;
        C14994c.m68247d("RewardPreEndCardPresenter", "getUpAnimator: translationY0: " + f + ", videoTargetHeight: " + i);
        if (z) {
            valueAnimatorOfFloat = ObjectAnimator.ofFloat(this.f57604xx, "translationY", f);
        } else {
            int height = this.f57604xx.getHeight();
            final ViewGroup.LayoutParams layoutParams = this.f57604xx.getLayoutParams();
            valueAnimatorOfFloat = ValueAnimator.ofFloat(height, Math.abs(f));
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.s.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    layoutParams.height = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    C13447s.this.f57604xx.setLayoutParams(layoutParams);
                }
            });
        }
        ObjectAnimator objectAnimatorOfFloat = z2 ? ObjectAnimator.ofFloat(this.f57605xy, "alpha", 0.0f, 255.0f) : null;
        final ViewGroup.LayoutParams layoutParams2 = this.f57587ww.getLayoutParams();
        ValueAnimator valueAnimatorM64785a = this.f57606xz.m64785a(this.mAdTemplate, i, new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.s.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams3 = layoutParams2;
                if (layoutParams3 != null) {
                    layoutParams3.height = iIntValue;
                    C13447s.this.f57587ww.setLayoutParams(layoutParams2);
                }
            }
        });
        long j = z3 ? this.f57595xH : this.f57596xI;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(interpolatorCreate);
        if (objectAnimatorOfFloat != null) {
            if (z3) {
                animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat, valueAnimatorM64785a);
            } else {
                animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat);
            }
        } else if (z3) {
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorM64785a);
        } else {
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        return animatorSet;
    }

    /* JADX INFO: renamed from: a */
    private int m62092a(float f) {
        return (int) (C14445a.m66662k(getActivity()) - f);
    }

    /* JADX INFO: renamed from: b */
    private int m62098b(float f) {
        return (int) (f + getContext().getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_middle_end_card_logo_view_height) + getContext().getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_middle_end_card_logo_view_margin_bottom));
    }

    /* JADX INFO: renamed from: je */
    private float m62103je() {
        return C14445a.m66661j(getActivity()) / this.f57597xJ;
    }

    /* JADX INFO: renamed from: jf */
    private float m62104jf() {
        return C14445a.m66661j(getActivity()) / this.f57598xK;
    }

    @Override // com.kwad.components.core.p1001j.C13761a.a
    public final void onError(int i, String str) {
        C14994c.m68256w("RewardPreEndCardPresenter", "onError : msg " + str);
    }

    @Override // com.kwad.components.core.p1001j.C13761a.a
    public final void onRequestResult(int i) {
        C14994c.m68256w("RewardPreEndCardPresenter", "onRequestResult : adNumber " + i);
    }

    @Override // com.kwad.components.core.p1001j.C13761a.a
    /* JADX INFO: renamed from: e */
    public final void mo60131e(@Nullable List<C13763c> list) {
        C14994c.m68247d("RewardPreEndCardPresenter", "onInnerAdLoad: " + list);
        if (list == null || list.size() == 0) {
            return;
        }
        this.f57594xG = list.get(0).getAdTemplate();
        this.f57583bT = list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mAdTemplate);
        arrayList.addAll(C13763c.m63952q(list));
        m62101f(arrayList);
    }

    @Override // com.kwad.components.core.webview.jshandler.C14094y.b
    /* JADX INFO: renamed from: aa */
    public final void mo61196aa(AdTemplate adTemplate) {
        C13763c c13763c = new C13763c(adTemplate, C13765e.AGGREGATION);
        C13290g c13290g = this.f57143uj;
        if (c13290g != null) {
            c13290g.m61076b(c13763c);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    /* JADX INFO: renamed from: dd */
    public final void mo59968dd() {
        int i;
        if (this.f57594xG == null || (i = this.f57603xw) == 3) {
            return;
        }
        if (i == 1) {
            m62090K(false);
            m62091L(false);
        } else if (i == 2) {
            m62091L(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC13279g interfaceC13279g) {
        return getPriority() - interfaceC13279g.getPriority();
    }
}
