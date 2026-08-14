package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public class _d8 implements PtgAdNative.NativeExpressAdListener {

    /* JADX INFO: renamed from: _a */
    public final PtgAdNative.NativeExpressAdListener f702_a;

    /* JADX INFO: renamed from: cj.mobile._d8$_a */
    public class RunnableC1497_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdError f703_a;

        public RunnableC1497_a(AdError adError) {
            this.f703_a = adError;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _d8.this.f702_a.onError(this.f703_a);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._d8$_b */
    public class RunnableC1498_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgNativeExpressAd f705_a;

        public RunnableC1498_b(PtgNativeExpressAd ptgNativeExpressAd) {
            this.f705_a = ptgNativeExpressAd;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _d8.this.f702_a.onNativeExpressAdLoad(this.f705_a);
        }
    }

    public _d8(PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        this.f702_a = nativeExpressAdListener;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public void onError(AdError adError) {
        if (this.f702_a != null) {
            C1976_d.m1231_c(new RunnableC1497_a(adError));
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
    public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
        if (this.f702_a != null) {
            C1976_d.m1231_c(new RunnableC1498_b(ptgNativeExpressAd));
        }
    }
}
