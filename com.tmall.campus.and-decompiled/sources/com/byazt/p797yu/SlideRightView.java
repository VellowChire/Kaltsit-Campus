package com.byazt.p797yu;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2426})
public class SlideRightView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f50324a;

    /* JADX INFO: renamed from: dt */
    public ImageView f50325dt;

    /* JADX INFO: renamed from: g */
    public AnimatorSet f50326g;

    /* JADX INFO: renamed from: i */
    public TextView f50327i;

    /* JADX INFO: renamed from: mj */
    public AnimatorSet f50328mj;

    /* JADX INFO: renamed from: t */
    public ImageView f50329t;

    /* JADX INFO: renamed from: vf */
    public Context f50330vf;

    /* JADX INFO: renamed from: w */
    public AnimatorSet f50331w;

    /* JADX INFO: renamed from: y */
    public AnimatorSet f50332y;

    public SlideRightView(Context context) {
        super(context);
        this.f50331w = new AnimatorSet();
        this.f50328mj = new AnimatorSet();
        this.f50332y = new AnimatorSet();
        this.f50326g = new AnimatorSet();
        this.f50330vf = context;
        m53694t();
    }

    /* JADX INFO: renamed from: t */
    private void m53694t() {
        ImageView imageView = new ImageView(this.f50330vf);
        this.f50325dt = imageView;
        C8819lg.m41041vf(this.f50330vf, "tt_splash_slide_right_bg", (View) imageView, 320);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        layoutParams.leftMargin = (int) C11201y.m54956vf(this.f50330vf, 30.0f);
        addView(this.f50325dt, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView2 = new ImageView(this.f50330vf);
        this.f50329t = imageView2;
        C8819lg.m41042vf(this.f50330vf, "tt_splash_slide_right_circle", imageView2, 320);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50330vf, 50.0f), (int) C11201y.m54956vf(this.f50330vf, 50.0f));
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = (int) C11201y.m54956vf(this.f50330vf, 30.0f);
        addView(this.f50329t, layoutParams2);
        ImageView imageView3 = new ImageView(this.f50330vf);
        this.f50324a = imageView3;
        C8819lg.m41042vf(this.f50330vf, "tt_splash_hand2", imageView3, 320);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50330vf, 80.0f), (int) C11201y.m54956vf(this.f50330vf, 80.0f));
        layoutParams3.gravity = 48;
        layoutParams3.leftMargin = (int) C11201y.m54956vf(this.f50330vf, 30.0f);
        addView(this.f50324a, layoutParams3);
        TextView textView = new TextView(this.f50330vf);
        this.f50327i = textView;
        textView.setTextColor(-1);
        this.f50327i.setSingleLine();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        addView(this.f50327i, layoutParams4);
        post(new Runnable() { // from class: com.byazt.yu.SlideRightView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) SlideRightView.this.f50324a.getLayoutParams();
                layoutParams5.topMargin = (int) ((SlideRightView.this.f50329t.getMeasuredHeight() / 2.0f) - C11201y.m54956vf(SlideRightView.this.getContext(), 7.0f));
                int iM54956vf = (-SlideRightView.this.f50329t.getMeasuredWidth()) + ((int) C11201y.m54956vf(SlideRightView.this.f50330vf, 30.0f));
                layoutParams5.leftMargin = iM54956vf;
                layoutParams5.setMarginStart(iM54956vf);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                SlideRightView.this.f50324a.setLayoutParams(layoutParams5);
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) SlideRightView.this.f50325dt.getLayoutParams();
                layoutParams6.topMargin = (int) ((SlideRightView.this.f50329t.getMeasuredHeight() / 2.0f) - C11201y.m54956vf(SlideRightView.this.getContext(), 5.0f));
                layoutParams6.leftMargin = (int) ((SlideRightView.this.f50329t.getMeasuredWidth() / 2.0f) + ((int) C11201y.m54956vf(SlideRightView.this.f50330vf, 30.0f)));
                layoutParams5.setMarginStart(layoutParams5.leftMargin);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                SlideRightView.this.f50325dt.setLayoutParams(layoutParams6);
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    private void m53691dt() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50324a, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f50329t, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f50329t, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f50325dt, "alpha", 0.0f, 1.0f);
        this.f50332y.setDuration(300L);
        this.f50332y.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f50324a, "translationX", 0.0f, C11201y.m54956vf(getContext(), 90.0f));
        objectAnimatorOfFloat5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) C11201y.m54956vf(getContext(), 90.0f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.yu.SlideRightView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) SlideRightView.this.f50325dt.getLayoutParams();
                layoutParams.width = num.intValue();
                SlideRightView.this.f50325dt.setLayoutParams(layoutParams);
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f50329t, "translationX", 0.0f, C11201y.m54956vf(getContext(), 90.0f));
        objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.f50326g.setDuration(1500L);
        this.f50326g.playTogether(objectAnimatorOfFloat5, valueAnimatorOfInt, objectAnimatorOfFloat6);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.f50324a, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.f50325dt, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.f50329t, "alpha", 1.0f, 0.0f);
        this.f50328mj.setDuration(50L);
        this.f50328mj.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
        this.f50331w.playSequentially(this.f50332y, this.f50326g, this.f50328mj);
    }

    /* JADX INFO: renamed from: vf */
    public void m53697vf() {
        m53691dt();
        this.f50331w.start();
        this.f50331w.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.yu.SlideRightView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                SlideRightView.this.postDelayed(new Runnable() { // from class: com.byazt.yu.SlideRightView.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SlideRightView.this.f50331w.start();
                    }
                }, 200L);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m53696a() {
        try {
            AnimatorSet animatorSet = this.f50331w;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f50332y;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.f50326g;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.f50328mj;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable unused) {
        }
    }

    public void setGuideText(String str) {
        this.f50327i.setText(str);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
