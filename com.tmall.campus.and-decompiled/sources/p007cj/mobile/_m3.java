package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _m3 implements PtgAdNative.RewardVideoAdListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgAdNative.RewardVideoAdListener f1859_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f1860_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _cf f1861_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _em f1862_d;

    public _m3(_cf _cfVar, AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener, _em _emVar) {
        this.f1859_a = rewardVideoAdListener;
        this.f1860_b = adSlot;
        this.f1861_c = _cfVar;
        this.f1862_d = _emVar;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        int iM402_b = _ak.m402_b(this.f1861_c, this.f1860_b);
        if (iM402_b <= 0) {
            Logger.m1203d("LAYER_REQUEST", "---> req err,return result...");
            this.f1859_a.onError(adError);
            return;
        }
        Logger.m1203d("LAYER_REQUEST", "---> req err,req next layer...");
        _cf _cfVar = this.f1861_c;
        AdSlot adSlot = this.f1860_b;
        adSlot.mo1121_d(iM402_b);
        PtgAdNative.RewardVideoAdListener rewardVideoAdListener = this.f1859_a;
        _em _emVar = this.f1862_d;
        _m4 _m4Var = new _m4(new _m3(_cfVar, adSlot, rewardVideoAdListener, _emVar));
        _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _m4Var);
        if (_chVarM401_a == null) {
            return;
        }
        StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
        sbM779_a.append(adSlot.mo1122_e());
        Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
        _emVar.mo616_a(adSlot, _chVarM401_a, _m4Var);
    }

    @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.RewardVideoAdListener
    public final void onRewardVideoAdLoad(PtgRewardVideoAd ptgRewardVideoAd) {
        this.f1859_a.onRewardVideoAdLoad(ptgRewardVideoAd);
    }
}
