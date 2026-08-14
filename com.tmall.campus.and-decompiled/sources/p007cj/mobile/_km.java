package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdError;

/* JADX INFO: loaded from: classes.dex */
public final class _km implements PtgSplashAd.AdInteractionListener {

    /* JADX INFO: renamed from: _a */
    public final PtgSplashAd.AdInteractionListener f1641_a;

    public _km(C1691_r c1691_r, PtgSplashAd.AdInteractionListener adInteractionListener) {
        this.f1641_a = adInteractionListener;
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
    public final void onAdClicked() {
        PtgSplashAd.AdInteractionListener adInteractionListener = this.f1641_a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
    public final void onAdShow() {
        PtgSplashAd.AdInteractionListener adInteractionListener = this.f1641_a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdShow();
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
    public final void onAdSkip() {
        PtgSplashAd.AdInteractionListener adInteractionListener = this.f1641_a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdSkip();
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
    public final void onAdTimeOver() {
        PtgSplashAd.AdInteractionListener adInteractionListener = this.f1641_a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdTimeOver();
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
    public final void onDismiss(int i) {
        PtgSplashAd.AdInteractionListener adInteractionListener = this.f1641_a;
        if (adInteractionListener != null) {
            adInteractionListener.onDismiss(i);
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
    public final void onRenderError(AdError adError) {
        PtgSplashAd.AdInteractionListener adInteractionListener = this.f1641_a;
        if (adInteractionListener != null) {
            adInteractionListener.onRenderError(adError);
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
    public final void onRenderSuccess() {
        PtgSplashAd.AdInteractionListener adInteractionListener = this.f1641_a;
        if (adInteractionListener != null) {
            adInteractionListener.onRenderSuccess();
        }
    }
}
