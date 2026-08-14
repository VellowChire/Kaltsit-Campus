package com.smartdigimkt.p1360l2;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.smartdigimkt.l2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18184a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC18185b f67584a;

    public C18184a(RunnableC18185b runnableC18185b) {
        this.f67584a = runnableC18185b;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        try {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f67584a.f67585a.setScaleX(fFloatValue);
            this.f67584a.f67585a.setScaleY(fFloatValue);
        } catch (Throwable unused) {
            this.f67584a.f67585a.setScaleX(3.0f);
            this.f67584a.f67585a.setScaleY(3.0f);
        }
    }
}
