package p007cj.mobile.p013jt.common.video;

import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.i */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2386i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2388j f3401a;

    public RunnableC2386i(C2388j c2388j) {
        this.f3401a = c2388j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (C2388j.m1586a(this.f3401a)) {
                if (this.f3401a.f3404b.f3417k) {
                    C2168a.m1341c("JuTuiVideoPlayer", "Player already released, skipping cache error recovery");
                    return;
                }
                C2168a.m1336a("JuTuiVideoPlayer", "Fallback to direct URL due to cache error: " + this.f3401a.f3403a);
                C2388j c2388j = this.f3401a;
                c2388j.f3404b.f3407a.m1582a(c2388j.f3403a);
            }
        } catch (Exception e) {
            C2168a.m1337a("JuTuiVideoPlayer", "Error during cache error recovery", e);
            C2390k c2390k = this.f3401a.f3404b;
            int i = C2390k.f3406z;
            c2390k.getClass();
        }
    }
}
