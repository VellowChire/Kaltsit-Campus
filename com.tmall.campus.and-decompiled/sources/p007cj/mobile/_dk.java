package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _dk implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _dm f722_a;

    public _dk(_dm _dmVar) {
        this.f722_a = _dmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgNativeExpressAd.AdInteractionListener adInteractionListener;
        _dm _dmVar = this.f722_a;
        if (!C1973_a.m1215_a(_dmVar.f726_c, _dmVar.f733_j) || (adInteractionListener = this.f722_a.f724_a) == null) {
            return;
        }
        adInteractionListener.onAdShow();
    }
}
