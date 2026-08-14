package p007cj.mobile;

import android.media.MediaPlayer;
import android.text.TextUtils;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;

/* JADX INFO: loaded from: classes.dex */
public final class _fa implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _f5 f964_a;

    public _fa(_f5 _f5Var) {
        this.f964_a = _f5Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        PtgVideoAdListener ptgVideoAdListener;
        _fg _fgVarM667_a = _fg.m667_a();
        String str = this.f964_a.f938_b;
        _fgVarM667_a.getClass();
        if (TextUtils.isEmpty(str) || (ptgVideoAdListener = _fgVarM667_a.f991_e.get(str)) == null) {
            return;
        }
        ptgVideoAdListener.onVideoComplete();
    }
}
