package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _gj implements NiceVideoPlayer.InterfaceC2080_h {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _gl f1174_a;

    public _gj(_gl _glVar) {
        this.f1174_a = _glVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        PtgVideoAdListener ptgVideoAdListener = this.f1174_a.f1183_h;
        if (ptgVideoAdListener == null) {
            return false;
        }
        ptgVideoAdListener.onVideoError(i, String.valueOf(i2));
        return false;
    }

    @Override // p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer.InterfaceC2080_h
    public final void onTimeout() {
        PtgVideoAdListener ptgVideoAdListener = this.f1174_a.f1183_h;
        if (ptgVideoAdListener != null) {
            ptgVideoAdListener.onVideoError(10018, "Video Play Timeout!");
        }
    }
}
