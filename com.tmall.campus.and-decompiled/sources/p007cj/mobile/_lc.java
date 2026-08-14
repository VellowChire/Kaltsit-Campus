package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile._lh;
import p007cj.mobile._mm;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _lc implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _lh f1772_a;

    public _lc(_lh _lhVar) {
        this.f1772_a = _lhVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        Logger.m1203d("RewardVideoWeb", "视频播放完成");
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1772_a.f1783_f;
        if (interfaceC1639_c != null) {
            _mm.C1665_e c1665_e = (_mm.C1665_e) interfaceC1639_c;
            _mm _mmVar = _mm.this;
            _mmVar.getClass();
            _mmVar.m964_a("onVideoStateChanged", _mm.m958_a(new String[][]{new String[]{"state", "completed"}, new String[]{"timestamp", String.valueOf(System.currentTimeMillis())}}));
            _m1.m922_a().m935_e(_mm.this.f1974_e);
        }
    }
}
