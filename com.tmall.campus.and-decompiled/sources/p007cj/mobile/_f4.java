package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public class _f4 implements PtgAdNative.InteractionExpressAdListener {

    /* JADX INFO: renamed from: _a */
    public final PtgAdNative.InteractionExpressAdListener f932_a;

    /* JADX INFO: renamed from: cj.mobile._f4$_a */
    public class RunnableC1524_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgInteractionAd f933_a;

        public RunnableC1524_a(PtgInteractionAd ptgInteractionAd) {
            this.f933_a = ptgInteractionAd;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _f4.this.f932_a.onInteractionAdLoad(this.f933_a);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._f4$_b */
    public class RunnableC1525_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdError f935_a;

        public RunnableC1525_b(AdError adError) {
            this.f935_a = adError;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _f4.this.f932_a.onError(this.f935_a);
        }
    }

    public _f4(PtgAdNative.InteractionExpressAdListener interactionExpressAdListener) {
        this.f932_a = interactionExpressAdListener;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public void onError(AdError adError) {
        if (this.f932_a != null) {
            C1976_d.m1231_c(new RunnableC1525_b(adError));
        }
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.InteractionExpressAdListener
    public final void onInteractionAdLoad(PtgInteractionAd ptgInteractionAd) {
        if (this.f932_a != null) {
            C1976_d.m1231_c(new RunnableC1524_a(ptgInteractionAd));
        }
    }
}
