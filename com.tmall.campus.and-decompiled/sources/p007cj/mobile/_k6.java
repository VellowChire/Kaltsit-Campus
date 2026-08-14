package p007cj.mobile;

import android.view.View;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;

/* JADX INFO: loaded from: classes.dex */
public final class _k6 implements PtgNativeExpressAd.ExpressAdInteractionListener, PtgNativeExpressAd.AdInteractionListener {

    /* JADX INFO: renamed from: _a */
    public final PtgNativeExpressAd.ExpressAdInteractionListener f1577_a;

    public _k6(C1691_r c1691_r, PtgNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        this.f1577_a = expressAdInteractionListener;
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
    public final void onAdClicked() {
        PtgNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.f1577_a;
        if (expressAdInteractionListener != null) {
            expressAdInteractionListener.onAdClicked();
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
    public final void onAdDismiss() {
        PtgNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.f1577_a;
        if (expressAdInteractionListener instanceof PtgNativeExpressAd.AdInteractionListener) {
            expressAdInteractionListener = (PtgNativeExpressAd.AdInteractionListener) expressAdInteractionListener;
        } else if (!(expressAdInteractionListener instanceof PtgNativeExpressAd.ExpressAdInteractionListener)) {
            return;
        }
        expressAdInteractionListener.onAdDismiss();
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
    public final void onAdShow() {
        PtgNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.f1577_a;
        if (expressAdInteractionListener != null) {
            expressAdInteractionListener.onAdShow();
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
    public final void onRenderFail(AdError adError) {
        PtgNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.f1577_a;
        if (expressAdInteractionListener != null) {
            expressAdInteractionListener.onRenderFail(adError);
        }
    }

    @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
    public final void onRenderSuccess(View view) {
        PtgNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.f1577_a;
        if (expressAdInteractionListener != null) {
            expressAdInteractionListener.onRenderSuccess(view);
        }
    }
}
