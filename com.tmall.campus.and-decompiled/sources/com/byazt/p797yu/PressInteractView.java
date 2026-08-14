package com.byazt.p797yu;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2411})
public class PressInteractView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f50277a;

    /* JADX INFO: renamed from: dt */
    public AnimatorSet f50278dt;

    /* JADX INFO: renamed from: i */
    public boolean f50279i;

    /* JADX INFO: renamed from: t */
    public SplashDiffuseView f50280t;

    /* JADX INFO: renamed from: vf */
    public Context f50281vf;

    /* JADX INFO: renamed from: w */
    public TextView f50282w;

    public PressInteractView(Context context) {
        super(context);
        this.f50279i = true;
        this.f50281vf = context;
        this.f50278dt = new AnimatorSet();
        m53671t();
        m53668dt();
        post(new Runnable() { // from class: com.byazt.yu.PressInteractView.1
            @Override // java.lang.Runnable
            public void run() {
                int iM54956vf = (int) C11201y.m54956vf(PressInteractView.this.f50281vf, 50.0f);
                int iM54956vf2 = (int) C11201y.m54956vf(PressInteractView.this.f50281vf, 50.0f);
                if (PressInteractView.this.f50280t.getMeasuredHeight() > 0) {
                    iM54956vf = PressInteractView.this.f50280t.getMeasuredHeight();
                }
                if (PressInteractView.this.f50280t.getMeasuredWidth() > 0) {
                    iM54956vf2 = PressInteractView.this.f50280t.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) PressInteractView.this.f50277a.getLayoutParams();
                layoutParams.topMargin = ((int) ((iM54956vf / 2.0f) - C11201y.m54956vf(PressInteractView.this.getContext(), 5.0f))) + ((int) C11201y.m54956vf(PressInteractView.this.f50281vf, 40.0f));
                layoutParams.leftMargin = ((int) ((iM54956vf2 / 2.0f) - C11201y.m54956vf(PressInteractView.this.getContext(), 5.0f))) + ((int) C11201y.m54956vf(PressInteractView.this.f50281vf, 20.0f));
                layoutParams.bottomMargin = (int) (((-iM54956vf) / 2.0f) + C11201y.m54956vf(PressInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-iM54956vf2) / 2.0f) + C11201y.m54956vf(PressInteractView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                PressInteractView.this.f50277a.setLayoutParams(layoutParams);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private void m53671t() {
        this.f50280t = new SplashDiffuseView(this.f50281vf);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50281vf, 50.0f), (int) C11201y.m54956vf(this.f50281vf, 50.0f));
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.topMargin = (int) C11201y.m54956vf(this.f50281vf, 40.0f);
        int iM54956vf = (int) C11201y.m54956vf(this.f50281vf, 20.0f);
        layoutParams.leftMargin = iM54956vf;
        layoutParams.setMarginStart(iM54956vf);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.f50280t, layoutParams);
        this.f50277a = new ImageView(this.f50281vf);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50281vf, 78.0f), (int) C11201y.m54956vf(this.f50281vf, 78.0f));
        C8819lg.m41042vf(this.f50281vf, "tt_splash_hand", this.f50277a, 320);
        addView(this.f50277a, layoutParams2);
        TextView textView = new TextView(this.f50281vf);
        this.f50282w = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) C11201y.m54956vf(this.f50281vf, 10.0f);
        addView(this.f50282w, layoutParams3);
        this.f50282w.setVisibility(8);
    }

    /* JADX INFO: renamed from: dt */
    private void m53668dt() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50277a, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.yu.PressInteractView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(PressInteractView.this.f50277a, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                PressInteractView.this.f50277a.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (PressInteractView.this.f50279i) {
                    PressInteractView.this.f50280t.m53705vf();
                }
                PressInteractView.this.f50279i = !r2.f50279i;
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f50277a, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f50278dt.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void setGuideText(String str) {
        this.f50282w.setVisibility(0);
        this.f50282w.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.f50282w.setTextColor(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m53675vf() {
        this.f50278dt.start();
    }

    /* JADX INFO: renamed from: a */
    public void m53674a() {
        AnimatorSet animatorSet = this.f50278dt;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        SplashDiffuseView splashDiffuseView = this.f50280t;
        if (splashDiffuseView != null) {
            splashDiffuseView.m53704a();
        }
        ImageView imageView = this.f50277a;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }
}
