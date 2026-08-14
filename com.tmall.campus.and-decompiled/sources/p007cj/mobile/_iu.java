package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _iu implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgCoreVideo f1429_a;

    public _iu(PtgCoreVideo ptgCoreVideo) {
        this.f1429_a = ptgCoreVideo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgCoreVideo ptgCoreVideo = this.f1429_a;
        MediaPlayer mediaPlayer = ptgCoreVideo.f2843_f;
        if (mediaPlayer == null) {
            return;
        }
        int i = ptgCoreVideo.f2838_a;
        if (i == 3 || i == 2) {
            mediaPlayer.pause();
            PtgCoreVideo ptgCoreVideo2 = this.f1429_a;
            ptgCoreVideo2.f2838_a = 4;
            ptgCoreVideo2.m1264_a(4);
        }
        PtgCoreVideo ptgCoreVideo3 = this.f1429_a;
        if (ptgCoreVideo3.f2838_a == 5) {
            ptgCoreVideo3.f2843_f.pause();
            PtgCoreVideo ptgCoreVideo4 = this.f1429_a;
            ptgCoreVideo4.f2838_a = 6;
            ptgCoreVideo4.m1264_a(6);
        }
        PtgCoreVideo ptgCoreVideo5 = this.f1429_a;
        if (ptgCoreVideo5.f2850_m || ptgCoreVideo5.f2838_a != 1) {
            return;
        }
        ptgCoreVideo5.f2851_n = true;
        ptgCoreVideo5.f2838_a = 4;
        ptgCoreVideo5.m1264_a(4);
    }
}
