package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _h3 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ long f1296_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ NiceVideoPlayer f1297_b;

    public _h3(NiceVideoPlayer niceVideoPlayer, long j) {
        this.f1297_b = niceVideoPlayer;
        this.f1296_a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaPlayer mediaPlayer = this.f1297_b.f2801_d;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo((int) this.f1296_a);
        }
    }
}
