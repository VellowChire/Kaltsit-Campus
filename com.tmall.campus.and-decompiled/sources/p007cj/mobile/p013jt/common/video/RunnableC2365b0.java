package p007cj.mobile.p013jt.common.video;

import android.media.MediaPlayer;
import com.ubixnow.ooooo.oO00o00;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2365b0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2385h0 f3361a;

    public RunnableC2365b0(C2385h0 c2385h0) {
        this.f3361a = c2385h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            MediaPlayer mediaPlayer = this.f3361a.f3398l;
            if (mediaPlayer == null || mediaPlayer.isPlaying()) {
                return;
            }
            C2168a.m1336a("PlayerController", "start play");
            this.f3361a.f3398l.start();
            C2385h0 c2385h0 = this.f3361a;
            if (c2385h0.f3355j) {
                c2385h0.f3398l.setVolume(0.0f, 0.0f);
            } else {
                c2385h0.f3398l.setVolume(1.0f, 1.0f);
            }
            this.f3361a.f3353h = true;
            this.f3361a.f3354i = false;
            this.f3361a.f3356k = false;
            this.f3361a.m1563a(new RunnableC2363a0(this));
        } catch (Exception e) {
            C2168a.m1337a("PlayerController", "play error", e);
            C2385h0 c2385h02 = this.f3361a;
            c2385h02.getClass();
            c2385h02.m1563a(new RunnableC2406w(c2385h02, -1, oO00o00.ubix_videoshow_error_msg));
        }
    }
}
