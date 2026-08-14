package com.byazt.p703uo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 2144})
public class ShakeButton extends Button {

    /* JADX INFO: renamed from: vf */
    public ValueAnimator f46240vf;

    public ShakeButton(Context context) {
        super(context);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m49935vf();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f46240vf;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f46240vf.removeAllListeners();
            this.f46240vf.removeAllUpdateListeners();
            this.f46240vf = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m49935vf() {
        ValueAnimator valueAnimator = this.f46240vf;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f46240vf.removeAllListeners();
            this.f46240vf.removeAllUpdateListeners();
            this.f46240vf = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f46240vf = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1300L);
        this.f46240vf.setInterpolator(new LinearInterpolator());
        this.f46240vf.setRepeatCount(-1);
        this.f46240vf.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.uo.ShakeButton.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float animatedFraction = valueAnimator2.getAnimatedFraction();
                ShakeButton.this.setRotation((float) (((double) ((1.0f - animatedFraction) * 6.0f)) * Math.cos(((double) (animatedFraction * 10.0f)) * 3.141592653589793d)));
            }
        });
        this.f46240vf.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.uo.ShakeButton.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                super.onAnimationEnd(animator);
                ShakeButton.this.setRotation(6.0f);
            }
        });
        this.f46240vf.start();
    }
}
