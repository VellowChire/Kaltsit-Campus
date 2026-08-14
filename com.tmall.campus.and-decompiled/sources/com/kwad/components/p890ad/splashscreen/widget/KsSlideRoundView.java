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

/* JADX INFO: loaded from: classes5.dex */
public class KsSlideRoundView extends AbstractC13560c {

    /* JADX INFO: renamed from: LX */
    @DrawableRes
    private int f58345LX;

    /* JADX INFO: renamed from: Mj */
    private ImageView f58346Mj;

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public int getAnimationDelayTime() {
        return 200;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public View getInteractionView() {
        return this;
    }

    public KsSlideRoundView(@NonNull Context context) {
        super(context);
    }

    public KsSlideRoundView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KsSlideRoundView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: a */
    public final void mo62865a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_KsShakeView, i, 0);
        this.f58345LX = typedArrayObtainStyledAttributes.getResourceId(C14385R.styleable.ksad_KsShakeView_ksad_shakeIcon, C14385R.drawable.ksad_splash_slide_round_bg);
        typedArrayObtainStyledAttributes.recycle();
        this.f58346Mj = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f58346Mj.setScaleType(ImageView.ScaleType.FIT_END);
        addView(this.f58346Mj, layoutParams);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: oa */
    public final void mo62867oa() {
        ImageView imageView = this.f58346Mj;
        if (imageView != null) {
            imageView.setImageResource(this.f58345LX);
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
        interactionView.setPivotY(interactionView.getHeight());
        animatorSet.playSequentially(ObjectAnimator.ofFloat(interactionView, "scaleY", 1.0f, 1.1f).setDuration(400L), ObjectAnimator.ofFloat(interactionView, "scaleY", 1.1f, 1.0f).setDuration(400L));
        return animatorSet;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: ob */
    public final void mo62868ob() {
        getInteractionView().setScaleY(1.0f);
    }
}
