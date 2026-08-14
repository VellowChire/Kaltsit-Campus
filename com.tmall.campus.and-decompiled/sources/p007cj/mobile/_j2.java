package p007cj.mobile;

import android.media.MediaPlayer;
import java.util.concurrent.Callable;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _j2 implements Callable<Boolean> {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgCoreVideo f1447_a;

    public _j2(PtgCoreVideo ptgCoreVideo) {
        this.f1447_a = ptgCoreVideo;
    }

    @Override // java.util.concurrent.Callable
    public final Boolean call() {
        PtgCoreVideo ptgCoreVideo = this.f1447_a;
        if (ptgCoreVideo.f2843_f == null) {
            ptgCoreVideo.f2843_f = new MediaPlayer();
            this.f1447_a.f2843_f.setAudioStreamType(3);
            this.f1447_a.f2843_f.setScreenOnWhilePlaying(true);
            this.f1447_a.f2843_f.setOnPreparedListener(new _iv(this));
            this.f1447_a.f2843_f.setOnVideoSizeChangedListener(new _iw(this));
            this.f1447_a.f2843_f.setOnCompletionListener(new _ix(this));
            this.f1447_a.f2843_f.setOnErrorListener(new _iy(this));
            this.f1447_a.f2843_f.setOnInfoListener(new _iz(this));
            this.f1447_a.f2843_f.setOnBufferingUpdateListener(new _j0(this));
            this.f1447_a.f2843_f.setOnSeekCompleteListener(new _j1(this));
            PtgCoreVideo ptgCoreVideo2 = this.f1447_a;
            ptgCoreVideo2.f2843_f.setVolume(ptgCoreVideo2.f2848_k, ptgCoreVideo2.f2849_l);
            Logger.m1203d("PtgCoreVideo", "mMediaPlayer initMediaPlayer: setVolume(" + this.f1447_a.f2848_k + ", " + this.f1447_a.f2849_l + ")");
        }
        return Boolean.TRUE;
    }
}
