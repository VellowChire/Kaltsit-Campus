package p007cj.mobile.adsdk.lib.provider;

import p007cj.mobile._fx;
import p007cj.mobile._m4;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._n */
/* JADX INFO: loaded from: classes.dex */
public final class C1960_n extends _m4 {

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f2636_b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1960_n(PtgAdNative.RewardVideoAdListener rewardVideoAdListener, AdSlot adSlot) {
        super(rewardVideoAdListener);
        this.f2636_b = adSlot;
    }

    @Override // p007cj.mobile._m4, p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        _fx.m693_a(adError, this.f2636_b);
        super.onError(adError);
    }
}
