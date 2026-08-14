package p007cj.mobile;

import android.media.MediaPlayer;
import p007cj.mobile._lh;
import p007cj.mobile._mm;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _ld implements NiceVideoPlayer.InterfaceC2080_h {

    /* JADX INFO: renamed from: _a */
    public boolean f1773_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _lh f1774_b;

    public _ld(_lh _lhVar) {
        this.f1774_b = _lhVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        if (this.f1773_a) {
            return false;
        }
        this.f1773_a = true;
        Logger.m1206e("RewardVideoWeb", "视频播放错误: what=" + i + ", extra=" + i2);
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1774_b.f1783_f;
        if (interfaceC1639_c == null) {
            return false;
        }
        ((_mm.C1665_e) interfaceC1639_c).m967_a("播放错误: " + i);
        return false;
    }

    @Override // p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer.InterfaceC2080_h
    public final void onTimeout() {
        if (this.f1773_a) {
            return;
        }
        this.f1773_a = true;
        Logger.m1206e("RewardVideoWeb", "视频加载超时");
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1774_b.f1783_f;
        if (interfaceC1639_c != null) {
            ((_mm.C1665_e) interfaceC1639_c).m967_a("加载超时");
        }
    }
}
