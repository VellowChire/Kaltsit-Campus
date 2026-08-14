package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _f3 implements PtgAdNative.InteractionExpressAdListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgAdNative.InteractionExpressAdListener f928_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f929_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _cf f930_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _em f931_d;

    public _f3(_cf _cfVar, AdSlot adSlot, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener, _em _emVar) {
        this.f928_a = interactionExpressAdListener;
        this.f929_b = adSlot;
        this.f930_c = _cfVar;
        this.f931_d = _emVar;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        int iM402_b = _ak.m402_b(this.f930_c, this.f929_b);
        if (iM402_b <= 0) {
            Logger.m1203d("LAYER_REQUEST", "---> req err,return result...");
            this.f928_a.onError(adError);
            return;
        }
        Logger.m1203d("LAYER_REQUEST", "---> req err,req next layer...");
        _cf _cfVar = this.f930_c;
        AdSlot adSlot = this.f929_b;
        adSlot.mo1121_d(iM402_b);
        PtgAdNative.InteractionExpressAdListener interactionExpressAdListener = this.f928_a;
        _em _emVar = this.f931_d;
        _f4 _f4Var = new _f4(new _f3(_cfVar, adSlot, interactionExpressAdListener, _emVar));
        _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _f4Var);
        if (_chVarM401_a == null) {
            return;
        }
        StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
        sbM779_a.append(adSlot.mo1122_e());
        Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
        _emVar.mo616_a(adSlot, _chVarM401_a, _f4Var);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.InteractionExpressAdListener
    public final void onInteractionAdLoad(PtgInteractionAd ptgInteractionAd) {
        this.f928_a.onInteractionAdLoad(ptgInteractionAd);
    }
}
