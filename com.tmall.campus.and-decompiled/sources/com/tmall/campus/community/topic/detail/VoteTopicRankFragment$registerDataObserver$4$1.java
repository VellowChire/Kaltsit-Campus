package com.tmall.campus.community.topic.detail;

import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.topic.adapter.VoteTopicRankAdapter;
import com.tmall.campus.community.topic.bean.VoteRankItem;
import com.tmall.campus.community.topic.bean.VoteRankResponse;
import com.tmall.campus.community.topic.bean.VoteRankUser;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteTopicRankFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.topic.detail.VoteTopicRankFragment$registerDataObserver$4$1", m86453f = "VoteTopicRankFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class VoteTopicRankFragment$registerDataObserver$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VoteTopicRankFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteTopicRankFragment$registerDataObserver$4$1(VoteTopicRankFragment voteTopicRankFragment, Continuation<? super VoteTopicRankFragment$registerDataObserver$4$1> continuation) {
        super(2, continuation);
        this.this$0 = voteTopicRankFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VoteTopicRankFragment$registerDataObserver$4$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((VoteTopicRankFragment$registerDataObserver$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        VoteRankUser user;
        VoteRankUser user2;
        VoteRankResponse data;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.lastClickedPosition >= 0) {
                VoteTopicRankAdapter voteTopicRankAdapter = this.this$0.rankAdapter;
                if (voteTopicRankAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
                    voteTopicRankAdapter = null;
                }
                voteTopicRankAdapter.updateVoteCount(this.this$0.lastClickedPosition);
                VoteTopicRankAdapter voteTopicRankAdapter2 = this.this$0.rankAdapter;
                if (voteTopicRankAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rankAdapter");
                    voteTopicRankAdapter2 = null;
                }
                VoteRankItem item = voteTopicRankAdapter2.getItem(this.this$0.lastClickedPosition);
                BaseResponse<VoteRankResponse> value = this.this$0.getViewModel().getTopicRankData().getValue();
                VoteRankItem myRank = (value == null || (data = value.getData()) == null) ? null : data.getMyRank();
                if (Intrinsics.areEqual((myRank == null || (user2 = myRank.getUser()) == null) ? null : user2.getId(), (item == null || (user = item.getUser()) == null) ? null : user.getId()) && myRank != null) {
                    VoteTopicRankFragment voteTopicRankFragment = this.this$0;
                    Integer voteNum = myRank.getVoteNum();
                    myRank.setVoteNum(Boxing.boxInt((voteNum != null ? voteNum.intValue() : 0) + 1));
                    BaseResponse<VoteRankResponse> value2 = voteTopicRankFragment.getViewModel().getTopicRankData().getValue();
                    voteTopicRankFragment.updateBottomUserRank(value2 != null ? value2.getData() : null);
                }
                this.this$0.lastClickedPosition = -1;
                ToastUtils.showToast$default(Resource.getString(R$string.vote_success), 0, 2, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
