package p007cj.mobile.p013jt.common.video;

import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2377d0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2385h0 f3388a;

    public RunnableC2377d0(C2385h0 c2385h0) {
        this.f3388a = c2385h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f3388a.f3398l != null) {
                C2168a.m1336a("PlayerController", "pause ---");
                this.f3388a.f3398l.pause();
                this.f3388a.f3353h = false;
                this.f3388a.f3354i = true;
                this.f3388a.m1563a(new RunnableC2367c0(this));
            }
        } catch (Exception e) {
            C2168a.m1337a("PlayerController", "pause error", e);
        }
    }
}
