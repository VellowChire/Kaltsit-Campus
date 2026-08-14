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
@InterfaceC10114vf(m49241vf = {0, 1, 151, 971})
public class HandLongPressView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f50233a;

    /* JADX INFO: renamed from: dt */
    public AnimatorSet f50234dt;

    /* JADX INFO: renamed from: i */
    public boolean f50235i;

    /* JADX INFO: renamed from: t */
    public CircleRippleView f50236t;

    /* JADX INFO: renamed from: vf */
    public Context f50237vf;

    /* JADX INFO: renamed from: w */
    public TextView f50238w;

    public HandLongPressView(Context context) {
        super(context);
        this.f50235i = true;
        this.f50237vf = context;
        this.f50234dt = new AnimatorSet();
        m53638t();
        m53635dt();
        post(new Runnable() { // from class: com.byazt.yu.HandLongPressView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) HandLongPressView.this.f50233a.getLayoutParams();
                layoutParams.topMargin = ((int) ((HandLongPressView.this.f50236t.getMeasuredHeight() / 2.0f) - C11201y.m54956vf(HandLongPressView.this.getContext(), 5.0f))) + ((int) C11201y.m54956vf(HandLongPressView.this.f50237vf, 20.0f));
                layoutParams.leftMargin = ((int) ((HandLongPressView.this.f50236t.getMeasuredWidth() / 2.0f) - C11201y.m54956vf(HandLongPressView.this.getContext(), 5.0f))) + ((int) C11201y.m54956vf(HandLongPressView.this.f50237vf, 20.0f));
                layoutParams.bottomMargin = (int) (((-HandLongPressView.this.f50236t.getMeasuredHeight()) / 2.0f) + C11201y.m54956vf(HandLongPressView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-HandLongPressView.this.f50236t.getMeasuredWidth()) / 2.0f) + C11201y.m54956vf(HandLongPressView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                HandLongPressView.this.f50233a.setLayoutParams(layoutParams);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private void m53638t() {
        this.f50236t = new CircleRippleView(this.f50237vf);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50237vf, 80.0f), (int) C11201y.m54956vf(this.f50237vf, 80.0f));
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.topMargin = (int) C11201y.m54956vf(this.f50237vf, 20.0f);
        int iM54956vf = (int) C11201y.m54956vf(this.f50237vf, 20.0f);
        layoutParams.leftMargin = iM54956vf;
        layoutParams.setMarginStart(iM54956vf);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.f50236t, layoutParams);
        this.f50236t.m53589vf();
        this.f50233a = new ImageView(this.f50237vf);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50237vf, 80.0f), (int) C11201y.m54956vf(this.f50237vf, 80.0f));
        C8819lg.m41042vf(this.f50237vf, "tt_splash_hand", this.f50233a, 320);
        addView(this.f50233a, layoutParams2);
        TextView textView = new TextView(this.f50237vf);
        this.f50238w = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) C11201y.m54956vf(this.f50237vf, 10.0f);
        addView(this.f50238w, layoutParams3);
    }

    /* JADX INFO: renamed from: dt */
    private void m53635dt() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50233a, "scaleX", 1.0f, 0.8f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.yu.HandLongPressView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(HandLongPressView.this.f50233a, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                HandLongPressView.this.f50233a.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (HandLongPressView.this.f50235i) {
                    HandLongPressView.this.f50236t.m53589vf();
                    HandLongPressView.this.f50236t.setAlpha(1.0f);
                } else {
                    HandLongPressView.this.f50236t.m53588a();
                    HandLongPressView.this.f50236t.setAlpha(0.0f);
                }
                HandLongPressView.this.f50235i = !r2.f50235i;
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f50233a, "scaleY", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f50234dt.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void setGuideText(String str) {
        this.f50238w.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.f50238w.setTextColor(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m53642vf() {
        this.f50234dt.start();
    }

    /* JADX INFO: renamed from: a */
    public void m53641a() {
        AnimatorSet animatorSet = this.f50234dt;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        CircleRippleView circleRippleView = this.f50236t;
        if (circleRippleView != null) {
            circleRippleView.m53588a();
        }
    }
}
