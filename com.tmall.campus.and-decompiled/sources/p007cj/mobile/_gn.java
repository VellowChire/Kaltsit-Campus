package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;

/* JADX INFO: loaded from: classes.dex */
public final class _gn implements _kz {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _gl f1202_a;

    public _gn(_gl _glVar) {
        this.f1202_a = _glVar;
    }

    @Override // p007cj.mobile._kz
    public final void onVideoPause() {
        PtgVideoAdListener ptgVideoAdListener = this.f1202_a.f1183_h;
        if (ptgVideoAdListener != null) {
            ptgVideoAdListener.onVideoPause();
        }
    }

    @Override // p007cj.mobile._kz
    public final void onVideoResume() {
        PtgVideoAdListener ptgVideoAdListener = this.f1202_a.f1183_h;
        if (ptgVideoAdListener != null) {
            ptgVideoAdListener.onVideoResume();
        }
    }

    @Override // p007cj.mobile._kz
    public final void onVideoStart() {
        PtgVideoAdListener ptgVideoAdListener = this.f1202_a.f1183_h;
        if (ptgVideoAdListener != null) {
            ptgVideoAdListener.onVideoStart();
        }
    }
}
