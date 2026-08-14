package p007cj.mobile;

import android.media.MediaPlayer;
import java.util.concurrent.Callable;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _is implements Callable<int[]> {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgCoreVideo f1427_a;

    public _is(PtgCoreVideo ptgCoreVideo) {
        this.f1427_a = ptgCoreVideo;
    }

    @Override // java.util.concurrent.Callable
    public final int[] call() {
        MediaPlayer mediaPlayer = this.f1427_a.f2843_f;
        if (mediaPlayer == null) {
            return null;
        }
        return new int[]{mediaPlayer.getVideoWidth(), this.f1427_a.f2843_f.getVideoHeight()};
    }
}
