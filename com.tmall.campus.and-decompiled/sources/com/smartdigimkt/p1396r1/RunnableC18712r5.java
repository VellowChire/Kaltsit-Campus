package com.smartdigimkt.p1396r1;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureBottomSlideSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.r5 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18712r5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SinglePictureBottomSlideSplashATView f68698a;

    public RunnableC18712r5(SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView) {
        this.f68698a = singlePictureBottomSlideSplashATView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ObjectAnimator objectAnimator = this.f68698a.f69458q0;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
            ValueAnimator valueAnimator = this.f68698a.f69459r0;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        } catch (Throwable unused) {
        }
    }
}
