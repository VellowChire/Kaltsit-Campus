package com.smartdigimkt.p1396r1;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureBottomSlideSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.t5 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18726t5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SinglePictureBottomSlideSplashATView f68719a;

    public RunnableC18726t5(SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView) {
        this.f68719a = singlePictureBottomSlideSplashATView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ObjectAnimator objectAnimator = this.f68719a.f69458q0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.f68719a.f69458q0.cancel();
            }
            ValueAnimator valueAnimator = this.f68719a.f69459r0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.f68719a.f69459r0.cancel();
            }
        } catch (Throwable unused) {
        }
    }
}
