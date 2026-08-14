package com.kwad.components.p890ad.reward.presenter.platdetail;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.reward.p953m.C13339b;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15589bo;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13443b extends C13385b {

    /* JADX INFO: renamed from: yA */
    private Animator f57533yA;

    /* JADX INFO: renamed from: yB */
    private Animator f57534yB;

    /* JADX INFO: renamed from: yC */
    private Animator f57535yC;

    /* JADX INFO: renamed from: yF */
    private C15589bo f57538yF;

    /* JADX INFO: renamed from: yG */
    private C15589bo f57539yG;

    /* JADX INFO: renamed from: yu */
    private View f57544yu;

    /* JADX INFO: renamed from: yv */
    private View f57545yv;

    /* JADX INFO: renamed from: yw */
    private View f57546yw;

    /* JADX INFO: renamed from: yx */
    private View f57547yx;

    /* JADX INFO: renamed from: yr */
    private final long f57541yr = 1600;

    /* JADX INFO: renamed from: ys */
    private final long f57542ys = C3774b.f5560a;

    /* JADX INFO: renamed from: yt */
    private final long f57543yt = 5000;

    /* JADX INFO: renamed from: yy */
    private boolean f57548yy = false;

    /* JADX INFO: renamed from: yz */
    private boolean f57549yz = false;

    /* JADX INFO: renamed from: yD */
    private Animator f57536yD = null;

    /* JADX INFO: renamed from: yE */
    private long f57537yE = C3774b.f5560a;

    /* JADX INFO: renamed from: yH */
    private Interpolator f57540yH = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);

    /* JADX INFO: renamed from: kf */
    private C14012m f57532kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.b.1

        /* JADX INFO: renamed from: yI */
        private boolean f57550yI = false;

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            C13443b.this.f57548yy = false;
            C14994c.m68247d("RewardImagePlayerPresenter", "onMediaPlayStart : ");
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            if (j2 < C13443b.this.f57537yE || this.f57550yI) {
                return;
            }
            this.f57550yI = true;
            C13443b.this.m62067jq();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayPaused() {
            super.onMediaPlayPaused();
            C13443b.this.f57548yy = true;
            C14994c.m68247d("RewardImagePlayerPresenter", "onMediaPlayPaused : ");
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlaying() {
            super.onMediaPlaying();
            C13443b.this.f57548yy = false;
            C14994c.m68247d("RewardImagePlayerPresenter", "onMediaPlaying : ");
            if (C13443b.this.f57536yD == null || C13443b.this.f57536yD.isRunning()) {
                return;
            }
            C13443b.this.f57536yD.start();
            C13443b.m62045a(C13443b.this, (Animator) null);
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Animator m62045a(C13443b c13443b, Animator animator) {
        c13443b.f57536yD = null;
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ View m62051b(C13443b c13443b, View view) {
        c13443b.f57545yv = null;
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m62054b(C13443b c13443b, boolean z) {
        c13443b.f57549yz = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ View m62057c(C13443b c13443b, View view) {
        c13443b.f57546yw = null;
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ View m62059d(C13443b c13443b, View view) {
        c13443b.f57547yx = null;
        return null;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        m62065jo();
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.f56633sz.m61281a(this.f57532kf);
        FrameLayout frameLayoutM61264T = this.f57143uj.f56633sz.m61289lu().m61264T(getContext());
        this.f57544yu = frameLayoutM61264T;
        if (frameLayoutM61264T.getParent() != null) {
            return;
        }
        ((FrameLayout) findViewById(C14385R.id.ksad_reward_play_layout)).addView(this.f57544yu, -1, -1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = -this.f57538yF.getHeight();
        ViewGroup viewGroup = (FrameLayout) findViewById(C14385R.id.ksad_root_container);
        View viewM62066jp = m62066jp();
        this.f57545yv = viewM62066jp;
        viewGroup.addView(viewM62066jp, -1, -1);
        View viewM62046a = m62046a(C14385R.drawable.ksad_image_player_sweep1, viewGroup);
        this.f57546yw = viewM62046a;
        viewGroup.addView(viewM62046a, layoutParams);
        View viewM62046a2 = m62046a(C14385R.drawable.ksad_image_player_sweep2, viewGroup);
        this.f57547yx = viewM62046a2;
        viewGroup.addView(viewM62046a2, layoutParams);
    }

    /* JADX INFO: renamed from: jo */
    private void m62065jo() {
        this.f57538yF = new C15589bo(getContext().getResources().getDimensionPixelSize(C14385R.dimen.ksad_image_player_sweep_wave_width_start), getContext().getResources().getDimensionPixelSize(C14385R.dimen.ksad_image_player_sweep_wave_height_start));
        this.f57539yG = new C15589bo(getContext().getResources().getDimensionPixelSize(C14385R.dimen.ksad_image_player_sweep_wave_width_end), getContext().getResources().getDimensionPixelSize(C14385R.dimen.ksad_image_player_sweep_wave_height_end));
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57548yy = true;
        Animator animator = this.f57534yB;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f57533yA;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.f57535yC;
        if (animator3 != null) {
            animator3.cancel();
        }
        this.f57143uj.f56633sz.m61283b(this.f57532kf);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.f57544yu = null;
        C13339b c13339bM61289lu = this.f57143uj.f56633sz.m61289lu();
        if (c13339bM61289lu != null) {
            c13339bM61289lu.release();
        }
    }

    /* JADX INFO: renamed from: jp */
    private View m62066jp() {
        ImageView imageView = new ImageView(getContext());
        imageView.setClickable(false);
        imageView.setFocusable(false);
        imageView.setFocusableInTouchMode(false);
        imageView.setLongClickable(false);
        imageView.setBackgroundColor(Color.parseColor("#222222"));
        imageView.setAlpha(0.2f);
        return imageView;
    }

    /* JADX INFO: renamed from: a */
    private View m62046a(@DrawableRes int i, ViewGroup viewGroup) {
        ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(C14385R.layout.ksad_image_player_sweep, viewGroup, false);
        imageView.setImageDrawable(getContext().getResources().getDrawable(i));
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public void m62067jq() {
        this.f57533yA = m62050b(this.f57544yu, 1600L);
        this.f57534yB = m62044a(this.f57546yw, this.f57547yx);
        this.f57535yC = m62055c(this.f57544yu, 1600L);
        this.f57533yA.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.b.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C13443b.m62069q(C13443b.this.f57545yv);
                C13443b.m62051b(C13443b.this, (View) null);
                if (C13443b.this.f57549yz) {
                    return;
                }
                C13443b c13443b = C13443b.this;
                c13443b.m62047a(c13443b.f57534yB);
            }
        });
        this.f57534yB.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.b.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                C13443b.m62054b(C13443b.this, true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C13443b c13443b = C13443b.this;
                c13443b.m62047a(c13443b.f57535yC);
                C13443b.m62069q(C13443b.this.f57546yw);
                C13443b.m62069q(C13443b.this.f57547yx);
                C13443b.m62057c(C13443b.this, (View) null);
                C13443b.m62059d(C13443b.this, null);
            }
        });
        this.f57535yC.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.b.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C13443b c13443b = C13443b.this;
                c13443b.m62047a(c13443b.f57535yC);
            }
        });
        m62047a(this.f57533yA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62047a(@NonNull Animator animator) {
        if (!this.f57548yy) {
            animator.start();
        } else {
            this.f57536yD = animator;
        }
    }

    /* JADX INFO: renamed from: a */
    private Animator m62044a(View view, View view2) {
        Animator animatorM62068p = m62068p(view);
        Animator animatorM62068p2 = m62068p(view2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, animatorM62068p2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(animatorM62068p, animatorSet);
        return animatorSet2;
    }

    /* JADX INFO: renamed from: p */
    private Animator m62068p(View view) {
        if (this.f57538yF == null || this.f57539yG == null) {
            m62065jo();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", -(C14445a.getScreenHeight(getContext()) + ((this.f57539yG.getHeight() + this.f57538yF.getHeight()) / 2)));
        float fM71186Ww = this.f57539yG.m71186Ww() / this.f57538yF.m71186Ww();
        float fM71187Wx = this.f57539yG.m71187Wx() / this.f57538yF.m71187Wx();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, fM71186Ww);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, fM71187Wx);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.8f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(C3774b.f5560a);
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat4);
        animatorSet.setInterpolator(this.f57540yH);
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    private Animator m62050b(View view, long j) {
        float[] fArr = {1.0f, 1.106f, 1.0f, 1.106f, 1.0f};
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", fArr);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", fArr);
        AnimatorSet animatorSet = new AnimatorSet();
        View view2 = this.f57545yv;
        if (view2 != null) {
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, ObjectAnimator.ofFloat(view2, "alpha", 0.2f, 0.0f));
        } else {
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        }
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(this.f57540yH);
        return animatorSet;
    }

    /* JADX INFO: renamed from: c */
    private Animator m62055c(View view, long j) {
        Animator animatorM62050b = m62050b(view, 1600L);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration(5000L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM62050b, objectAnimatorOfFloat);
        animatorSet.setDuration(1600L);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static void m62069q(View view) {
        if (view != null) {
            try {
                if (view.getParent() != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
    }
}
