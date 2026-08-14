package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _h9 implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ha f1311_a;

    public _h9(_ha _haVar) {
        this.f1311_a = _haVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return this.f1311_a.f1312_a.onError(mediaPlayer, i, i2);
    }
}
