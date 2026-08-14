package com.byazt.p797yu;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1749})
public class PressButtonInteractView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f50270a;

    /* JADX INFO: renamed from: dt */
    public AnimatorSet f50271dt;

    /* JADX INFO: renamed from: i */
    public boolean f50272i;

    /* JADX INFO: renamed from: t */
    public SplashDiffuseView f50273t;

    /* JADX INFO: renamed from: vf */
    public Context f50274vf;

    public PressButtonInteractView(Context context) {
        super(context);
        this.f50272i = true;
        this.f50274vf = context;
        this.f50271dt = new AnimatorSet();
        m53661t();
        m53660dt();
        post(new Runnable() { // from class: com.byazt.yu.PressButtonInteractView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) PressButtonInteractView.this.f50270a.getLayoutParams();
                layoutParams.topMargin = (int) ((PressButtonInteractView.this.f50273t.getMeasuredHeight() / 2.0f) - C11201y.m54956vf(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((PressButtonInteractView.this.f50273t.getMeasuredWidth() / 2.0f) - C11201y.m54956vf(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-PressButtonInteractView.this.f50273t.getMeasuredHeight()) / 2.0f) + C11201y.m54956vf(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-PressButtonInteractView.this.f50273t.getMeasuredWidth()) / 2.0f) + C11201y.m54956vf(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                PressButtonInteractView.this.f50270a.setLayoutParams(layoutParams);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private void m53661t() {
        this.f50273t = new SplashDiffuseView(this.f50274vf);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50274vf, 40.0f), (int) C11201y.m54956vf(this.f50274vf, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.f50273t, layoutParams);
        this.f50270a = new ImageView(this.f50274vf);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50274vf, 62.0f), (int) C11201y.m54956vf(this.f50274vf, 62.0f));
        layoutParams2.gravity = 16;
        C8819lg.m41042vf(this.f50274vf, "tt_splash_hand", this.f50270a, 320);
        addView(this.f50270a, layoutParams2);
    }

    /* JADX INFO: renamed from: dt */
    private void m53660dt() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50270a, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.yu.PressButtonInteractView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(PressButtonInteractView.this.f50270a, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.start();
                PressButtonInteractView.this.f50270a.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (PressButtonInteractView.this.f50272i) {
                    PressButtonInteractView.this.f50273t.m53705vf();
                }
                PressButtonInteractView.this.f50272i = !r2.f50272i;
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f50270a, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(800L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f50271dt.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: vf */
    public void m53666vf() {
        this.f50271dt.start();
    }

    /* JADX INFO: renamed from: a */
    public void m53665a() {
        AnimatorSet animatorSet = this.f50271dt;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        SplashDiffuseView splashDiffuseView = this.f50273t;
        if (splashDiffuseView != null) {
            splashDiffuseView.m53704a();
        }
        ImageView imageView = this.f50270a;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }
}
