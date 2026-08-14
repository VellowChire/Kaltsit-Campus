package com.smartdigimkt.p1409t1;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.smartdigimkt.t1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18948a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18949b f70000a;

    public RunnableC18948a(AbstractC18949b abstractC18949b) {
        this.f70000a = abstractC18949b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator = this.f70000a.f70002b;
        if (valueAnimator == null || valueAnimator.isStarted()) {
            return;
        }
        this.f70000a.mo77879c();
        try {
            this.f70000a.f70002b.start();
        } catch (Throwable unused) {
        }
    }
}
