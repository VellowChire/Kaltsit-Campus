package com.tmall.campus.community.community.p1487ui;

import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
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

/* JADX INFO: compiled from: CommunityViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.CommunityViewModel$loadFirstPagePost$responseD$1", m86453f = "CommunityViewModel.kt", m86454i = {}, m86455l = {185}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class CommunityViewModel$loadFirstPagePost$responseD$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<FindPartnerResourceCode>>, Object> {
    final /* synthetic */ Long $cityCode;
    final /* synthetic */ int $tabType;
    int label;
    final /* synthetic */ CommunityViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityViewModel$loadFirstPagePost$responseD$1(CommunityViewModel communityViewModel, Long l, int i, Continuation<? super CommunityViewModel$loadFirstPagePost$responseD$1> continuation) {
        super(2, continuation);
        this.this$0 = communityViewModel;
        this.$cityCode = l;
        this.$tabType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CommunityViewModel$loadFirstPagePost$responseD$1(this.this$0, this.$cityCode, this.$tabType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<FindPartnerResourceCode>> continuation) {
        return ((CommunityViewModel$loadFirstPagePost$responseD$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.curPageExtra = "";
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            Long l = this.$cityCode;
            int i2 = this.$tabType;
            String str = this.this$0.curPageExtra;
            this.label = 1;
            obj = communityRepository.getCommunityPage(null, l, 1, 10, i2, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? "" : str, this);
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
