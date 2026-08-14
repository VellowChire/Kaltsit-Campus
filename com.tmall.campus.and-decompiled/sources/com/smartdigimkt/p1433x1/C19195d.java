package com.smartdigimkt.p1433x1;

import android.animation.Animator;
import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.viewpager.VpMainImgAnimatorView;

/* JADX INFO: renamed from: com.smartdigimkt.x1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19195d implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final View f70770a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VpMainImgAnimatorView f70771b;

    public C19195d(VpMainImgAnimatorView vpMainImgAnimatorView, WrapRoundImageView wrapRoundImageView) {
        this.f70771b = vpMainImgAnimatorView;
        this.f70770a = wrapRoundImageView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        View view = this.f70770a;
        if (view == null || view.getTranslationX() >= 0.0f) {
            return;
        }
        this.f70770a.setTranslationX(this.f70771b.f69613g);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
