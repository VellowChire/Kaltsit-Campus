package p007cj.mobile;

import p007cj.mobile._kw;
import p007cj.mobile._mm;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _lf implements _kw.InterfaceC1632_a {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _lh f1776_a;

    public _lf(_lh _lhVar) {
        this.f1776_a = _lhVar;
    }

    @Override // p007cj.mobile._kw.InterfaceC1632_a
    /* JADX INFO: renamed from: _a */
    public final void mo868_a(int i) {
        if (this.f1776_a.f1783_f != null) {
            if (i == 4) {
                Logger.m1203d("RewardVideoWeb", "视频暂停");
                _mm.C1665_e c1665_e = (_mm.C1665_e) this.f1776_a.f1783_f;
                _mm _mmVar = _mm.this;
                _mmVar.getClass();
                _mmVar.m964_a("onVideoStateChanged", _mm.m958_a(new String[][]{new String[]{"state", "paused"}, new String[]{"timestamp", String.valueOf(System.currentTimeMillis())}}));
                _m1.m922_a().m936_f(_mm.this.f1974_e);
                return;
            }
            if (i == 3) {
                Logger.m1203d("RewardVideoWeb", "视频播放中");
                this.f1776_a.f1783_f.getClass();
            } else if (i == 8) {
                Logger.m1203d("RewardVideoWeb", "视频恢复播放");
            }
        }
    }
}
