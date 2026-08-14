package p007cj.mobile.p012fw.provider;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._c4;
import p007cj.mobile._ip;
import p007cj.mobile._iq;
import p007cj.mobile._jz;
import p007cj.mobile._k0;
import p007cj.mobile._k8;
import p007cj.mobile._k9;
import p007cj.mobile._kd;
import p007cj.mobile._ke;
import p007cj.mobile._ko;
import p007cj.mobile._kp;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.PtgAdProxy;

/* JADX INFO: loaded from: classes.dex */
public class PtgApiProvider implements PtgAdNative {
    public static final String providerName = "ptgapi";
    private final String TAG = "PtgApiProvider";
    private AtomicBoolean mHasInit = new AtomicBoolean();

    private void checkInit() {
        if (this.mHasInit.get()) {
            return;
        }
        init(PtgAdSdk.getContext());
    }

    private boolean checkInitConditions(Error error) {
        if (PtgAdSdk.getContext() != null) {
            return true;
        }
        if (error == null) {
            return false;
        }
        Logger.m1203d("PtgApiProvider", "checkInitConditions context unInitialize");
        error.onError(new AdErrorImpl(10007, "context unInitialize", (Object) null));
        return false;
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public String getBiddingToken(AdSlot adSlot, int i) {
        return "";
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public String getName() {
        return providerName;
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public void init(Context context) {
        if (this.mHasInit.compareAndSet(false, true)) {
            PtgAdProxy.initialize(context);
            Logger.m1203d("PtgApiProvider", "init PtgApiProvider");
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public void loadBannerExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (checkInitConditions(nativeExpressAdListener)) {
            checkInit();
            PtgAdProxy.getBannerAd(context, adSlot, new _ip(new _iq(), nativeExpressAdListener, adSlot, context));
        } else {
            Logger.m1203d("PtgApiProvider", "PtgApi 初始化条件失败");
            if (nativeExpressAdListener != null) {
                _c4.m488_a(10007, "PtgApi 初始化条件失败", null, nativeExpressAdListener);
            }
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public void loadDrawExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (checkInitConditions(nativeExpressAdListener)) {
            checkInit();
            if (nativeExpressAdListener != null) {
                _c4.m488_a(PtgErrorCode.SDK_NOT_SUPPORT, "Ptgapi does not support DrawFeedAd ", null, nativeExpressAdListener);
                return;
            }
            return;
        }
        Logger.m1203d("PtgApiProvider", "PtgApi 初始化条件失败");
        if (nativeExpressAdListener != null) {
            _c4.m488_a(10007, "PtgApi 初始化条件失败", null, nativeExpressAdListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public void loadInteractionExpressAd(Context context, AdSlot adSlot, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener) {
        if (checkInitConditions(interactionExpressAdListener)) {
            checkInit();
            _k0 _k0Var = new _k0();
            Logger.m1203d("PtgInteractionAdLoader", "loadInteractionAd start loading...");
            PtgAdProxy.getInteractionAd(context, adSlot, new _jz(_k0Var, interactionExpressAdListener, adSlot));
            return;
        }
        Logger.m1203d("PtgApiProvider", "PtgApi 初始化条件失败");
        if (interactionExpressAdListener != null) {
            interactionExpressAdListener.onError(new AdErrorImpl(10007, "PtgApi 初始化条件失败", (Object) null));
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public void loadNativeExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (checkInitConditions(nativeExpressAdListener)) {
            checkInit();
            PtgAdProxy.getFeedAd(context, adSlot, new _k8(new _k9(), nativeExpressAdListener, adSlot, context));
        } else {
            Logger.m1203d("PtgApiProvider", "PtgApi 初始化条件失败");
            if (nativeExpressAdListener != null) {
                _c4.m488_a(10007, "PtgApi 初始化条件失败", null, nativeExpressAdListener);
            }
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public void loadRewardVideoAd(Context context, AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        if (checkInitConditions(rewardVideoAdListener)) {
            checkInit();
            _ke _keVar = new _ke();
            _keVar.f1619_a = rewardVideoAdListener;
            PtgAdProxy.getRewardVideoAd(context, adSlot, new _kd(_keVar, adSlot, rewardVideoAdListener));
            return;
        }
        Logger.m1203d("PtgApiProvider", "PtgApi 初始化条件失败");
        if (rewardVideoAdListener != null) {
            rewardVideoAdListener.onError(new AdErrorImpl(10007, "PtgApi 初始化条件失败", (Object) null));
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public void loadSplashAd(Context context, AdSlot adSlot, PtgAdNative.SplashAdListener splashAdListener) {
        if (!checkInitConditions(splashAdListener)) {
            Logger.m1203d("PtgApiProvider", "PtgApi 初始化条件失败");
            if (splashAdListener != null) {
                splashAdListener.onError(new AdErrorImpl(10007, "PtgApi 初始化条件失败", (Object) null));
                return;
            }
            return;
        }
        checkInit();
        _kp _kpVar = new _kp();
        if (context != null) {
            PtgAdProxy.getSplashAd(context, adSlot, new _ko(_kpVar, splashAdListener, adSlot, context));
        } else if (splashAdListener != null) {
            splashAdListener.onError(new AdErrorImpl(10007, "Context unavailable", (Object) null));
        }
    }
}
