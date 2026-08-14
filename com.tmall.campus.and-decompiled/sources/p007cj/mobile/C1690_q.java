package p007cj.mobile;

import android.view.View;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;

/* JADX INFO: renamed from: cj.mobile._q */
/* JADX INFO: loaded from: classes.dex */
public final class C1690_q {

    /* JADX INFO: renamed from: _a */
    public static final _a f2356_a = new _a();

    /* JADX INFO: renamed from: _b */
    public static final _b f2357_b = new _b();

    /* JADX INFO: renamed from: cj.mobile._q$_a */
    public class _a implements PtgNativeExpressAd.AdInteractionListener {
        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onAdClicked() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onAdDismiss() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onAdShow() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onRenderFail(AdError adError) {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
        public final void onRenderSuccess(View view) {
        }
    }

    /* JADX INFO: renamed from: cj.mobile._q$_b */
    public class _b implements PtgInteractionAd.AdInteractionListener {
        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
        public final void onAdClicked() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
        public final void onAdDismiss() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
        public final void onAdShow() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
        public final void onRenderError(AdError adError) {
        }
    }
}
