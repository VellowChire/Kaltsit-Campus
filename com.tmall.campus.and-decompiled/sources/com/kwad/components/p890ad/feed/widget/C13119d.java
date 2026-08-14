package com.kwad.components.p890ad.feed.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.widget.Key;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13119d extends FrameLayout {
    private int count;

    /* JADX INFO: renamed from: iA */
    private Animator f55503iA;

    /* JADX INFO: renamed from: iB */
    private Animation f55504iB;

    /* JADX INFO: renamed from: iC */
    private Animation f55505iC;

    /* JADX INFO: renamed from: iw */
    private ImageView f55506iw;

    /* JADX INFO: renamed from: ix */
    private ImageView f55507ix;

    /* JADX INFO: renamed from: iy */
    private ImageView f55508iy;

    /* JADX INFO: renamed from: iz */
    private Animator f55509iz;

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m59681f(C13119d c13119d) {
        int i = c13119d.count;
        c13119d.count = i + 1;
        return i;
    }

    public C13119d(@NonNull Context context) {
        this(context, null);
    }

    private C13119d(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    private C13119d(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.count = 0;
        m59671B(context);
    }

    /* JADX INFO: renamed from: B */
    private void m59671B(Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_promote_ad_click, this);
        this.f55506iw = (ImageView) findViewById(C14385R.id.ksad_inside_circle);
        this.f55507ix = (ImageView) findViewById(C14385R.id.ksad_outside_circle);
        this.f55508iy = (ImageView) findViewById(C14385R.id.ksad_hand);
    }

    /* JADX INFO: renamed from: cE */
    public final void m59684cE() {
        m59676cG();
        this.f55509iz.start();
    }

    /* JADX INFO: renamed from: cF */
    public final void m59685cF() {
        Animator animator = this.f55509iz;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f55503iA;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animation animation = this.f55504iB;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.f55505iC;
        if (animation2 != null) {
            animation2.cancel();
        }
    }

    /* JADX INFO: renamed from: cG */
    private void m59676cG() {
        this.f55509iz = m59677d(this.f55508iy);
        this.f55503iA = m59679e(this.f55508iy);
        this.f55504iB = m59672a(this.f55506iw, 0.45f, C14445a.m66635a(getContext(), 34.0f));
        this.f55505iC = m59672a(this.f55507ix, 0.5f, C14445a.m66635a(getContext(), 50.0f));
        this.f55509iz.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.d.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C13119d.this.f55506iw.startAnimation(C13119d.this.f55504iB);
                C13119d.this.f55507ix.startAnimation(C13119d.this.f55505iC);
                C13119d.this.f55503iA.start();
            }
        });
        this.f55503iA.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.d.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C13119d.m59681f(C13119d.this);
                if (C13119d.this.count >= 5) {
                    return;
                }
                C13119d.this.f55509iz.start();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private Animator m59677d(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, Key.ROTATION, 0.0f, -10.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, -C14445a.m66635a(getContext(), 9.5f));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -C14445a.m66635a(getContext(), 9.5f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        return animatorSet;
    }

    /* JADX INFO: renamed from: e */
    private Animator m59679e(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, Key.ROTATION, -10.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", -C14445a.m66635a(getContext(), 9.5f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "translationY", -C14445a.m66635a(getContext(), 9.5f), 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        return animatorSet;
    }

    /* JADX INFO: renamed from: a */
    private Animation m59672a(final View view, float f, int i) {
        float fM66635a = C14445a.m66635a(getContext(), 10.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, 0.0f);
        float f2 = i / fM66635a;
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f2, 1.0f, f2, 1, 0.5f, 1, 0.5f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setDuration(200L);
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: com.kwad.components.ad.feed.widget.d.3
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                view.setVisibility(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                view.setVisibility(4);
            }
        });
        return animationSet;
    }
}
