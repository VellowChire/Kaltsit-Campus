package p007cj.mobile.p013jt.common.video;

import android.media.MediaPlayer;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.u */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2404u implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2385h0 f3466a;

    public RunnableC2404u(C2385h0 c2385h0) {
        this.f3466a = c2385h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2385h0 c2385h0 = this.f3466a;
        MediaPlayer mediaPlayer = c2385h0.f3398l;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setSurface(c2385h0.f3399m);
                C2385h0 c2385h02 = this.f3466a;
                if (c2385h02.f3356k) {
                    C2168a.m1336a("PlayerController", "Video completed, seeking to last frame: ");
                    long jM1583c = c2385h02.m1583c();
                    if (jM1583c >= 2000) {
                        c2385h02.m1565b(new RunnableC2407x(c2385h02, jM1583c - 1000));
                    } else {
                        c2385h02.m1565b(new RunnableC2407x(c2385h02, jM1583c));
                    }
                }
                this.f3466a.getClass();
            } catch (Exception e) {
                C2168a.m1337a("PlayerController", "setSurface or resume error", e);
            }
        }
        if (this.f3466a.f3400n != null) {
            C2168a.m1336a("PlayerController", "Setting pending data source: " + this.f3466a.f3400n);
            C2385h0 c2385h03 = this.f3466a;
            String str = c2385h03.f3400n;
            c2385h03.f3400n = null;
            c2385h03.m1582a(str);
        }
    }
}
