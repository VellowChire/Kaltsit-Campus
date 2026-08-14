package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ge implements PtgAdNative.NativeExpressAdListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ AdSlot f1144_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _cf f1145_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ PtgAdNative.NativeExpressAdListener f1146_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _em f1147_d;

    public _ge(_cf _cfVar, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, _em _emVar) {
        this.f1144_a = adSlot;
        this.f1145_b = _cfVar;
        this.f1146_c = nativeExpressAdListener;
        this.f1147_d = _emVar;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        int iM402_b = _ak.m402_b(this.f1145_b, this.f1144_a);
        if (iM402_b <= 0) {
            Logger.m1203d("LAYER_REQUEST", "---> req err,return result...");
            this.f1146_c.onError(adError);
            return;
        }
        Logger.m1203d("LAYER_REQUEST", "---> req err,req next layer...");
        _cf _cfVar = this.f1145_b;
        AdSlot adSlot = this.f1144_a;
        adSlot.mo1121_d(iM402_b);
        PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f1146_c;
        _em _emVar = this.f1147_d;
        _gf _gfVar = new _gf(new _ge(_cfVar, adSlot, nativeExpressAdListener, _emVar));
        _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _gfVar);
        if (_chVarM401_a == null) {
            return;
        }
        StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
        sbM779_a.append(adSlot.mo1122_e());
        Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
        _emVar.mo616_a(adSlot, _chVarM401_a, _gfVar);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
    public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
        this.f1146_c.onNativeExpressAdLoad(ptgNativeExpressAd);
    }
}
