package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public class _gf implements PtgAdNative.NativeExpressAdListener {

    /* JADX INFO: renamed from: _a */
    public PtgAdNative.NativeExpressAdListener f1148_a;

    /* JADX INFO: renamed from: cj.mobile._gf$_a */
    public class RunnableC1552_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdError f1149_a;

        public RunnableC1552_a(AdError adError) {
            this.f1149_a = adError;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _gf.this.f1148_a.onError(this.f1149_a);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gf$_b */
    public class RunnableC1553_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgNativeExpressAd f1151_a;

        public RunnableC1553_b(PtgNativeExpressAd ptgNativeExpressAd) {
            this.f1151_a = ptgNativeExpressAd;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _gf.this.f1148_a.onNativeExpressAdLoad(this.f1151_a);
        }
    }

    public _gf(PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        this.f1148_a = nativeExpressAdListener;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public void onError(AdError adError) {
        if (this.f1148_a != null) {
            C1976_d.m1231_c(new RunnableC1552_a(adError));
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
    public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
        if (this.f1148_a != null) {
            C1976_d.m1231_c(new RunnableC1553_b(ptgNativeExpressAd));
        }
    }
}
