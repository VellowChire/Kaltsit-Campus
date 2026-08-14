package p007cj.mobile.adsdk.lib.provider;

import android.os.Handler;
import android.os.Looper;
import p007cj.mobile._fx;
import p007cj.mobile._nh;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._j */
/* JADX INFO: loaded from: classes.dex */
public final class C1956_j extends _nh {

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _nh f2621_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ AdSlot f2622_c;

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._j$_a */
    public class _a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgSplashAd f2623_a;

        public _a(PtgSplashAd ptgSplashAd) {
            this.f2623_a = ptgSplashAd;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f2623_a.load();
                C1956_j.this.f2621_b.onSplashAdLoad(this.f2623_a);
            } catch (Exception e) {
                C1956_j.this.f2621_b.f2108_a.onError(new AdErrorImpl(10014, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1956_j(PtgAdNative.SplashAdListener splashAdListener, _nh _nhVar, AdSlot adSlot) {
        super(splashAdListener);
        this.f2621_b = _nhVar;
        this.f2622_c = adSlot;
    }

    @Override // p007cj.mobile._nh, p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        _fx.m693_a(adError, this.f2622_c);
        super.onError(adError);
    }

    @Override // p007cj.mobile._nh, cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
    public final void onSplashAdLoad(PtgSplashAd ptgSplashAd) {
        new Handler(Looper.getMainLooper()).post(new _a(ptgSplashAd));
    }
}
