package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureBottomSlideSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.q5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18705q5 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SinglePictureBottomSlideSplashATView f68688a;

    public C18705q5(SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView) {
        this.f68688a = singlePictureBottomSlideSplashATView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView = this.f68688a;
        if (singlePictureBottomSlideSplashATView.f69453l0 == null || iIntValue >= singlePictureBottomSlideSplashATView.f69457p0.size()) {
            return;
        }
        SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView2 = this.f68688a;
        singlePictureBottomSlideSplashATView2.f69453l0.setImageResource(((Integer) singlePictureBottomSlideSplashATView2.f69457p0.get(iIntValue)).intValue());
    }
}
