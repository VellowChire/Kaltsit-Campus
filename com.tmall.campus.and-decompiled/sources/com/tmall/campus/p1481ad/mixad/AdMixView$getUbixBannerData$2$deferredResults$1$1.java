package com.tmall.campus.p1481ad.mixad;

import com.tmall.campus.p1481ad.enums.AdProgramType;
import com.tmall.campus.p1481ad.ubixad.feedad.util.FeedAdUtils;
import com.ubixnow.adtype.nativead.api.UMNNativeAdBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdMixView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ad.mixad.AdMixView$getUbixBannerData$2$deferredResults$1$1", m86453f = "AdMixView.kt", m86454i = {}, m86455l = {105}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nAdMixView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdMixView.kt\ncom/tmall/campus/ad/mixad/AdMixView$getUbixBannerData$2$deferredResults$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1#2:264\n*E\n"})
public final class AdMixView$getUbixBannerData$2$deferredResults$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UMNNativeAdBean>, Object> {
    int label;
    final /* synthetic */ AdMixView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMixView$getUbixBannerData$2$deferredResults$1$1(AdMixView adMixView, Continuation<? super AdMixView$getUbixBannerData$2$deferredResults$1$1> continuation) {
        super(2, continuation);
        this.this$0 = adMixView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdMixView$getUbixBannerData$2$deferredResults$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super UMNNativeAdBean> continuation) {
        return ((AdMixView$getUbixBannerData$2$deferredResults$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.this$0.programNode;
            if (str == null) {
                return null;
            }
            FeedAdUtils feedAdUtils = FeedAdUtils.INSTANCE;
            String type = AdProgramType.BANNER.getType();
            this.label = 1;
            obj = FeedAdUtils.loadAd$default(feedAdUtils, type, str, null, this, 4, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (UMNNativeAdBean) obj;
    }
}
