package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _hd implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ NiceVideoPlayer f1316_a;

    public _hd(NiceVideoPlayer niceVideoPlayer) {
        this.f1316_a = niceVideoPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NiceVideoPlayer niceVideoPlayer = this.f1316_a;
        MediaPlayer mediaPlayer = niceVideoPlayer.f2801_d;
        if (mediaPlayer == null) {
            return;
        }
        if (niceVideoPlayer.f2806_i == 3) {
            mediaPlayer.pause();
            NiceVideoPlayer niceVideoPlayer2 = this.f1316_a;
            niceVideoPlayer2.f2806_i = 4;
            niceVideoPlayer2.m1257_a(4);
        }
        NiceVideoPlayer niceVideoPlayer3 = this.f1316_a;
        if (niceVideoPlayer3.f2806_i == 5) {
            niceVideoPlayer3.f2801_d.pause();
            NiceVideoPlayer niceVideoPlayer4 = this.f1316_a;
            niceVideoPlayer4.f2806_i = 6;
            niceVideoPlayer4.m1257_a(6);
        }
        NiceVideoPlayer niceVideoPlayer5 = this.f1316_a;
        if (niceVideoPlayer5.f2816_s || niceVideoPlayer5.f2806_i != 1) {
            return;
        }
        niceVideoPlayer5.f2817_t = true;
        niceVideoPlayer5.f2806_i = 4;
        niceVideoPlayer5.m1257_a(4);
    }
}
