package com.smartdigimkt.p1396r1;

import com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.y1 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18757y1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18764z1 f68752a;

    public RunnableC18757y1(C18764z1 c18764z1) {
        this.f68752a = c18764z1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseSplashATView baseSplashATView = this.f68752a.f68760a;
        long j = baseSplashATView.f69159L;
        if (j > 0) {
            baseSplashATView.m77780a(j);
            this.f68752a.f68760a.f69159L -= 1000;
            return;
        }
        if (!baseSplashATView.needShowSplashEndCard()) {
            BaseSplashATView baseSplashATView2 = this.f68752a.f68760a;
            baseSplashATView2.mo77742a(2, true);
            baseSplashATView2.f69150C.setText(baseSplashATView2.f69153F);
            baseSplashATView2.f69170W = true;
            return;
        }
        BaseSplashATView baseSplashATView3 = this.f68752a.f68760a;
        baseSplashATView3.onSplashEndCardCountDownTick(baseSplashATView3.f69160M);
        BaseSplashATView baseSplashATView4 = this.f68752a.f68760a;
        long j2 = baseSplashATView4.f69160M - 1000;
        baseSplashATView4.f69160M = j2;
        if (j2 <= 0) {
            baseSplashATView4.mo77742a(2, true);
            baseSplashATView4.f69150C.setText(baseSplashATView4.f69153F);
            baseSplashATView4.f69170W = true;
        }
    }
}
