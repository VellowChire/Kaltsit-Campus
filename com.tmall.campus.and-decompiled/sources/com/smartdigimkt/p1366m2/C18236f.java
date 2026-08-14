package com.smartdigimkt.p1366m2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView;

/* JADX INFO: renamed from: com.smartdigimkt.m2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18236f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ValueAnimator f67677a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseSpecialNoteView f67678b;

    public C18236f(BaseSpecialNoteView baseSpecialNoteView, ValueAnimator valueAnimator) {
        this.f67678b = baseSpecialNoteView;
        this.f67677a = valueAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.f67678b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        this.f67678b.setAlpha(((Float) this.f67677a.getAnimatedValue()).floatValue());
        this.f67678b.setVisibility(0);
    }
}
