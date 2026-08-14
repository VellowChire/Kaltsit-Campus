package com.tmall.campus.p1481ad.takuad.incentivead.util;

import android.content.Context;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.AdError;
import com.anythink.rewardvideo.api.ATRewardVideoAd;
import com.anythink.rewardvideo.api.ATRewardVideoListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.takuad.incentivead.enums.TakuIncentiveAdStatus;
import com.tmall.campus.p1481ad.takuad.incentivead.track.TakuIncentiveAdTracker;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakuIncentivePreloadAd.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u000e¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/incentivead/util/TakuIncentivePreloadAd;", "", "", "programNode", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/anythink/rewardvideo/api/ATRewardVideoAd;", "preloadAd", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lcom/tmall/campus/ad/takuad/incentivead/enums/TakuIncentiveAdStatus;", "", "listener", "setOnIncentiveAdListener", "(Lkotlin/jvm/functions/Function1;)V", "unRegisterListener", "()V", "findIncentiveId", "(Ljava/lang/String;)Ljava/lang/String;", "incentiveAdListener", "Lkotlin/jvm/functions/Function1;", "getIncentiveAdListener", "()Lkotlin/jvm/functions/Function1;", "setIncentiveAdListener", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TakuIncentivePreloadAd {

    @NotNull
    public static final TakuIncentivePreloadAd INSTANCE = new TakuIncentivePreloadAd();

    @Nullable
    public static Function1<? super TakuIncentiveAdStatus, Unit> incentiveAdListener;

    @Nullable
    public final Function1<TakuIncentiveAdStatus, Unit> getIncentiveAdListener() {
        return incentiveAdListener;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.takuad.incentivead.util.TakuIncentivePreloadAd$preloadAd$2 */
    /* JADX INFO: compiled from: TakuIncentivePreloadAd.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/anythink/rewardvideo/api/ATRewardVideoAd;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.takuad.incentivead.util.TakuIncentivePreloadAd$preloadAd$2", m86453f = "TakuIncentivePreloadAd.kt", m86454i = {}, m86455l = {86}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ATRewardVideoAd>, Object> {
        final /* synthetic */ String $programNode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211192(String str, Continuation<? super C211192> continuation) {
            super(2, continuation);
            this.$programNode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211192(this.$programNode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super ATRewardVideoAd> continuation) {
            return ((C211192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [T, com.anythink.rewardvideo.api.ATRewardVideoAd] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? aTRewardVideoAd = new ATRewardVideoAd(AppInfo.INSTANCE.getApplication(), TakuIncentivePreloadAd.INSTANCE.findIncentiveId(this.$programNode));
                final String str = this.$programNode;
                aTRewardVideoAd.setAdListener(new ATRewardVideoListener() { // from class: com.tmall.campus.ad.takuad.incentivead.util.TakuIncentivePreloadAd$preloadAd$2$1$1
                    @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                    public void onRewardedVideoAdLoaded() {
                        Logger.e$default(Logger.INSTANCE, "TakuIncentivePreloadAd", "onRewardedVideoAdLoaded", null, 4, null);
                        TakuIncentiveAdTracker.INSTANCE.loadAdSuccess(str, "onRewardedVideoAdLoaded", AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        Function1<TakuIncentiveAdStatus, Unit> incentiveAdListener = TakuIncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(TakuIncentiveAdStatus.LOADSUCCESS);
                        }
                        completableDeferredCompletableDeferred$default.complete(objectRef.element);
                    }

                    @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                    public void onRewardedVideoAdFailed(@NotNull AdError adError) {
                        Intrinsics.checkNotNullParameter(adError, "adError");
                        Logger.e$default(Logger.INSTANCE, "TakuIncentivePreloadAd", "onRewardedVideoAdFailed: " + adError.getFullErrorInfo(), null, 4, null);
                        TakuIncentiveAdTracker.INSTANCE.loadAdFailed(str, "onRewardedVideoAdFailed：" + adError.getFullErrorInfo(), AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        Function1<TakuIncentiveAdStatus, Unit> incentiveAdListener = TakuIncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(TakuIncentiveAdStatus.LOADFAILED);
                        }
                        completableDeferredCompletableDeferred$default.complete(null);
                    }

                    @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                    public void onRewardedVideoAdPlayStart(@NotNull ATAdInfo adInfo) {
                        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuIncentivePreloadAd", "onRewardedVideoAdPlayStart: " + adInfo, null, 4, null);
                        TakuIncentiveAdTracker.INSTANCE.adVideoPlayStart(str, "onRewardedVideoAdPlayStart：" + adInfo, AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        Function1<TakuIncentiveAdStatus, Unit> incentiveAdListener = TakuIncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(TakuIncentiveAdStatus.VIDEOPLAYSTART);
                        }
                    }

                    @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                    public void onRewardedVideoAdPlayEnd(@NotNull ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuIncentivePreloadAd", "onRewardedVideoAdPlayEnd", null, 4, null);
                        TakuIncentiveAdTracker.INSTANCE.adVideoPlayEnd(str, "onRewardedVideoAdPlayEnd", AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        Function1<TakuIncentiveAdStatus, Unit> incentiveAdListener = TakuIncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(TakuIncentiveAdStatus.VIDEOPLAYEND);
                        }
                    }

                    @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                    public void onRewardedVideoAdPlayFailed(@NotNull AdError adError, @Nullable ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(adError, "adError");
                        Logger.e$default(Logger.INSTANCE, "TakuIncentivePreloadAd", "onRewardedVideoAdPlayFailed: " + adError.getFullErrorInfo(), null, 4, null);
                        TakuIncentiveAdTracker.INSTANCE.adVideoPlayFailed(str, "onRewardedVideoAdPlayFailed：" + adError.getFullErrorInfo(), AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        Function1<TakuIncentiveAdStatus, Unit> incentiveAdListener = TakuIncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(TakuIncentiveAdStatus.VIDEOPLAYFAILED);
                        }
                        completableDeferredCompletableDeferred$default.complete(null);
                    }

                    @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                    public void onReward(@NotNull ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuIncentivePreloadAd", "onReward: " + atAdInfo, null, 4, null);
                        TakuIncentiveAdTracker.INSTANCE.adVideoReward(str, "onReward：" + atAdInfo, AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        Function1<TakuIncentiveAdStatus, Unit> incentiveAdListener = TakuIncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(TakuIncentiveAdStatus.REWARD);
                        }
                    }

                    @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                    public void onRewardedVideoAdClosed(@NotNull ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuIncentivePreloadAd", "onRewardedVideoAdClosed", null, 4, null);
                        TakuIncentiveAdTracker.INSTANCE.closeAd(str, "onRewardedVideoAdClosed", AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        Function1<TakuIncentiveAdStatus, Unit> incentiveAdListener = TakuIncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(TakuIncentiveAdStatus.CLOSE);
                        }
                    }

                    @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                    public void onRewardedVideoAdPlayClicked(@NotNull ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuIncentivePreloadAd", "onRewardedVideoAdPlayClicked", null, 4, null);
                        TakuIncentiveAdTracker.INSTANCE.clickAd(str, "onRewardedVideoAdPlayClicked", AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        Function1<TakuIncentiveAdStatus, Unit> incentiveAdListener = TakuIncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(TakuIncentiveAdStatus.CLICK);
                        }
                    }
                });
                objectRef.element = aTRewardVideoAd;
                aTRewardVideoAd.load();
                this.label = 1;
                obj = completableDeferredCompletableDeferred$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Nullable
    public final Object preloadAd(@NotNull String str, @NotNull Context context, @NotNull Continuation<? super ATRewardVideoAd> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C211192(str, null), continuation);
    }

    public final String findIncentiveId(String programNode) {
        String programAdId = AdConfigManager.INSTANCE.getProgramAdId(programNode);
        return programAdId == null ? "0" : programAdId;
    }

    public final void setOnIncentiveAdListener(@Nullable Function1<? super TakuIncentiveAdStatus, Unit> listener) {
        incentiveAdListener = listener;
    }

    public final void unRegisterListener() {
        incentiveAdListener = null;
    }
}
