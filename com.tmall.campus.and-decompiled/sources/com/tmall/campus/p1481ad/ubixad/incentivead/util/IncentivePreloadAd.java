package com.tmall.campus.p1481ad.ubixad.incentivead.util;

import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.ubixad.incentivead.enums.IncentiveAdStatus;
import com.tmall.campus.p1481ad.ubixad.incentivead.track.IncentiveAdTracker;
import com.ubixnow.adtype.reward.api.UMNRewardAd;
import com.ubixnow.adtype.reward.api.UMNRewardListener;
import com.ubixnow.adtype.reward.api.UMNRewardParams;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.bean.UMNAdInfo;
import com.ubixnow.core.bean.UMNEcpmInfo;
import java.util.HashMap;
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

/* JADX INFO: compiled from: IncentivePreloadAd.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R0\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u000e¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/incentivead/util/IncentivePreloadAd;", "", "", "source", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/ubixnow/adtype/reward/api/UMNRewardAd;", "preloadAd", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lcom/tmall/campus/ad/ubixad/incentivead/enums/IncentiveAdStatus;", "", "listener", "setOnIncentiveAdListener", "(Lkotlin/jvm/functions/Function1;)V", "findIncentiveId", "(Ljava/lang/String;)Ljava/lang/String;", "incentiveAdListener", "Lkotlin/jvm/functions/Function1;", "getIncentiveAdListener", "()Lkotlin/jvm/functions/Function1;", "setIncentiveAdListener", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class IncentivePreloadAd {

    @NotNull
    public static final IncentivePreloadAd INSTANCE = new IncentivePreloadAd();

    @Nullable
    public static Function1<? super IncentiveAdStatus, Unit> incentiveAdListener;

    @Nullable
    public final Function1<IncentiveAdStatus, Unit> getIncentiveAdListener() {
        return incentiveAdListener;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.ubixad.incentivead.util.IncentivePreloadAd$preloadAd$2 */
    /* JADX INFO: compiled from: IncentivePreloadAd.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/ubixnow/adtype/reward/api/UMNRewardAd;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.ubixad.incentivead.util.IncentivePreloadAd$preloadAd$2", m86453f = "IncentivePreloadAd.kt", m86454i = {}, m86455l = {100}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UMNRewardAd>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211302(String str, Context context, Continuation<? super C211302> continuation) {
            super(2, continuation);
            this.$source = str;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211302(this.$source, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super UMNRewardAd> continuation) {
            return ((C211302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ubixnow.adtype.reward.api.UMNRewardAd] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                UMNRewardParams uMNRewardParamsBuild = new UMNRewardParams.Builder().setSlotId(IncentivePreloadAd.INSTANCE.findIncentiveId(this.$source)).build();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Context context = this.$context;
                final String str = this.$source;
                ?? uMNRewardAd = new UMNRewardAd(context, uMNRewardParamsBuild, new UMNRewardListener() { // from class: com.tmall.campus.ad.ubixad.incentivead.util.IncentivePreloadAd.preloadAd.2.1
                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onAdClicked() {
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onAdClicked", null, 4, null);
                        IncentiveAdTracker.INSTANCE.clickAd(str, "onAdClicked");
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.CLICK);
                        }
                    }

                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onAdDismiss() {
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onAdDismiss", null, 4, null);
                        IncentiveAdTracker.INSTANCE.closeAd(str, "onAdDismiss");
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.DISMISS);
                        }
                    }

                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onAdShow() {
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onAdShow", null, 4, null);
                        IncentiveAdTracker.INSTANCE.showAdSuccess(str, "onAdShow");
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.SHOW);
                        }
                    }

                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onVideoPlayStart() {
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onVideoPlayStart", null, 4, null);
                        IncentiveAdTracker.INSTANCE.videoAdStart(str, "onVideoPlayStart");
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.VIDEOPLAYSTART);
                        }
                    }

                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onVideoPlayComplete() {
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onVideoPlayComplete", null, 4, null);
                        IncentiveAdTracker.INSTANCE.videoAdComplete(str, "onVideoPlayComplete");
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.VIDEOPLAYCOMPLETE);
                        }
                    }

                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onRewardVerify() {
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onRewardVerify", null, 4, null);
                        IncentiveAdTracker.INSTANCE.adMissionComplete(str, "onMissionComplete");
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.REWARDVERIFY);
                        }
                    }

                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onVideoSkip() {
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onVideoSkip", null, 4, null);
                        IncentiveAdTracker.INSTANCE.videoAdSkip(str, "onVideoSkip");
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.VIDEOSKIP);
                        }
                    }

                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onVideoPlayError(@NotNull UMNError errorInfo) {
                        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onVideoPlayError", null, 4, null);
                        IncentiveAdTracker.INSTANCE.showAdFailed(str, "onVideoPlayError:" + errorInfo);
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.VIDEOPLAYERROR);
                        }
                        completableDeferredCompletableDeferred$default.complete(null);
                    }

                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onAdLoadSuccess(@NotNull UMNAdInfo adInfo) {
                        UMNEcpmInfo ecpmInfo;
                        String ecpm;
                        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onAdLoadSuccess", null, 4, null);
                        HashMap<String, String> map = adInfo.extraMap;
                        UMNRewardAd uMNRewardAd2 = objectRef.element;
                        if (uMNRewardAd2 != null && (ecpmInfo = uMNRewardAd2.getEcpmInfo()) != null && (ecpm = ecpmInfo.getEcpm()) != null) {
                            Intrinsics.checkNotNull(map);
                            map.put("ecpm", ecpm);
                        }
                        Intrinsics.checkNotNull(map);
                        UMNRewardAd uMNRewardAd3 = objectRef.element;
                        map.put("isValid", String.valueOf(uMNRewardAd3 != null ? Boolean.valueOf(uMNRewardAd3.isValid()) : null));
                        IncentiveAdTracker incentiveAdTracker = IncentiveAdTracker.INSTANCE;
                        String str2 = str;
                        String string = map.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        incentiveAdTracker.loadAdSuccess(str2, "onAdLoadSuccess", string);
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.LOADSUCCESS);
                        }
                        completableDeferredCompletableDeferred$default.complete(objectRef.element);
                    }

                    @Override // com.ubixnow.adtype.reward.api.UMNRewardListener
                    public void onError(@NotNull UMNError errorInfo) {
                        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                        Logger.e$default(Logger.INSTANCE, "IncentiveAd", "onError:" + errorInfo.code + ' ' + errorInfo.msg, null, 4, null);
                        IncentiveAdTracker.INSTANCE.loadAdFailed(str, "onError: " + errorInfo);
                        Function1<IncentiveAdStatus, Unit> incentiveAdListener = IncentivePreloadAd.INSTANCE.getIncentiveAdListener();
                        if (incentiveAdListener != null) {
                            incentiveAdListener.invoke(IncentiveAdStatus.ERROR);
                        }
                        completableDeferredCompletableDeferred$default.complete(null);
                    }
                });
                objectRef.element = uMNRewardAd;
                uMNRewardAd.loadAd();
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
    public final Object preloadAd(@NotNull String str, @NotNull Context context, @NotNull Continuation<? super UMNRewardAd> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C211302(str, context, null), continuation);
    }

    public final String findIncentiveId(String source) {
        return Intrinsics.areEqual(source, "game") ? ConfigUtils.readStringConfig("advertisement_ubix_game_incentive_video_id", "15031647") : ConfigUtils.readStringConfig("advertisement_ubix_incentive_video_id", "15031587");
    }

    public final void setOnIncentiveAdListener(@Nullable Function1<? super IncentiveAdStatus, Unit> listener) {
        incentiveAdListener = listener;
    }
}
