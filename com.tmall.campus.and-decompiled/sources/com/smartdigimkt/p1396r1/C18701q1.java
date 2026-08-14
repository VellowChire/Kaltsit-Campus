package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.q1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18701q1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68683a;

    public C18701q1(BaseShakeView baseShakeView) {
        this.f68683a = baseShakeView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f68683a.f69138a.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
