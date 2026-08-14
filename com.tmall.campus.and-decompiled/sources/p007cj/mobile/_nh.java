package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public class _nh implements PtgAdNative.SplashAdListener {

    /* JADX INFO: renamed from: _a */
    public final PtgAdNative.SplashAdListener f2108_a;

    /* JADX INFO: renamed from: cj.mobile._nh$_a */
    public class RunnableC1674_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdError f2109_a;

        public RunnableC1674_a(AdError adError) {
            this.f2109_a = adError;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAdNative.SplashAdListener splashAdListener = _nh.this.f2108_a;
            if (splashAdListener != null) {
                splashAdListener.onError(this.f2109_a);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._nh$_b */
    public class RunnableC1675_b implements Runnable {
        public RunnableC1675_b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAdNative.SplashAdListener splashAdListener = _nh.this.f2108_a;
            if (splashAdListener != null) {
                splashAdListener.onTimeout();
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._nh$_c */
    public class RunnableC1676_c implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgSplashAd f2112_a;

        public RunnableC1676_c(PtgSplashAd ptgSplashAd) {
            this.f2112_a = ptgSplashAd;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgSplashAd ptgSplashAd;
            PtgAdNative.SplashAdListener splashAdListener = _nh.this.f2108_a;
            if (splashAdListener == null || (ptgSplashAd = this.f2112_a) == null) {
                return;
            }
            splashAdListener.onSplashAdLoad(ptgSplashAd);
        }
    }

    public _nh(PtgAdNative.SplashAdListener splashAdListener) {
        this.f2108_a = splashAdListener;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public void onError(AdError adError) {
        if (this.f2108_a != null) {
            C1976_d.m1231_c(new RunnableC1674_a(adError));
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
    public void onSplashAdLoad(PtgSplashAd ptgSplashAd) {
        if (this.f2108_a != null) {
            C1976_d.m1231_c(new RunnableC1676_c(ptgSplashAd));
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
    public final void onTimeout() {
        if (this.f2108_a != null) {
            C1976_d.m1231_c(new RunnableC1675_b());
        }
    }
}
