package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _d7 implements PtgAdNative.NativeExpressAdListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgAdNative.NativeExpressAdListener f698_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f699_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _cf f700_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _em f701_d;

    public _d7(_cf _cfVar, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, _em _emVar) {
        this.f698_a = nativeExpressAdListener;
        this.f699_b = adSlot;
        this.f700_c = _cfVar;
        this.f701_d = _emVar;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        int iM402_b = _ak.m402_b(this.f700_c, this.f699_b);
        if (iM402_b <= 0) {
            Logger.m1203d("LAYER_REQUEST", "---> req err,return result...");
            this.f698_a.onError(adError);
            return;
        }
        Logger.m1203d("LAYER_REQUEST", "---> req err,req next layer...");
        _cf _cfVar = this.f700_c;
        AdSlot adSlot = this.f699_b;
        adSlot.mo1121_d(iM402_b);
        PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f698_a;
        _em _emVar = this.f701_d;
        _d8 _d8Var = new _d8(new _d7(_cfVar, adSlot, nativeExpressAdListener, _emVar));
        _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _d8Var);
        if (_chVarM401_a == null) {
            return;
        }
        StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
        sbM779_a.append(adSlot.mo1122_e());
        Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
        _emVar.mo616_a(adSlot, _chVarM401_a, _d8Var);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
    public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
        this.f698_a.onNativeExpressAdLoad(ptgNativeExpressAd);
    }
}
