package com.kwad.components.p890ad.splashscreen.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: loaded from: classes5.dex */
public class KsSlideHandView extends AbstractC13560c {

    /* JADX INFO: renamed from: LZ */
    private ImageView f58335LZ;

    /* JADX INFO: renamed from: Ma */
    private ImageView f58336Ma;

    /* JADX INFO: renamed from: Mb */
    private ImageView f58337Mb;

    /* JADX INFO: renamed from: Mc */
    private ImageView f58338Mc;

    /* JADX INFO: renamed from: Md */
    private ImageView f58339Md;

    /* JADX INFO: renamed from: Me */
    private ImageView f58340Me;

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public int getAnimationDelayTime() {
        return 0;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    public View getInteractionView() {
        return this;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: oa */
    public final void mo62867oa() {
    }

    public KsSlideHandView(@NonNull Context context) {
        super(context);
    }

    public KsSlideHandView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KsSlideHandView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: a */
    public final void mo62865a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this.f58336Ma = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C14445a.m66635a(context, 206.0f), C14445a.m66635a(context, 120.0f));
        this.f58336Ma.setImageResource(C14385R.drawable.ksad_splash_base_arrows);
        layoutParams.gravity = 17;
        addView(this.f58336Ma, layoutParams);
        this.f58339Md = new ImageView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C14445a.m66635a(context, 206.0f), C14445a.m66635a(context, 120.0f));
        this.f58339Md.setImageResource(C14385R.drawable.ksad_splash_up_highlight_arrow);
        this.f58339Md.setAlpha(0.0f);
        layoutParams2.gravity = 17;
        addView(this.f58339Md, layoutParams2);
        this.f58338Mc = new ImageView(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(C14445a.m66635a(context, 206.0f), C14445a.m66635a(context, 120.0f));
        this.f58338Mc.setImageResource(C14385R.drawable.ksad_splash_right_highlight_arrow);
        this.f58338Mc.setAlpha(0.0f);
        layoutParams3.gravity = 17;
        addView(this.f58338Mc, layoutParams3);
        this.f58340Me = new ImageView(context);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(C14445a.m66635a(context, 206.0f), C14445a.m66635a(context, 120.0f));
        this.f58340Me.setImageResource(C14385R.drawable.ksad_splash_down_highlight_arrow);
        this.f58340Me.setAlpha(0.0f);
        layoutParams4.gravity = 17;
        addView(this.f58340Me, layoutParams4);
        this.f58337Mb = new ImageView(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(C14445a.m66635a(context, 206.0f), C14445a.m66635a(context, 120.0f));
        this.f58337Mb.setImageResource(C14385R.drawable.ksad_splash_left_highlight_arrow);
        this.f58337Mb.setAlpha(0.0f);
        layoutParams5.gravity = 17;
        addView(this.f58337Mb, layoutParams5);
        this.f58335LZ = new ImageView(context);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(C14445a.m66635a(context, 100.0f), C14445a.m66635a(context, 162.0f));
        this.f58335LZ.setImageResource(C14385R.drawable.ksad_splash_slide_animation_hand);
        layoutParams6.leftMargin = C14445a.m66635a(context, 149.0f);
        layoutParams6.bottomMargin = C14445a.m66635a(context, -19.0f);
        layoutParams6.gravity = 83;
        addView(this.f58335LZ, layoutParams6);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: fZ */
    public final Animator mo62866fZ() {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 0.0f, 0.0f).setDuration(50L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 1.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.f58339Md, "alpha", 0.0f, 1.0f).setDuration(450L);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(this.f58335LZ, "translationY", C14445a.m66635a(getContext(), -73.0f)).setDuration(450L);
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(this.f58339Md, "alpha", 1.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration6 = ObjectAnimator.ofFloat(this.f58339Md, "alpha", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration7 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration8 = ObjectAnimator.ofFloat(this.f58335LZ, "translationY", C14445a.m66635a(getContext(), 0.0f)).setDuration(50L);
        ObjectAnimator duration9 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 0.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration10 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 1.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration11 = ObjectAnimator.ofFloat(this.f58338Mc, "alpha", 0.0f, 1.0f).setDuration(450L);
        ObjectAnimator duration12 = ObjectAnimator.ofFloat(this.f58335LZ, "translationX", C14445a.m66635a(getContext(), 85.0f)).setDuration(450L);
        ObjectAnimator duration13 = ObjectAnimator.ofFloat(this.f58338Mc, "alpha", 1.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration14 = ObjectAnimator.ofFloat(this.f58338Mc, "alpha", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration15 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration16 = ObjectAnimator.ofFloat(this.f58335LZ, "translationX", C14445a.m66635a(getContext(), 0.0f)).setDuration(50L);
        ObjectAnimator duration17 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 0.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration18 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 1.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration19 = ObjectAnimator.ofFloat(this.f58340Me, "alpha", 0.0f, 1.0f).setDuration(450L);
        ObjectAnimator duration20 = ObjectAnimator.ofFloat(this.f58335LZ, "translationY", C14445a.m66635a(getContext(), 60.0f)).setDuration(450L);
        ObjectAnimator duration21 = ObjectAnimator.ofFloat(this.f58340Me, "alpha", 1.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration22 = ObjectAnimator.ofFloat(this.f58340Me, "alpha", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration23 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration24 = ObjectAnimator.ofFloat(this.f58335LZ, "translationY", C14445a.m66635a(getContext(), 0.0f)).setDuration(50L);
        ObjectAnimator duration25 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 0.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration26 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 1.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration27 = ObjectAnimator.ofFloat(this.f58337Mb, "alpha", 0.0f, 1.0f).setDuration(450L);
        ObjectAnimator duration28 = ObjectAnimator.ofFloat(this.f58335LZ, "translationX", C14445a.m66635a(getContext(), -120.0f)).setDuration(450L);
        ObjectAnimator duration29 = ObjectAnimator.ofFloat(this.f58337Mb, "alpha", 1.0f, 1.0f).setDuration(100L);
        ObjectAnimator duration30 = ObjectAnimator.ofFloat(this.f58337Mb, "alpha", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration31 = ObjectAnimator.ofFloat(this.f58335LZ, "alpha", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration32 = ObjectAnimator.ofFloat(this.f58335LZ, "translationX", C14445a.m66635a(getContext(), 0.0f)).setDuration(50L);
        animatorSet.play(duration2).before(duration3);
        animatorSet.play(duration3).with(duration4).before(duration5).before(duration6);
        animatorSet.play(duration6).with(duration7).before(duration8);
        animatorSet.play(duration8).with(duration).before(duration9).before(duration10).before(duration11);
        animatorSet.play(duration11).with(duration12).before(duration13).before(duration14);
        animatorSet.play(duration14).with(duration15).before(duration16);
        animatorSet.play(duration16).with(duration).before(duration17).before(duration18).before(duration19);
        animatorSet.play(duration19).with(duration20).before(duration21).before(duration22);
        animatorSet.play(duration22).with(duration23).before(duration24);
        animatorSet.play(duration24).with(duration).before(duration25).before(duration26).before(duration27);
        animatorSet.play(duration27).with(duration28).before(duration29).before(duration30);
        animatorSet.play(duration30).with(duration31).before(duration32);
        animatorSet.play(duration32).with(duration);
        return animatorSet;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.AbstractC13560c
    /* JADX INFO: renamed from: ob */
    public final void mo62868ob() {
        this.f58336Ma.setAlpha(0.0f);
        this.f58339Md.setAlpha(0.0f);
        this.f58338Mc.setAlpha(0.0f);
        this.f58340Me.setAlpha(0.0f);
        this.f58337Mb.setAlpha(0.0f);
        this.f58335LZ.setAlpha(0.0f);
    }
}
