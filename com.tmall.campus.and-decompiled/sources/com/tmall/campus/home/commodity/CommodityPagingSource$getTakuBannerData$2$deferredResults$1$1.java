package com.tmall.campus.home.commodity;

import com.anythink.nativead.api.NativeAd;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdProgramType;
import com.tmall.campus.p1481ad.takuad.feedad.util.TakuFeedAdUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityPagingSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/anythink/nativead/api/NativeAd;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.home.commodity.CommodityPagingSource$getTakuBannerData$2$deferredResults$1$1", m86453f = "CommodityPagingSource.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class CommodityPagingSource$getTakuBannerData$2$deferredResults$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NativeAd>, Object> {
    int label;

    public CommodityPagingSource$getTakuBannerData$2$deferredResults$1$1(Continuation<? super CommodityPagingSource$getTakuBannerData$2$deferredResults$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CommodityPagingSource$getTakuBannerData$2$deferredResults$1$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super NativeAd> continuation) {
        return ((CommodityPagingSource$getTakuBannerData$2$deferredResults$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TakuFeedAdUtils takuFeedAdUtils = TakuFeedAdUtils.INSTANCE;
            String type = AdProgramType.INLIST.getType();
            String programNode = AdConfigNode.INDEX_ITEM.getProgramNode();
            this.label = 1;
            obj = takuFeedAdUtils.loadTakuAd(type, programNode, this);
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
