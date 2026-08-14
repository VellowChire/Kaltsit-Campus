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
import androidx.constraintlayout.motion.widget.Key;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: loaded from: classes5.dex */
public class KsRotateTypeTwoView extends AbstractC13560c {

    /* JADX INFO: renamed from: LD */
    private ImageView f58307LD;

    /* JADX INFO: renamed from: LE */
    private ImageView f58308LE;

    /* JADX INFO: renamed from: LF */
    @DrawableRes
    private int f58309LF;

    /* JADX INFO: renamed from: iF */
    private ImageView f58310iF;

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public int getAnimationDelayTime() {
        return 500;
    }

    public KsRotateTypeTwoView(@NonNull Context context) {
        super(context);
    }

    public KsRotateTypeTwoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KsRotateTypeTwoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: a */
    public final void mo62865a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_KsShakeView, i, 0);
        this.f58309LF = typedArrayObtainStyledAttributes.getResourceId(C14385R.styleable.ksad_KsShakeView_ksad_shakeIcon, C14385R.drawable.ksad_splash_rotate_combo_phone);
        typedArrayObtainStyledAttributes.recycle();
        ImageView imageView = new ImageView(getContext());
        this.f58307LD = imageView;
        imageView.setImageResource(C14385R.drawable.ksad_splash_rotate_combo_left_arrow);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C14445a.m66635a(context, 5.0f), C14445a.m66635a(context, 14.0f));
        layoutParams.leftMargin = C14445a.m66635a(context, 2.0f);
        layoutParams.gravity = 16;
        addView(this.f58307LD, layoutParams);
        this.f58310iF = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C14445a.m66635a(context, 15.0f), C14445a.m66635a(context, 23.0f));
        layoutParams2.leftMargin = C14445a.m66635a(context, 9.0f);
        layoutParams2.gravity = 16;
        addView(this.f58310iF, layoutParams2);
        ImageView imageView2 = new ImageView(getContext());
        this.f58308LE = imageView2;
        imageView2.setImageResource(C14385R.drawable.ksad_splash_rotate_combo_right_arrow);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(C14445a.m66635a(context, 5.0f), C14445a.m66635a(context, 14.0f));
        layoutParams3.leftMargin = C14445a.m66635a(context, 26.0f);
        layoutParams3.gravity = 16;
        addView(this.f58308LE, layoutParams3);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: oa */
    public final void mo62867oa() {
        ImageView imageView = this.f58310iF;
        if (imageView != null) {
            imageView.setImageResource(this.f58309LF);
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
        interactionView.setPivotX(interactionView.getWidth() / 2.0f);
        interactionView.setPivotY(interactionView.getHeight() / 2.0f);
        animatorSet.playSequentially(ObjectAnimator.ofFloat(interactionView, Key.ROTATION, 0.0f, -25.0f).setDuration(500L), ObjectAnimator.ofFloat(interactionView, Key.ROTATION, -25.0f, 25.0f).setDuration(500L), ObjectAnimator.ofFloat(interactionView, Key.ROTATION, 25.0f, -12.0f).setDuration(200L), ObjectAnimator.ofFloat(interactionView, Key.ROTATION, -12.0f, 0.0f).setDuration(100L));
        return animatorSet;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: ob */
    public final void mo62868ob() {
        getInteractionView().setRotation(0.0f);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public View getInteractionView() {
        return this.f58310iF;
    }
}
