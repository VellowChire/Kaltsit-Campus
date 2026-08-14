package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _j0 implements MediaPlayer.OnBufferingUpdateListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _j2 f1443_a;

    public _j0(_j2 _j2Var) {
        this.f1443_a = _j2Var;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.f1443_a.f1447_a.onBufferingUpdate(mediaPlayer, i);
    }
}
