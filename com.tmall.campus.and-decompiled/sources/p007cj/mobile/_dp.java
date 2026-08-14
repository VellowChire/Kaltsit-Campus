package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;

/* JADX INFO: loaded from: classes.dex */
public final class _dp implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _do f749_a;

    public _dp(_do _doVar) {
        this.f749_a = _doVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgNativeExpressAd.AdInteractionListener adInteractionListener;
        this.f749_a.m705_a();
        _do _doVar = this.f749_a;
        _mt.m976_a(_doVar, _doVar.f1105_c);
        if (!this.f749_a.f740_O.compareAndSet(false, true) || (adInteractionListener = this.f749_a.f1103_a) == null) {
            return;
        }
        adInteractionListener.onAdShow();
    }
}
