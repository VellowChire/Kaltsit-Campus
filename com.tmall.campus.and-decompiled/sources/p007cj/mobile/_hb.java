package p007cj.mobile;

import android.media.MediaPlayer;
import java.util.concurrent.Callable;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _hb implements Callable<Boolean> {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ NiceVideoPlayer f1313_a;

    public _hb(NiceVideoPlayer niceVideoPlayer) {
        this.f1313_a = niceVideoPlayer;
    }

    @Override // java.util.concurrent.Callable
    public final Boolean call() {
        MediaPlayer mediaPlayer = this.f1313_a.f2801_d;
        return Boolean.valueOf(mediaPlayer != null && mediaPlayer.isPlaying());
    }
}
