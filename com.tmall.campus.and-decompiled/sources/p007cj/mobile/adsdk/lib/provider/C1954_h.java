package p007cj.mobile.adsdk.lib.provider;

import p007cj.mobile._d8;
import p007cj.mobile._fx;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._h */
/* JADX INFO: loaded from: classes.dex */
public final class C1954_h extends _d8 {

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f2615_b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1954_h(PtgAdNative.NativeExpressAdListener nativeExpressAdListener, AdSlot adSlot) {
        super(nativeExpressAdListener);
        this.f2615_b = adSlot;
    }

    @Override // p007cj.mobile._d8, p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        _fx.m693_a(adError, this.f2615_b);
        super.onError(adError);
    }
}
