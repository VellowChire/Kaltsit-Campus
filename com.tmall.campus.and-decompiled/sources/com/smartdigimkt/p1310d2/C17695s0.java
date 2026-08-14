package com.smartdigimkt.p1310d2;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PicVerifyG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.s0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17695s0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PicVerifyG2CV2View f65549a;

    public C17695s0(PicVerifyG2CV2View picVerifyG2CV2View) {
        this.f65549a = picVerifyG2CV2View;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f65549a.f69727i.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
