package p007cj.mobile.p013jt.common.video;

import android.media.MediaPlayer;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2379e0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f3390a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2385h0 f3391b;

    public RunnableC2379e0(C2385h0 c2385h0, boolean z) {
        this.f3391b = c2385h0;
        this.f3390a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            MediaPlayer mediaPlayer = this.f3391b.f3398l;
            if (mediaPlayer != null) {
                boolean z = this.f3390a;
                mediaPlayer.setVolume(z ? 0.0f : 1.0f, z ? 0.0f : 1.0f);
            }
        } catch (Exception e) {
            C2168a.m1337a("PlayerController", "apply mute error", e);
        }
    }
}
