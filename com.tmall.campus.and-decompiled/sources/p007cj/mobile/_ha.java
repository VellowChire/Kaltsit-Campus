package p007cj.mobile;

import android.media.MediaPlayer;
import java.util.concurrent.Callable;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _ha implements Callable<Boolean> {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ NiceVideoPlayer f1312_a;

    public _ha(NiceVideoPlayer niceVideoPlayer) {
        this.f1312_a = niceVideoPlayer;
    }

    @Override // java.util.concurrent.Callable
    public final Boolean call() {
        NiceVideoPlayer niceVideoPlayer = this.f1312_a;
        if (niceVideoPlayer.f2801_d == null) {
            niceVideoPlayer.f2801_d = new MediaPlayer();
            this.f1312_a.f2801_d.reset();
            this.f1312_a.f2801_d.setAudioStreamType(3);
            this.f1312_a.f2801_d.setOnPreparedListener(new _h4(this));
            this.f1312_a.f2801_d.setOnVideoSizeChangedListener(new _h5(this));
            this.f1312_a.f2801_d.setOnCompletionListener(new _h6(this));
            this.f1312_a.f2801_d.setOnInfoListener(new _h7(this));
            this.f1312_a.f2801_d.setOnBufferingUpdateListener(new _h8(this));
            this.f1312_a.f2801_d.setOnErrorListener(new _h9(this));
        }
        return Boolean.TRUE;
    }
}
