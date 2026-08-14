package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _j4 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ int f1450_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ PtgCoreVideo f1451_b;

    public _j4(PtgCoreVideo ptgCoreVideo, int i) {
        this.f1451_b = ptgCoreVideo;
        this.f1450_a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaPlayer mediaPlayer = this.f1451_b.f2843_f;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.seekTo(this.f1450_a, 3);
    }
}
