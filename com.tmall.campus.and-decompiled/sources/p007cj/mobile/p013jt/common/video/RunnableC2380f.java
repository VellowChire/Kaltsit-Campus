package p007cj.mobile.p013jt.common.video;

import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.f */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2380f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2390k f3392a;

    public RunnableC2380f(C2390k c2390k) {
        this.f3392a = c2390k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2390k c2390k = this.f3392a;
        if (c2390k.f3407a == null || c2390k.f3417k) {
            return;
        }
        C2168a.m1336a("JuTuiVideoPlayer", "Pausing after rendering first frame");
        this.f3392a.m1596e();
        this.f3392a.m1599h();
    }
}
