package com.tmall.campus.p1481ad.takuad.incentivead.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.AdError;
import com.anythink.interstitial.api.ATInterstitial;
import com.anythink.rewardvideo.api.ATRewardVideoAd;
import com.anythink.rewardvideo.api.ATRewardVideoListener;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.takuad.incentivead.track.TakuIncentiveAdTracker;
import com.tmall.campus.p1481ad.util.AdWVDataTransferUtil;
import com.tmall.campus.p1499ui.widget.LoadingPopup;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: TakuIncentiveAd.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/incentivead/util/TakuIncentiveAd;", "", "", "programNode", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "", "loadAd", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", "destroy", "()V", "findIncentiveId", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "showAd", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/tmall/campus/ui/widget/LoadingPopup;", "loading$delegate", "Lkotlin/Lazy;", "getLoading", "()Lcom/tmall/campus/ui/widget/LoadingPopup;", DXRecyclerLayout.LOAD_MORE_LOADING_STRING, "Lcom/anythink/rewardvideo/api/ATRewardVideoAd;", "mRewardVideoAd", "Lcom/anythink/rewardvideo/api/ATRewardVideoAd;", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TakuIncentiveAd {

    @NotNull
    public static final TakuIncentiveAd INSTANCE = new TakuIncentiveAd();

    /* JADX INFO: renamed from: loading$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy loading = LazyKt__LazyJVMKt.lazy(new Function0<LoadingPopup>() { // from class: com.tmall.campus.ad.takuad.incentivead.util.TakuIncentiveAd$loading$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LoadingPopup invoke() {
            return new LoadingPopup();
        }
    });

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    public static ATRewardVideoAd mRewardVideoAd;

    public final LoadingPopup getLoading() {
        return (LoadingPopup) loading.getValue();
    }

    public final void loadAd(@NotNull final String programNode, @NotNull final WVCallBackContext callback) {
        Intrinsics.checkNotNullParameter(programNode, "programNode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Context context = callback.getWebview().getContext();
        LoadingPopup loading2 = getLoading();
        Intrinsics.checkNotNull(context);
        loading2.showLoading(context, !Intrinsics.areEqual(programNode, "flowerTaskCenter"));
        ATRewardVideoAd aTRewardVideoAd = new ATRewardVideoAd(AppInfo.INSTANCE.getApplication(), findIncentiveId(programNode));
        aTRewardVideoAd.setAdListener(new ATRewardVideoListener() { // from class: com.tmall.campus.ad.takuad.incentivead.util.TakuIncentiveAd$loadAd$1$1
            @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
            public void onRewardedVideoAdLoaded() {
                Logger.e$default(Logger.INSTANCE, "TakuIncentiveAd", "onRewardedVideoAdLoaded", null, 4, null);
                TakuIncentiveAdTracker.INSTANCE.loadAdSuccess(programNode, "onRewardedVideoAdLoaded", "loadNow");
                TakuIncentiveAd takuIncentiveAd = TakuIncentiveAd.INSTANCE;
                Context context2 = context;
                Intrinsics.checkNotNullExpressionValue(context2, "$context");
                takuIncentiveAd.showAd(context2, programNode);
            }

            @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
            public void onRewardedVideoAdFailed(@NotNull AdError adError) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                TakuIncentiveAd.INSTANCE.getLoading().hideLoading();
                Logger.e$default(Logger.INSTANCE, "TakuIncentiveAd", "onRewardedVideoAdFailed: " + adError.getFullErrorInfo(), null, 4, null);
                TakuIncentiveAdTracker.INSTANCE.loadAdFailed(programNode, "onRewardedVideoAdFailed：" + adError.getFullErrorInfo(), "loadNow");
                WindVaneExtensionsKt.safeError(callback, (String) null);
            }

            @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
            public void onRewardedVideoAdPlayStart(@NotNull ATAdInfo adInfo) {
                Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                Logger.e$default(Logger.INSTANCE, "TakuIncentiveAd", "onRewardedVideoAdPlayStart: " + adInfo, null, 4, null);
                TakuIncentiveAdTracker.INSTANCE.adVideoPlayStart(programNode, "onRewardedVideoAdPlayStart：" + adInfo, "loadNow");
            }

            @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
            public void onRewardedVideoAdPlayEnd(@NotNull ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                Logger.e$default(Logger.INSTANCE, "TakuIncentiveAd", "onRewardedVideoAdPlayEnd", null, 4, null);
                TakuIncentiveAdTracker.INSTANCE.adVideoPlayEnd(programNode, "onRewardedVideoAdPlayEnd", "loadNow");
            }

            @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
            public void onRewardedVideoAdPlayFailed(@NotNull AdError adError, @Nullable ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                TakuIncentiveAd.INSTANCE.getLoading().hideLoading();
                Logger.e$default(Logger.INSTANCE, "TakuIncentiveAd", "onRewardedVideoAdPlayFailed: " + adError.getFullErrorInfo(), null, 4, null);
                TakuIncentiveAdTracker.INSTANCE.adVideoPlayFailed(programNode, "onRewardedVideoAdPlayFailed：" + adError.getFullErrorInfo(), "loadNow");
                WindVaneExtensionsKt.safeError(callback, (String) null);
            }

            @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
            public void onReward(@NotNull ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                Logger.e$default(Logger.INSTANCE, "TakuIncentiveAd", "onReward: " + atAdInfo, null, 4, null);
                TakuIncentiveAdTracker.INSTANCE.adVideoReward(programNode, "onReward：" + atAdInfo, "loadNow");
                WindVaneExtensionsKt.safeSuccess(callback, AdWVDataTransferUtil.INSTANCE.adWVResult(true));
            }

            @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
            public void onRewardedVideoAdClosed(@NotNull ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                Logger.e$default(Logger.INSTANCE, "TakuIncentiveAd", "onRewardedVideoAdClosed", null, 4, null);
                TakuIncentiveAdTracker.INSTANCE.closeAd(programNode, "onRewardedVideoAdClosed", "loadNow");
                WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
            }

            @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
            public void onRewardedVideoAdPlayClicked(@NotNull ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                Logger.e$default(Logger.INSTANCE, "TakuIncentiveAd", "onRewardedVideoAdPlayClicked", null, 4, null);
                TakuIncentiveAdTracker.INSTANCE.clickAd(programNode, "onRewardedVideoAdPlayClicked", "loadNow");
            }
        });
        mRewardVideoAd = aTRewardVideoAd;
        aTRewardVideoAd.load();
    }

    public final String findIncentiveId(String programNode) {
        String programAdId = AdConfigManager.INSTANCE.getProgramAdId(programNode);
        return programAdId == null ? "0" : programAdId;
    }

    public final void showAd(Context context, String programNode) {
        ATRewardVideoAd aTRewardVideoAd;
        Unit unit = null;
        ATInterstitial.entryAdScenario(programNode, null);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            INSTANCE.getLoading().hideLoading();
            ATRewardVideoAd aTRewardVideoAd2 = mRewardVideoAd;
            if (aTRewardVideoAd2 != null && aTRewardVideoAd2.isAdReady() && (aTRewardVideoAd = mRewardVideoAd) != null) {
                aTRewardVideoAd.show(activity);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            getLoading().hideLoading();
        }
    }

    public final void destroy() {
        mRewardVideoAd = null;
        getLoading().clear();
    }
}
