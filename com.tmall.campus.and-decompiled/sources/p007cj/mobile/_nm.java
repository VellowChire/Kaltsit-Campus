package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _nm implements NiceVideoPlayer.InterfaceC2080_h {
    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    @Override // p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer.InterfaceC2080_h
    public final void onTimeout() {
    }
}
