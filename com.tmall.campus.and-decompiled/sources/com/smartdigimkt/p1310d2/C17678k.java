package com.smartdigimkt.p1310d2;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FullOrientationG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C17678k implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullOrientationG2CV2View f65522a;

    public C17678k(FullOrientationG2CV2View fullOrientationG2CV2View) {
        this.f65522a = fullOrientationG2CV2View;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.f65522a.f69683k != null) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            FullOrientationG2CV2View fullOrientationG2CV2View = this.f65522a;
            int i = fullOrientationG2CV2View.f69681i % 4;
            if (i == 1) {
                fullOrientationG2CV2View.f69683k.setTranslationY(fFloatValue);
                return;
            }
            if (i == 2) {
                fullOrientationG2CV2View.f69683k.setTranslationX(-fFloatValue);
            } else if (i != 3) {
                fullOrientationG2CV2View.f69683k.setTranslationY(-fFloatValue);
            } else {
                fullOrientationG2CV2View.f69683k.setTranslationX(fFloatValue);
            }
        }
    }
}
