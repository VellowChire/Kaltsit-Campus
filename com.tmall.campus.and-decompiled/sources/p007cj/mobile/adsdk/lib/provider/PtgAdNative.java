package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import p007cj.mobile._ju;
import p007cj.mobile._k2;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public interface PtgAdNative {

    public interface FeedAdListener extends Error {
        void onFeedAdLoad(_ju _juVar);
    }

    public interface InteractionExpressAdListener extends Error {
        void onInteractionAdLoad(PtgInteractionAd ptgInteractionAd);
    }

    public interface InteractiveActivityAdListener extends Error {
        void onInteractiveActivityAdLoad(_k2 _k2Var);
    }

    public interface NativeExpressAdListener extends Error {
        void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd);
    }

    public interface RewardVideoAdListener extends Error {
        void onRewardVideoAdLoad(PtgRewardVideoAd ptgRewardVideoAd);
    }

    public interface SplashAdListener extends Error {
        void onSplashAdLoad(PtgSplashAd ptgSplashAd);

        void onTimeout();
    }

    String getBiddingToken(AdSlot adSlot, int i);

    String getName();

    void init(Context context);

    void loadBannerExpressAd(Context context, AdSlot adSlot, NativeExpressAdListener nativeExpressAdListener);

    @Deprecated
    void loadDrawExpressAd(Context context, AdSlot adSlot, NativeExpressAdListener nativeExpressAdListener);

    void loadInteractionExpressAd(Context context, AdSlot adSlot, InteractionExpressAdListener interactionExpressAdListener);

    void loadNativeExpressAd(Context context, AdSlot adSlot, NativeExpressAdListener nativeExpressAdListener);

    void loadRewardVideoAd(Context context, AdSlot adSlot, RewardVideoAdListener rewardVideoAdListener);

    void loadSplashAd(Context context, AdSlot adSlot, SplashAdListener splashAdListener);
}
