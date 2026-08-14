package com.kwad.components.p890ad.splashscreen.widget;

import android.animation.Animator;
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

/* JADX INFO: loaded from: classes5.dex */
public class KsButtonBorderSpreadView extends AbstractC13560c {

    /* JADX INFO: renamed from: LA */
    @DrawableRes
    private int f58305LA;

    /* JADX INFO: renamed from: Lz */
    private ImageView f58306Lz;

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public int getAnimationDelayTime() {
        return 0;
    }

    public KsButtonBorderSpreadView(@NonNull Context context) {
        super(context);
    }

    public KsButtonBorderSpreadView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KsButtonBorderSpreadView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: a */
    public final void mo62865a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_KsShakeView, i, 0);
        this.f58305LA = typedArrayObtainStyledAttributes.getResourceId(C14385R.styleable.ksad_KsShakeView_ksad_shakeIcon, C14385R.drawable.ksad_splash_shake_combo_border);
        typedArrayObtainStyledAttributes.recycle();
        this.f58306Lz = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C14445a.m66635a(context, 267.0f), C14445a.m66635a(context, 66.0f));
        layoutParams.gravity = 17;
        addView(this.f58306Lz, layoutParams);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: oa */
    public final void mo62867oa() {
        this.f58306Lz.setImageResource(this.f58305LA);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: fZ */
    public final Animator mo62866fZ() {
        View interactionView = getInteractionView();
        if (interactionView == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        interactionView.setPivotX(interactionView.getWidth() / 2.0f);
        interactionView.setPivotY(interactionView.getHeight() / 2.0f);
        animatorSet.playTogether(ObjectAnimator.ofFloat(interactionView, "scaleX", 1.0f, 1.1f).setDuration(1000L), ObjectAnimator.ofFloat(interactionView, "scaleY", 1.0f, 1.4f).setDuration(1000L), ObjectAnimator.ofFloat(interactionView, "alpha", 1.0f, 0.0f).setDuration(1000L));
        return animatorSet;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: ob */
    public final void mo62868ob() {
        getInteractionView().setScaleX(1.0f);
        getInteractionView().setScaleY(1.0f);
        getInteractionView().setAlpha(1.0f);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public View getInteractionView() {
        return this.f58306Lz;
    }
}
