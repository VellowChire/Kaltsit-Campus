package com.smartdigimkt.p1396r1;

import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;

/* JADX INFO: renamed from: com.smartdigimkt.r1.h3 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18632h3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18648j3 f68594a;

    public RunnableC18632h3(C18648j3 c18648j3) {
        this.f68594a = c18648j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f68594a.f68613b.setAlpha(1.0f);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setRepeatCount(-1);
            this.f68594a.f68613b.startAnimation(rotateAnimation);
        } catch (Throwable unused) {
        }
    }
}
