package com.smartdigimkt.p1287a0;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.smartdigimkt.a0.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17463e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC17464f f64982a;

    public C17463e(RunnableC17464f runnableC17464f) {
        this.f64982a = runnableC17464f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float duration = ((valueAnimator.getDuration() * 2) - valueAnimator.getCurrentPlayTime()) / (valueAnimator.getDuration() * 2.0f);
        double dPow = Math.pow(duration, 2.0d) * Math.sin(Math.toRadians(((Float) valueAnimator.getAnimatedValue()).floatValue()));
        RunnableC17464f runnableC17464f = this.f64982a;
        runnableC17464f.f64983a.setTranslationY(-((float) (((double) runnableC17464f.f64984b.f64993i) * dPow)));
    }
}
