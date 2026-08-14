package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;

/* JADX INFO: loaded from: classes.dex */
public final class _gi implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _gl f1173_a;

    public _gi(_gl _glVar) {
        this.f1173_a = _glVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        PtgVideoAdListener ptgVideoAdListener = this.f1173_a.f1183_h;
        if (ptgVideoAdListener != null) {
            ptgVideoAdListener.onVideoComplete();
        }
    }
}
