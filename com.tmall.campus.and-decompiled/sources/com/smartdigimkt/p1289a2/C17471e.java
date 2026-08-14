package com.smartdigimkt.p1289a2;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RedPacketPage;

/* JADX INFO: renamed from: com.smartdigimkt.a2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17471e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnClickListenerC17475i f65004a;

    public C17471e(ViewOnClickListenerC17475i viewOnClickListenerC17475i) {
        this.f65004a = viewOnClickListenerC17475i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        RedPacketPage redPacketPage = this.f65004a.f65009a;
        if (redPacketPage.f69637m == null || iIntValue >= redPacketPage.f69642r.size()) {
            return;
        }
        RedPacketPage redPacketPage2 = this.f65004a.f65009a;
        redPacketPage2.f69637m.setImageResource(((Integer) redPacketPage2.f69642r.get(iIntValue)).intValue());
    }
}
