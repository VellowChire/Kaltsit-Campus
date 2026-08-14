package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._b */
/* JADX INFO: loaded from: classes.dex */
public final class C1948_b implements PtgAdNative {

    /* JADX INFO: renamed from: _a */
    public final PtgAdNative f2567_a;

    public C1948_b(PtgAdNative ptgAdNative) {
        this.f2567_a = ptgAdNative;
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getBiddingToken(AdSlot adSlot, int i) {
        PtgAdNative ptgAdNative = this.f2567_a;
        return ptgAdNative != null ? ptgAdNative.getBiddingToken(adSlot, i) : "";
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getName() {
        PtgAdNative ptgAdNative = this.f2567_a;
        return ptgAdNative != null ? ptgAdNative.getName() : "";
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void init(Context context) {
        PtgAdNative ptgAdNative = this.f2567_a;
        if (ptgAdNative != null) {
            ptgAdNative.init(context);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadBannerExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        PtgAdNative ptgAdNative = this.f2567_a;
        if (ptgAdNative != null) {
            ptgAdNative.loadBannerExpressAd(context, adSlot, nativeExpressAdListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    @Deprecated
    public final void loadDrawExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        PtgAdNative ptgAdNative = this.f2567_a;
        if (ptgAdNative != null) {
            ptgAdNative.loadDrawExpressAd(context, adSlot, nativeExpressAdListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadInteractionExpressAd(Context context, AdSlot adSlot, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener) {
        PtgAdNative ptgAdNative = this.f2567_a;
        if (ptgAdNative != null) {
            ptgAdNative.loadInteractionExpressAd(context, adSlot, interactionExpressAdListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadNativeExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        PtgAdNative ptgAdNative = this.f2567_a;
        if (ptgAdNative != null) {
            ptgAdNative.loadNativeExpressAd(context, adSlot, nativeExpressAdListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadRewardVideoAd(Context context, AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        PtgAdNative ptgAdNative = this.f2567_a;
        if (ptgAdNative != null) {
            ptgAdNative.loadRewardVideoAd(context, adSlot, rewardVideoAdListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadSplashAd(Context context, AdSlot adSlot, PtgAdNative.SplashAdListener splashAdListener) {
        PtgAdNative ptgAdNative = this.f2567_a;
        if (ptgAdNative != null) {
            ptgAdNative.loadSplashAd(context, adSlot, splashAdListener);
        }
    }
}
