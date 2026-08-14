package com.kwad.components.p890ad.splashscreen.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;

/* JADX INFO: loaded from: classes5.dex */
public class KsSlidePopUpView extends AbstractC13560c {

    /* JADX INFO: renamed from: Mf */
    private ImageView f58341Mf;

    /* JADX INFO: renamed from: Mg */
    @DrawableRes
    private int f58342Mg;

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public int getAnimationDelayTime() {
        return 500;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public View getInteractionView() {
        return this;
    }

    public KsSlidePopUpView(@NonNull Context context) {
        super(context);
    }

    public KsSlidePopUpView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KsSlidePopUpView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: a */
    public final void mo62865a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_KsShakeView, i, 0);
        this.f58342Mg = typedArrayObtainStyledAttributes.getResourceId(C14385R.styleable.ksad_KsShakeView_ksad_shakeIcon, C14385R.drawable.ksad_splash_slide_square_bg);
        typedArrayObtainStyledAttributes.recycle();
        this.f58341Mf = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f58341Mf.setScaleType(ImageView.ScaleType.FIT_XY);
        addView(this.f58341Mf, layoutParams);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: oa */
    public final void mo62867oa() {
        ImageView imageView = this.f58341Mf;
        if (imageView != null) {
            imageView.setImageResource(this.f58342Mg);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: fZ */
    public final Animator mo62866fZ() {
        View interactionView = getInteractionView();
        if (interactionView == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        float fM66635a = C14445a.m66635a(getContext(), -60.0f);
        float fM66635a2 = C14445a.m66635a(getContext(), -68.0f);
        animatorSet.playSequentially(ObjectAnimator.ofFloat(interactionView, "translationY", fM66635a, fM66635a2).setDuration(200L), ObjectAnimator.ofFloat(interactionView, "translationY", fM66635a2, fM66635a).setDuration(200L), ObjectAnimator.ofFloat(interactionView, "translationY", fM66635a, fM66635a2).setDuration(200L), ObjectAnimator.ofFloat(interactionView, "translationY", fM66635a2, fM66635a).setDuration(200L));
        return animatorSet;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: ob */
    public final void mo62868ob() {
        getInteractionView().setTranslationY(0.0f);
    }

    /* JADX INFO: renamed from: of */
    public final void m62880of() {
        View interactionView = getInteractionView();
        if (interactionView == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(interactionView, "translationY", 0.0f, C14445a.m66635a(getContext(), -60.0f)).setDuration(300L), ObjectAnimator.ofFloat(interactionView, "alpha", 0.0f, 1.0f).setDuration(300L));
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.widget.KsSlidePopUpView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                KsSlidePopUpView.this.getInteractionView().postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.widget.KsSlidePopUpView.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        KsSlidePopUpView.this.m62925fY();
                    }
                }, KsSlidePopUpView.this.getAnimationDelayTime());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                KsSlidePopUpView.this.mo62868ob();
            }
        });
        animatorSet.start();
    }
}
