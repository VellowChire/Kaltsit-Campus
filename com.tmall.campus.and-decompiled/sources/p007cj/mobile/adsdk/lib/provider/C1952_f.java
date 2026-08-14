package p007cj.mobile.adsdk.lib.provider;

import p007cj.mobile._f4;
import p007cj.mobile._fx;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._f */
/* JADX INFO: loaded from: classes.dex */
public final class C1952_f extends _f4 {

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AdSlot f2609_b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1952_f(PtgAdNative.InteractionExpressAdListener interactionExpressAdListener, AdSlot adSlot) {
        super(interactionExpressAdListener);
        this.f2609_b = adSlot;
    }

    @Override // p007cj.mobile._f4, p007cj.mobile.adsdk.lib.interf.Error
    public final void onError(AdError adError) {
        _fx.m693_a(adError, this.f2609_b);
        super.onError(adError);
    }
}
