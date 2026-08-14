package com.smartdigimkt.p1330g2;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.smartdigimkt.g2.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C17968r implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC17970t f66508a;

    public C17968r(RunnableC17970t runnableC17970t) {
        this.f66508a = runnableC17970t;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.f66508a.f66510a.f66514j != null) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C17973w c17973w = this.f66508a.f66510a;
            if (c17973w.f66513i != null && c17973w.f66514j.getParent() == null) {
                this.f66508a.f66510a.f66513i.setAlpha(fFloatValue);
            }
            if (this.f66508a.f66510a.f66514j.getParent() != null) {
                this.f66508a.f66510a.f66514j.setAlpha(fFloatValue);
            }
        }
    }
}
