package com.smartdigimkt.p1396r1;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureBottomSlideSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.s5 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18719s5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SinglePictureBottomSlideSplashATView f68711a;

    public RunnableC18719s5(SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView) {
        this.f68711a = singlePictureBottomSlideSplashATView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ObjectAnimator objectAnimator = this.f68711a.f69458q0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ValueAnimator valueAnimator = this.f68711a.f69459r0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        } catch (Throwable unused) {
        }
    }
}
