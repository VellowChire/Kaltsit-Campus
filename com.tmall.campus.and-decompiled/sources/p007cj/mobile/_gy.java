package p007cj.mobile;

import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public final class _gy implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ AdSlot f1280_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _b4 f1281_b;

    public _gy(AdSlot adSlot, _b4 _b4Var) {
        this.f1280_a = adSlot;
        this.f1281_b = _b4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _lw.m916_b(this.f1280_a, this.f1281_b);
    }
}
