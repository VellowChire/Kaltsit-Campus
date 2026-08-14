package p007cj.mobile;

import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _jz implements _b4<C1691_r> {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgAdNative.InteractionExpressAdListener f1565_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f1566_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _k0 f1567_c;

    public _jz(_k0 _k0Var, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener, AdSlot adSlot) {
        this.f1567_c = _k0Var;
        this.f1565_a = interactionExpressAdListener;
        this.f1566_b = adSlot;
    }

    @Override // p007cj.mobile._b4
    /* JADX INFO: renamed from: _a */
    public final void mo369_a(C1691_r c1691_r) {
        Logger.m1203d("PtgInteractionAdLoader", "loadInteractionAd onSuccess");
        C1976_d.m1231_c(new _jy(this, c1691_r));
    }

    @Override // p007cj.mobile._b4
    public final void onError(AdError adError) {
        if (this.f1565_a != null) {
            StringBuilder sbM779_a = _ib.m779_a("loadInteractionAd onError error code:");
            sbM779_a.append(adError.getErrorCode());
            sbM779_a.append("msg:");
            sbM779_a.append(adError.getMessage());
            Logger.m1203d("PtgInteractionAdLoader", sbM779_a.toString());
            PtgAdNative.InteractionExpressAdListener interactionExpressAdListener = this.f1565_a;
            AdErrorImpl adErrorImpl = new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null);
            adErrorImpl.f2472_c = PtgApiProvider.providerName;
            interactionExpressAdListener.onError(adErrorImpl);
        }
    }
}
