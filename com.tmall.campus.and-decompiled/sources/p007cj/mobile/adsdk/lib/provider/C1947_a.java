package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import android.util.Log;
import p007cj.mobile._c4;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._a */
/* JADX INFO: loaded from: classes.dex */
public final class C1947_a implements PtgAdNative {
    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getBiddingToken(AdSlot adSlot, int i) {
        return "";
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getName() {
        Log.e(Logger.ILogger.TAG, "PtgAdSdk.init is not executed, skip PtgAdNative.getName()");
        return "";
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void init(Context context) {
        Log.e(Logger.ILogger.TAG, "PtgAdSdk.init is not executed, skip PtgAdNative.init(Context)");
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadBannerExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        Log.e(Logger.ILogger.TAG, "PtgAdSdk.init is not executed, skip PtgAdNative.loadBannerExpressAd(Context, AdSlot, NativeExpressAdListener)");
        if (nativeExpressAdListener != null) {
            _c4.m488_a(10007, "PtgAdSdk.init is not executed, skip PtgAdNative.loadBannerExpressAd(Context, AdSlot, NativeExpressAdListener)", null, nativeExpressAdListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadDrawExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        Log.e(Logger.ILogger.TAG, "PtgAdSdk.init is not executed, skip PtgAdNative.loadDrawFeedAd(Context, AdSlot, NativeExpressAdListener)");
        if (nativeExpressAdListener != null) {
            _c4.m488_a(10007, "PtgAdSdk.init is not executed, skip PtgAdNative.loadDrawFeedAd(Context, AdSlot, NativeExpressAdListener)", null, nativeExpressAdListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadInteractionExpressAd(Context context, AdSlot adSlot, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener) {
        Log.e(Logger.ILogger.TAG, "PtgAdSdk.init is not executed, skip PtgAdNative.loadInteractionExpressAd(Context, AdSlot, InteractionExpressAdListener)");
        if (interactionExpressAdListener != null) {
            interactionExpressAdListener.onError(new AdErrorImpl(10007, "PtgAdSdk.init is not executed, skip PtgAdNative.loadInteractionExpressAd(Context, AdSlot, InteractionExpressAdListener)", (Object) null));
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadNativeExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        Log.e(Logger.ILogger.TAG, "PtgAdSdk.init is not executed, skip PtgAdNative.loadNativeExpressAd(Context, AdSlot, NativeExpressAdListener)");
        if (nativeExpressAdListener != null) {
            _c4.m488_a(10007, "PtgAdSdk.init is not executed, skip PtgAdNative.loadNativeExpressAd(Context, AdSlot, NativeExpressAdListener)", null, nativeExpressAdListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadRewardVideoAd(Context context, AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        Log.e(Logger.ILogger.TAG, "PtgAdSdk.init is not executed, skip PtgAdNative.loadRewardVideoAd(Context, AdSlot, RewardVideoAdListener)");
        if (rewardVideoAdListener != null) {
            rewardVideoAdListener.onError(new AdErrorImpl(10007, "PtgAdSdk.init is not executed, skip PtgAdNative.loadRewardVideoAd(Context, AdSlot, RewardVideoAdListener)", (Object) null));
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadSplashAd(Context context, AdSlot adSlot, PtgAdNative.SplashAdListener splashAdListener) {
        Log.e(Logger.ILogger.TAG, "PtgAdSdk.init is not executed, skip PtgAdNative.loadSplashAd(Context, AdSlot, SplashAdListener)");
        if (splashAdListener != null) {
            splashAdListener.onError(new AdErrorImpl(10007, "PtgAdSdk.init is not executed, skip PtgAdNative.loadSplashAd(Context, AdSlot, SplashAdListener)", (Object) null));
        }
    }
}
