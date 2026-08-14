package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _dq implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _do f750_a;

    public _dq(_do _doVar) {
        this.f750_a = _doVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgNativeExpressAd.AdInteractionListener adInteractionListener;
        _do _doVar = this.f750_a;
        if (!C1973_a.m1215_a(_doVar.f1105_c, _doVar.f740_O) || (adInteractionListener = this.f750_a.f1103_a) == null) {
            return;
        }
        adInteractionListener.onAdShow();
    }
}
