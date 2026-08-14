package p007cj.mobile.p013jt.common.video;

import android.media.MediaPlayer;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.x */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2407x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f3471a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2385h0 f3472b;

    public RunnableC2407x(C2385h0 c2385h0, long j) {
        this.f3472b = c2385h0;
        this.f3471a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            MediaPlayer mediaPlayer = this.f3472b.f3398l;
            if (mediaPlayer != null) {
                mediaPlayer.seekTo((int) this.f3471a, 3);
            }
        } catch (Exception e) {
            C2168a.m1337a("PlayerController", "seekTo error", e);
        }
    }
}
