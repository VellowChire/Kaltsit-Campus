package com.smartdigimkt.p1310d2;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PicVerifyG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.t0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17697t0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PicVerifyG2CV2View f65551a;

    public C17697t0(PicVerifyG2CV2View picVerifyG2CV2View) {
        this.f65551a = picVerifyG2CV2View;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        PicVerifyG2CV2View picVerifyG2CV2View = this.f65551a;
        if (picVerifyG2CV2View.f69733o != iIntValue) {
            picVerifyG2CV2View.f69733o = iIntValue;
            picVerifyG2CV2View.f69727i.setProgress(iIntValue);
        }
    }
}
