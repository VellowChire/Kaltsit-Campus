package p007cj.mobile.adsdk.lib;

import p007cj.mobile.adsdk.lib.PtgAdSdk;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib._c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1926_c implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1927_d f2456_a;

    public RunnableC1926_c(C1927_d c1927_d) {
        this.f2456_a = c1927_d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgAdSdk.Callback callback = this.f2456_a.f2457_a;
        if (callback != null) {
            callback.success();
        }
    }
}
