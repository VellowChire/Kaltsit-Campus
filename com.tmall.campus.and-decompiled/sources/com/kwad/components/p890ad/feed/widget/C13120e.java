package com.kwad.components.p890ad.feed.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13120e extends FrameLayout {

    /* JADX INFO: renamed from: iE */
    private View f55514iE;

    /* JADX INFO: renamed from: iF */
    private ImageView f55515iF;

    /* JADX INFO: renamed from: iG */
    @Nullable
    private Animator f55516iG;

    /* JADX INFO: renamed from: iH */
    private InterfaceC15645d f55517iH;

    public final void setOnViewEventListener(InterfaceC15645d interfaceC15645d) {
        this.f55517iH = interfaceC15645d;
    }

    public C13120e(@NonNull Context context) {
        this(context, null);
    }

    private C13120e(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    private C13120e(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        init(context);
    }

    private void init(Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_feed_shake, this);
        setClickable(false);
        this.f55514iE = findViewById(C14385R.id.ksad_feed_shake_bg);
        this.f55515iF = (ImageView) findViewById(C14385R.id.ksad_feed_shake_icon);
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m59696a(final AnimatorListenerAdapter animatorListenerAdapter) {
        Animator animator = this.f55516iG;
        if (animator != null) {
            animator.cancel();
            this.f55516iG = null;
        }
        this.f55515iF.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.e.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13120e c13120e = C13120e.this;
                c13120e.f55516iG = c13120e.m59692cH();
                if (C13120e.this.f55516iG != null) {
                    C13120e.this.f55516iG.addListener(animatorListenerAdapter);
                    C13120e.this.f55516iG.start();
                } else {
                    animatorListenerAdapter.onAnimationEnd(null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cH */
    public Animator m59692cH() {
        View view = this.f55514iE;
        if (view == null || this.f55515iF == null || view.getWidth() + this.f55514iE.getHeight() == 0 || this.f55515iF.getWidth() + this.f55515iF.getHeight() == 0) {
            return null;
        }
        Animator animatorM59693cI = m59693cI();
        Animator animatorM59686a = m59686a(this.f55515iF, 100L, 16.0f);
        Animator animatorM59694cJ = m59694cJ();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM59693cI, animatorM59686a, animatorM59694cJ);
        return animatorSet;
    }

    /* JADX INFO: renamed from: a */
    private Animator m59686a(View view, long j, float f) {
        if (view == null) {
            return null;
        }
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.22f, 0.59f, 0.36f, 1.0f);
        this.f55515iF.setPivotX(view.getWidth());
        this.f55515iF.setPivotY(view.getHeight());
        Animator animatorM64764a = C13981x.m64764a(view, interpolatorCreate, 100L, 16.0f);
        Animator animatorM64764a2 = C13981x.m64764a(view, interpolatorCreate, 100L, 16.0f);
        Animator animatorM64764a3 = C13981x.m64764a(view, interpolatorCreate, 100L, 16.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM64764a, animatorM64764a2, animatorM64764a3);
        return animatorSet;
    }

    /* JADX INFO: renamed from: cI */
    private Animator m59693cI() {
        Animator animatorM59690c = m59690c(this.f55514iE, C14445a.m66635a(getContext(), 128.0f));
        Animator animatorM59690c2 = m59690c(this.f55515iF, C14445a.m66635a(getContext(), 71.11f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(500L);
        animatorSet.playTogether(animatorM59690c, animatorM59690c2);
        return animatorSet;
    }

    /* JADX INFO: renamed from: cJ */
    private Animator m59694cJ() {
        Animator animatorM59695f = m59695f(this.f55514iE);
        Animator animatorM59695f2 = m59695f(this.f55515iF);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(500L);
        animatorSet.playTogether(animatorM59695f, animatorM59695f2);
        return animatorSet;
    }

    /* JADX INFO: renamed from: c */
    private Animator m59690c(final View view, int i) {
        if (view == null) {
            return null;
        }
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight() / 2.0f);
        float fMin = i / Math.min(view.getHeight(), view.getWidth());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", fMin, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", fMin, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setDuration(500L);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.e.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                view.setVisibility(0);
                view.setClickable(true);
                new GestureDetectorOnGestureListenerC15649h(view, C13120e.this.f55517iH);
            }
        });
        return animatorSet;
    }

    /* JADX INFO: renamed from: f */
    private Animator m59695f(final View view) {
        if (view == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.setDuration(500L);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.e.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setVisibility(8);
            }
        });
        return animatorSet;
    }
}
