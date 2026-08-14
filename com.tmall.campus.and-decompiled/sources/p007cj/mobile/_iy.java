package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _iy implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _j2 f1441_a;

    public _iy(_j2 _j2Var) {
        this.f1441_a = _j2Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return this.f1441_a.f1447_a.onError(mediaPlayer, i, i2);
    }
}
