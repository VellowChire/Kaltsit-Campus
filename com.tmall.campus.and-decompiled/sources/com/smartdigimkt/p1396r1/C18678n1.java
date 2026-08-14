package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.n1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18678n1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68657a;

    public C18678n1(BaseShakeView baseShakeView) {
        this.f68657a = baseShakeView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f68657a.f69138a.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
