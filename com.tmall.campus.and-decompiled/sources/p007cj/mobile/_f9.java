package p007cj.mobile;

import android.media.MediaPlayer;
import android.text.TextUtils;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _f9 implements NiceVideoPlayer.InterfaceC2080_h {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _f5 f963_a;

    public _f9(_f5 _f5Var) {
        this.f963_a = _f5Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        PtgVideoAdListener ptgVideoAdListener;
        _fg _fgVarM667_a = _fg.m667_a();
        String str = this.f963_a.f938_b;
        String str2 = "Video Play Error! what: " + i;
        _fgVarM667_a.getClass();
        if (TextUtils.isEmpty(str) || (ptgVideoAdListener = _fgVarM667_a.f991_e.get(str)) == null) {
            return false;
        }
        ptgVideoAdListener.onVideoError(10018, str2);
        return false;
    }

    @Override // p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer.InterfaceC2080_h
    public final void onTimeout() {
        PtgVideoAdListener ptgVideoAdListener;
        _fg _fgVarM667_a = _fg.m667_a();
        String str = this.f963_a.f938_b;
        _fgVarM667_a.getClass();
        if (TextUtils.isEmpty(str) || (ptgVideoAdListener = _fgVarM667_a.f991_e.get(str)) == null) {
            return;
        }
        ptgVideoAdListener.onVideoError(10018, "Video Play Timeout!");
    }
}
