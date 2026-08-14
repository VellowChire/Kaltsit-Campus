package p007cj.mobile.p013jt.common.video;

import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.v */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2405v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2385h0 f3467a;

    public RunnableC2405v(C2385h0 c2385h0) {
        this.f3467a = c2385h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2385h0 c2385h0 = this.f3467a;
        if (c2385h0.f3398l != null && c2385h0.f3346a != null) {
            try {
                C2168a.m1336a("PlayerController", "Setting MediaPlayer display ");
                c2385h0.f3398l.setDisplay(c2385h0.f3346a);
                if (c2385h0.f3356k) {
                    C2168a.m1336a("PlayerController", "Video completed, seeking to last frame: ");
                    long jM1583c = c2385h0.m1583c();
                    if (jM1583c >= 2000) {
                        c2385h0.m1565b(new RunnableC2407x(c2385h0, jM1583c - 1000));
                    } else {
                        c2385h0.m1565b(new RunnableC2407x(c2385h0, jM1583c));
                    }
                }
            } catch (Exception e) {
                C2168a.m1337a("PlayerController", "setDisplay or resume error", e);
            }
        }
        if (c2385h0.f3400n != null) {
            C2168a.m1336a("PlayerController", "Setting pending data source: " + c2385h0.f3400n);
            String str = c2385h0.f3400n;
            c2385h0.f3400n = null;
            c2385h0.m1582a(str);
        }
    }
}
