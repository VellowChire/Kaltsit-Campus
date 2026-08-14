package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;

/* JADX INFO: loaded from: classes.dex */
public final class _nr implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1617_k f2158_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _np f2159_b;

    public _nr(_np _npVar, C1617_k c1617_k) {
        this.f2159_b = _npVar;
        this.f2158_a = c1617_k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1617_k c1617_k;
        int i;
        PtgSplashAd.AdInteractionListener adInteractionListener = this.f2159_b.f2136_i;
        if (adInteractionListener == null || (c1617_k = this.f2158_a) == null || (i = c1617_k.f1568_a) <= 0) {
            return;
        }
        adInteractionListener.onDismiss(i);
    }
}
