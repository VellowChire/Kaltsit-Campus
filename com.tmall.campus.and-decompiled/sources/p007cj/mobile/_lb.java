package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile._lh;
import p007cj.mobile._mm;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _lb implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _lh f1771_a;

    public _lb(_lh _lhVar) {
        this.f1771_a = _lhVar;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        Logger.m1203d("RewardVideoWeb", "视频准备完成");
        this.f1771_a.f1781_d.setVisibility(8);
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1771_a.f1783_f;
        if (interfaceC1639_c != null) {
            _mm.C1665_e c1665_e = (_mm.C1665_e) interfaceC1639_c;
            _mm.this.f1987_r = true;
            _m1.m922_a().m937_g(_mm.this.f1974_e);
            _mm.m961_b(_mm.this);
            _mm _mmVar = _mm.this;
            if (!_mmVar.f1975_f || (_mmVar.f1987_r && _mmVar.f1986_q)) {
                _mmVar.m964_a("startTime", null);
            }
        }
    }
}
