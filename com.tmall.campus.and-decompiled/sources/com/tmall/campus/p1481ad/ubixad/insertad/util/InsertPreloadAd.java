package com.tmall.campus.p1481ad.ubixad.insertad.util;

import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.ubixad.insertad.track.InsertAdTracker;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.utils.ResourceUtils;
import com.ubixnow.adtype.interstital.api.UMNInterstitalAd;
import com.ubixnow.adtype.interstital.api.UMNInterstitalListener;
import com.ubixnow.adtype.interstital.api.UMNInterstitalParams;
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

/* JADX INFO: compiled from: InsertPreloadAd.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/insertad/util/InsertPreloadAd;", "", "", "source", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/ubixnow/adtype/interstital/api/UMNInterstitalAd;", "loadAd", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "programNode", "findInsertId", "(Ljava/lang/String;)Ljava/lang/String;", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class InsertPreloadAd {

    @NotNull
    public static final InsertPreloadAd INSTANCE = new InsertPreloadAd();

    /* JADX INFO: renamed from: com.tmall.campus.ad.ubixad.insertad.util.InsertPreloadAd$loadAd$2 */
    /* JADX INFO: compiled from: InsertPreloadAd.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/ubixnow/adtype/interstital/api/UMNInterstitalAd;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.ubixad.insertad.util.InsertPreloadAd$loadAd$2", m86453f = "InsertPreloadAd.kt", m86454i = {}, m86455l = {72}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UMNInterstitalAd>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211322(Context context, String str, Continuation<? super C211322> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211322(this.$context, this.$source, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super UMNInterstitalAd> continuation) {
            return ((C211322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, com.ubixnow.adtype.interstital.api.UMNInterstitalAd] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                int screenWidthDp = ((int) ResourceUtils.INSTANCE.getScreenWidthDp(this.$context)) - 50;
                UMNInterstitalParams uMNInterstitalParamsBuild = new UMNInterstitalParams.Builder().setSlotId(InsertPreloadAd.INSTANCE.findInsertId(this.$source)).setInterstitalHeight((screenWidthDp * 3) / 2).setInterstitalWidth(screenWidthDp).build();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Context context = this.$context;
                final String str = this.$source;
                ?? uMNInterstitalAd = new UMNInterstitalAd(context, uMNInterstitalParamsBuild, new UMNInterstitalListener() { // from class: com.tmall.campus.ad.ubixad.insertad.util.InsertPreloadAd.loadAd.2.1
                    @Override // com.ubixnow.adtype.interstital.api.UMNInterstitalListener
                    public void onAdClicked() {
                        Logger.e$default(Logger.INSTANCE, "InsertPreloadAd", "onAdClicked", null, 4, null);
                        InsertAdTracker.INSTANCE.clickAd(str, "onAdClicked");
                    }

                    @Override // com.ubixnow.adtype.interstital.api.UMNInterstitalListener
                    public void onAdDismiss() {
                        Logger.e$default(Logger.INSTANCE, "InsertPreloadAd", "onAdDismiss", null, 4, null);
                        InsertAdTracker.INSTANCE.closeAd(str, "onAdDismiss");
                    }

                    @Override // com.ubixnow.adtype.interstital.api.UMNInterstitalListener
                    public void onAdExposure() {
                        Logger.e$default(Logger.INSTANCE, "InsertPreloadAd", "onAdExposure", null, 4, null);
                        InsertAdTracker.INSTANCE.showAdSuccess(str, "onAdExposure");
                        ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, str, null, 2, null);
                    }

                    @Override // com.ubixnow.adtype.interstital.api.UMNInterstitalListener
                    public void onAdLoadSuccess(@NotNull UMNAdInfo adInfo) {
                        UMNEcpmInfo ecpmInfo;
                        String ecpm;
                        UMNEcpmInfo ecpmInfo2;
                        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                        Logger logger = Logger.INSTANCE;
                        StringBuilder sb = new StringBuilder();
                        sb.append("onAdLoadSuccess ecpm");
                        UMNInterstitalAd uMNInterstitalAd2 = objectRef.element;
                        sb.append((uMNInterstitalAd2 == null || (ecpmInfo2 = uMNInterstitalAd2.getEcpmInfo()) == null) ? null : ecpmInfo2.getEcpm());
                        Logger.e$default(logger, "InsertPreloadAd", sb.toString(), null, 4, null);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("isValid:");
                        UMNInterstitalAd uMNInterstitalAd3 = objectRef.element;
                        sb2.append(uMNInterstitalAd3 != null ? Boolean.valueOf(uMNInterstitalAd3.isValid()) : null);
                        Logger.e$default(logger, "InsertPreloadAd", sb2.toString(), null, 4, null);
                        HashMap<String, String> map = adInfo.extraMap;
                        UMNInterstitalAd uMNInterstitalAd4 = objectRef.element;
                        if (uMNInterstitalAd4 != null && (ecpmInfo = uMNInterstitalAd4.getEcpmInfo()) != null && (ecpm = ecpmInfo.getEcpm()) != null) {
                            Intrinsics.checkNotNull(map);
                            map.put("ecpm", ecpm);
                        }
                        Intrinsics.checkNotNull(map);
                        UMNInterstitalAd uMNInterstitalAd5 = objectRef.element;
                        map.put("isValid", String.valueOf(uMNInterstitalAd5 != null ? Boolean.valueOf(uMNInterstitalAd5.isValid()) : null));
                        InsertAdTracker insertAdTracker = InsertAdTracker.INSTANCE;
                        String str2 = str;
                        String string = map.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        insertAdTracker.loadAdSuccess(str2, "onAdLoadSuccess", string);
                        completableDeferredCompletableDeferred$default.complete(objectRef.element);
                    }

                    @Override // com.ubixnow.adtype.interstital.api.UMNInterstitalListener
                    public void onError(@NotNull UMNError errorInfo) {
                        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                        Logger.e$default(Logger.INSTANCE, "InsertPreloadAd", "onError:" + errorInfo.code + ' ' + errorInfo.msg + errorInfo.platFormCode + errorInfo.platFormMsg, null, 4, null);
                        InsertAdTracker insertAdTracker = InsertAdTracker.INSTANCE;
                        String str2 = str;
                        StringBuilder sb = new StringBuilder();
                        sb.append("onAdLoadError:");
                        sb.append(errorInfo);
                        insertAdTracker.loadAdFailed(str2, sb.toString());
                        completableDeferredCompletableDeferred$default.complete(null);
                    }

                    @Override // com.ubixnow.adtype.interstital.api.UMNInterstitalListener
                    public void showError(@NotNull UMNError errorInfo) {
                        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                        Logger.e$default(Logger.INSTANCE, "InsertPreloadAd", "onError:" + errorInfo.code + ' ' + errorInfo.msg + errorInfo.platFormCode + errorInfo.platFormMsg, null, 4, null);
                        InsertAdTracker insertAdTracker = InsertAdTracker.INSTANCE;
                        String str2 = str;
                        StringBuilder sb = new StringBuilder();
                        sb.append("onAdShowError:");
                        sb.append(errorInfo);
                        insertAdTracker.showAdFailed(str2, sb.toString());
                        completableDeferredCompletableDeferred$default.complete(null);
                    }
                });
                objectRef.element = uMNInterstitalAd;
                uMNInterstitalAd.loadAd();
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
    public final Object loadAd(@NotNull String str, @NotNull Context context, @NotNull Continuation<? super UMNInterstitalAd> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C211322(context, str, null), continuation);
    }

    public final String findInsertId(String programNode) {
        String programAdId = AdConfigManager.INSTANCE.getProgramAdId(programNode);
        return programAdId == null ? "0" : programAdId;
    }
}
