package com.smartdigimkt.p1409t1;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.t1.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18954g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18955h f70020a;

    public C18954g(C18955h c18955h) {
        this.f70020a = c18955h;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.f70020a.f70001a;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        this.f70020a.f70001a.setScaleX(fFloatValue);
        this.f70020a.f70001a.setScaleY(fFloatValue);
    }
}
