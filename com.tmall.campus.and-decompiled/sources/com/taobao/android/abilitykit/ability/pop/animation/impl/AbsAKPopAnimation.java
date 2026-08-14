package com.taobao.android.abilitykit.ability.pop.animation.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.taobao.android.abilitykit.ability.pop.PopConfiguration;
import com.taobao.android.abilitykit.ability.pop.animation.AnimatorWrapper;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimationCallback;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsAKPopAnimation<InAnimation extends Animator, OutAnimation extends Animator> implements IAKPopAnimation, Cloneable {
    protected int duration = PopConfiguration.getShowDuration();
    protected Object inAnimateValue;

    @Nullable
    private InAnimation mInAnimator;

    @Nullable
    private OutAnimation mOutAnimator;
    protected Object outAnimateValue;

    @NonNull
    public abstract InAnimation createInAnimator(@NonNull View view);

    @NonNull
    public abstract OutAnimation createOutAnimator(@NonNull View view);

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public boolean isAnimating() {
        InAnimation inanimation = this.mInAnimator;
        if (inanimation != null && inanimation.isStarted()) {
            return true;
        }
        OutAnimation outanimation = this.mOutAnimator;
        return outanimation != null && outanimation.isStarted();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public long showDurationInMills() {
        return this.duration;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public long dismissDurationInMills() {
        return PopConfiguration.getHideDuration();
    }

    public Interpolator provideInInterpolator() {
        return new FastOutSlowInInterpolator();
    }

    public Interpolator provideOutInterpolator() {
        return new FastOutSlowInInterpolator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public InAnimation getInAnimator(@NonNull View view) {
        InAnimation inanimation = (InAnimation) createInAnimator(view);
        this.mInAnimator = inanimation;
        inanimation.setDuration(showDurationInMills());
        this.mInAnimator.setInterpolator(provideInInterpolator());
        return this.mInAnimator;
    }

    @NonNull
    private OutAnimation getOutAnimator(@NonNull View view) {
        OutAnimation outanimation = (OutAnimation) createOutAnimator(view);
        this.mOutAnimator = outanimation;
        outanimation.setDuration(dismissDurationInMills());
        this.mOutAnimator.setInterpolator(provideOutInterpolator());
        return this.mOutAnimator;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public void show(@NonNull View view, @Nullable View view2, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback, int i) {
        if (i > 0) {
            this.duration = i;
        }
        show(view, view2, iAKPopAnimationCallback);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public void show(@NonNull final View view, @Nullable View view2, @Nullable final IAKPopAnimationCallback iAKPopAnimationCallback) {
        view.setVisibility(4);
        view.post(new Runnable() { // from class: com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation.1
            @Override // java.lang.Runnable
            public void run() {
                AbsAKPopAnimation absAKPopAnimation = AbsAKPopAnimation.this;
                absAKPopAnimation.mInAnimator = absAKPopAnimation.getInAnimator(view);
                AbsAKPopAnimation.this.mInAnimator.removeAllListeners();
                AbsAKPopAnimation.this.mInAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        RunnableC196081 runnableC196081 = RunnableC196081.this;
                        IAKPopAnimationCallback iAKPopAnimationCallback2 = iAKPopAnimationCallback;
                        if (iAKPopAnimationCallback2 != null) {
                            iAKPopAnimationCallback2.onAnimationStart(new AnimatorWrapper(AbsAKPopAnimation.this.getPropertyName(), AbsAKPopAnimation.this.inAnimateValue, Long.valueOf(animator.getDuration()), animator));
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        view.setVisibility(0);
                        super.onAnimationEnd(animator);
                        RunnableC196081 runnableC196081 = RunnableC196081.this;
                        IAKPopAnimationCallback iAKPopAnimationCallback2 = iAKPopAnimationCallback;
                        if (iAKPopAnimationCallback2 != null) {
                            iAKPopAnimationCallback2.onAnimationFinished(new AnimatorWrapper(AbsAKPopAnimation.this.getPropertyName(), AbsAKPopAnimation.this.inAnimateValue, Long.valueOf(animator.getDuration()), animator));
                        }
                    }
                });
                if (AbsAKPopAnimation.this.mInAnimator instanceof ObjectAnimator) {
                    ((ObjectAnimator) AbsAKPopAnimation.this.mInAnimator).addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation.1.2
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (iAKPopAnimationCallback != null && valueAnimator.getAnimatedFraction() > 0.0f) {
                                iAKPopAnimationCallback.onAnimationUpdate();
                            }
                            if (valueAnimator.getAnimatedFraction() > 0.1f) {
                                view.setVisibility(0);
                            }
                        }
                    });
                }
                AbsAKPopAnimation.this.mInAnimator.start();
            }
        });
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public void dismiss(@NonNull View view, @Nullable final IAKPopAnimationCallback iAKPopAnimationCallback) {
        OutAnimation outanimation = (OutAnimation) getOutAnimator(view);
        this.mOutAnimator = outanimation;
        outanimation.removeAllListeners();
        this.mOutAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                IAKPopAnimationCallback iAKPopAnimationCallback2 = iAKPopAnimationCallback;
                if (iAKPopAnimationCallback2 != null) {
                    iAKPopAnimationCallback2.onAnimationStart(new AnimatorWrapper(AbsAKPopAnimation.this.getPropertyName(), AbsAKPopAnimation.this.outAnimateValue, Long.valueOf(animator.getDuration()), animator));
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                IAKPopAnimationCallback iAKPopAnimationCallback2 = iAKPopAnimationCallback;
                if (iAKPopAnimationCallback2 != null) {
                    iAKPopAnimationCallback2.onAnimationFinished(new AnimatorWrapper(AbsAKPopAnimation.this.getPropertyName(), AbsAKPopAnimation.this.outAnimateValue, Long.valueOf(animator.getDuration()), animator));
                }
            }
        });
        OutAnimation outanimation2 = this.mOutAnimator;
        if (outanimation2 instanceof ObjectAnimator) {
            ((ObjectAnimator) outanimation2).addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (iAKPopAnimationCallback == null || valueAnimator.getAnimatedFraction() <= 0.0f) {
                        return;
                    }
                    iAKPopAnimationCallback.onAnimationUpdate();
                }
            });
        }
        this.mOutAnimator.start();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
