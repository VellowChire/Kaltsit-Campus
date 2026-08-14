package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _iz implements MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _j2 f1442_a;

    public _iz(_j2 _j2Var) {
        this.f1442_a = _j2Var;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        return this.f1442_a.f1447_a.onInfo(mediaPlayer, i, i2);
    }
}
