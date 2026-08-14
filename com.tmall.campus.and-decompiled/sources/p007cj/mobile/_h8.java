package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _h8 implements MediaPlayer.OnBufferingUpdateListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ha f1310_a;

    public _h8(_ha _haVar) {
        this.f1310_a = _haVar;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.f1310_a.f1312_a.onBufferingUpdate(mediaPlayer, i);
    }
}
