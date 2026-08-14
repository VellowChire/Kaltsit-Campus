package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _h7 implements MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ha f1309_a;

    public _h7(_ha _haVar) {
        this.f1309_a = _haVar;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        return this.f1309_a.f1312_a.onInfo(mediaPlayer, i, i2);
    }
}
