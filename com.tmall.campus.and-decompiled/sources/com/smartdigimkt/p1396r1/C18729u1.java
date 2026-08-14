package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.u1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18729u1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68722a;

    public C18729u1(BaseShakeView baseShakeView) {
        this.f68722a = baseShakeView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f68722a.f69138a.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
