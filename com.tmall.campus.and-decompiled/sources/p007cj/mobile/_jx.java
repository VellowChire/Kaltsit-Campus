package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.model.AdError;

/* JADX INFO: loaded from: classes.dex */
public final class _jx implements PtgInteractionAd.AdInteractionListener {

    /* JADX INFO: renamed from: _a */
    public final PtgInteractionAd.AdInteractionListener f1550_a;

    public _jx(C1691_r c1691_r, PtgInteractionAd.AdInteractionListener adInteractionListener) {
        this.f1550_a = adInteractionListener;
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
    public final void onAdClicked() {
        PtgInteractionAd.AdInteractionListener adInteractionListener = this.f1550_a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
    public final void onAdDismiss() {
        PtgInteractionAd.AdInteractionListener adInteractionListener = this.f1550_a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdDismiss();
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
    public final void onAdShow() {
        PtgInteractionAd.AdInteractionListener adInteractionListener = this.f1550_a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdShow();
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
    public final void onRenderError(AdError adError) {
        PtgInteractionAd.AdInteractionListener adInteractionListener = this.f1550_a;
        if (adInteractionListener != null) {
            adInteractionListener.onRenderError(adError);
        }
    }
}
