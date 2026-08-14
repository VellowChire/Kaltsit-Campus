package p007cj.mobile;

import p007cj.mobile._kw;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;

/* JADX INFO: loaded from: classes.dex */
public final class _gm implements _kw.InterfaceC1633_b {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _gl f1201_a;

    public _gm(_gl _glVar) {
        this.f1201_a = _glVar;
    }

    @Override // p007cj.mobile._kw.InterfaceC1633_b
    /* JADX INFO: renamed from: _a */
    public final void mo661_a(long j, long j2) {
        PtgVideoAdListener ptgVideoAdListener = this.f1201_a.f1183_h;
        if (ptgVideoAdListener != null) {
            ptgVideoAdListener.onVideoProgressUpdate(j, j2);
        }
    }
}
