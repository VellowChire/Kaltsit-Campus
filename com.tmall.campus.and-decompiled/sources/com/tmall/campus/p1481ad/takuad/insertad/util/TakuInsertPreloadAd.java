package com.tmall.campus.p1481ad.takuad.insertad.util;

import android.content.Context;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.AdError;
import com.anythink.interstitial.api.ATInterstitial;
import com.anythink.interstitial.api.ATInterstitialListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.takuad.insertad.track.TakuInsertAdTracker;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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

/* JADX INFO: compiled from: TakuInsertPreloadAd.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/insertad/util/TakuInsertPreloadAd;", "", "", "source", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/anythink/interstitial/api/ATInterstitial;", "loadAd", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "programNode", "findInsertId", "(Ljava/lang/String;)Ljava/lang/String;", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TakuInsertPreloadAd {

    @NotNull
    public static final TakuInsertPreloadAd INSTANCE = new TakuInsertPreloadAd();

    /* JADX INFO: renamed from: com.tmall.campus.ad.takuad.insertad.util.TakuInsertPreloadAd$loadAd$2 */
    /* JADX INFO: compiled from: TakuInsertPreloadAd.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/anythink/interstitial/api/ATInterstitial;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.takuad.insertad.util.TakuInsertPreloadAd$loadAd$2", m86453f = "TakuInsertPreloadAd.kt", m86454i = {}, m86455l = {75}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ATInterstitial>, Object> {
        final /* synthetic */ String $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211232(String str, Continuation<? super C211232> continuation) {
            super(2, continuation);
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211232(this.$source, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super ATInterstitial> continuation) {
            return ((C211232) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [T, com.anythink.interstitial.api.ATInterstitial] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? aTInterstitial = new ATInterstitial(AppInfo.INSTANCE.getApplication(), TakuInsertPreloadAd.INSTANCE.findInsertId(this.$source));
                final String str = this.$source;
                aTInterstitial.setAdListener(new ATInterstitialListener() { // from class: com.tmall.campus.ad.takuad.insertad.util.TakuInsertPreloadAd$loadAd$2$1$1
                    @Override // com.anythink.interstitial.api.ATInterstitialListener
                    public void onInterstitialAdLoaded() {
                        Logger.e$default(Logger.INSTANCE, "TakuInsertPreloadAd", "onAdLoadSuccess", null, 4, null);
                        TakuInsertAdTracker.INSTANCE.loadAdSuccess(str, "preload-onAdLoadSuccess", AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        completableDeferredCompletableDeferred$default.complete(objectRef.element);
                    }

                    @Override // com.anythink.interstitial.api.ATInterstitialListener
                    public void onInterstitialAdLoadFail(@NotNull AdError adError) {
                        Intrinsics.checkNotNullParameter(adError, "adError");
                        Logger.e$default(Logger.INSTANCE, "TakuInsertPreloadAd", "onInterstitialAdLoadFail: " + adError.getFullErrorInfo(), null, 4, null);
                        TakuInsertAdTracker.INSTANCE.loadAdFailed(str, "preload-onInterstitialAdLoadFail: " + adError.getFullErrorInfo(), AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        completableDeferredCompletableDeferred$default.complete(null);
                    }

                    @Override // com.anythink.interstitial.api.ATInterstitialListener
                    public void onInterstitialAdClicked(@NotNull ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuInsertPreloadAd", "onInterstitialAdClicked", null, 4, null);
                        TakuInsertAdTracker.INSTANCE.clickAd(str, "preload-onInterstitialAdClicked", AppManifest.OfflineResource.PRELOAD_STRATEGY);
                    }

                    @Override // com.anythink.interstitial.api.ATInterstitialListener
                    public void onInterstitialAdShow(@NotNull ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuInsertPreloadAd", "onInterstitialAdShow：" + atAdInfo, null, 4, null);
                        TakuInsertAdTracker.INSTANCE.showAdSuccess(str, "preload-onInterstitialAdShow：" + atAdInfo, AppManifest.OfflineResource.PRELOAD_STRATEGY);
                        ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, str, null, 2, null);
                    }

                    @Override // com.anythink.interstitial.api.ATInterstitialListener
                    public void onInterstitialAdClose(@NotNull ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuInsertPreloadAd", "onInterstitialAdClose", null, 4, null);
                        TakuInsertAdTracker.INSTANCE.closeAd(str, "preload-onInterstitialAdClose", AppManifest.OfflineResource.PRELOAD_STRATEGY);
                    }

                    @Override // com.anythink.interstitial.api.ATInterstitialListener
                    public void onInterstitialAdVideoStart(@NotNull ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuInsertPreloadAd", "preload-onInterstitialAdVideoStart", null, 4, null);
                    }

                    @Override // com.anythink.interstitial.api.ATInterstitialListener
                    public void onInterstitialAdVideoEnd(@NotNull ATAdInfo atAdInfo) {
                        Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                        Logger.e$default(Logger.INSTANCE, "TakuInsertPreloadAd", "preload-onInterstitialAdVideoEnd", null, 4, null);
                    }

                    @Override // com.anythink.interstitial.api.ATInterstitialListener
                    public void onInterstitialAdVideoError(@NotNull AdError adError) {
                        Intrinsics.checkNotNullParameter(adError, "adError");
                        Logger.e$default(Logger.INSTANCE, "TakuInsertPreloadAd", "preload-onInterstitialAdVideoError: " + adError.getFullErrorInfo(), null, 4, null);
                        completableDeferredCompletableDeferred$default.complete(null);
                    }
                });
                objectRef.element = aTInterstitial;
                aTInterstitial.load();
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
    public final Object loadAd(@NotNull String str, @NotNull Context context, @NotNull Continuation<? super ATInterstitial> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C211232(str, null), continuation);
    }

    public final String findInsertId(String programNode) {
        String programAdId = AdConfigManager.INSTANCE.getProgramAdId(programNode);
        return programAdId == null ? "0" : programAdId;
    }
}
