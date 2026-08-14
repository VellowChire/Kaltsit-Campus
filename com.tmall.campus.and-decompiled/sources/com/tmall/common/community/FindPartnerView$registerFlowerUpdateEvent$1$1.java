package com.tmall.common.community;

import com.tmall.campus.p1499ui.bean.FlowerRankInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfoEvent;
import com.tmall.campus.p1499ui.bean.PostInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FindPartnerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$registerFlowerUpdateEvent$1$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {501}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class FindPartnerView$registerFlowerUpdateEvent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FlowerRankInfoEvent $it;
    int label;
    final /* synthetic */ FindPartnerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindPartnerView$registerFlowerUpdateEvent$1$1(FindPartnerView findPartnerView, FlowerRankInfoEvent flowerRankInfoEvent, Continuation<? super FindPartnerView$registerFlowerUpdateEvent$1$1> continuation) {
        super(2, continuation);
        this.this$0 = findPartnerView;
        this.$it = flowerRankInfoEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FindPartnerView$registerFlowerUpdateEvent$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FindPartnerView$registerFlowerUpdateEvent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        FlowerRankInfo flowerRankInfo;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PostInfo postInfo = this.this$0.data;
            if (postInfo != null) {
                postInfo.setShowFlowerGuideByHuhu(false);
            }
            PostInfo postInfo2 = this.this$0.data;
            if (postInfo2 != null) {
                postInfo2.setShowFlowerGuideByLike(false);
            }
            this.this$0.processFlowerGuide();
            if (this.this$0.thisViewSendFlower) {
                this.label = 1;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            FindPartnerView findPartnerView = this.this$0;
            flowerRankInfo = this.$it.getFlowerRankInfo();
            if (flowerRankInfo != null) {
                return Unit.INSTANCE;
            }
            findPartnerView.updateFlowerList(flowerRankInfo, true);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.thisViewSendFlower = false;
        FindPartnerView findPartnerView2 = this.this$0;
        flowerRankInfo = this.$it.getFlowerRankInfo();
        if (flowerRankInfo != null) {
        }
    }
}
