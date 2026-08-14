package com.tmall.campus.community.post.manager;

import com.tmall.campus.community.post.PostViewModel;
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

/* JADX INFO: compiled from: VoteManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.manager.VoteManager$postVote$1$1$userCallback$1$callback$1", m86453f = "VoteManager.kt", m86454i = {}, m86455l = {73}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class VoteManager$postVote$1$1$userCallback$1$callback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $postId;
    final /* synthetic */ String $voteId;
    final /* synthetic */ String $voteOptionId;
    int label;
    final /* synthetic */ VoteManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteManager$postVote$1$1$userCallback$1$callback$1(VoteManager voteManager, String str, String str2, String str3, Continuation<? super VoteManager$postVote$1$1$userCallback$1$callback$1> continuation) {
        super(2, continuation);
        this.this$0 = voteManager;
        this.$postId = str;
        this.$voteId = str2;
        this.$voteOptionId = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VoteManager$postVote$1$1$userCallback$1$callback$1(this.this$0, this.$postId, this.$voteId, this.$voteOptionId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((VoteManager$postVote$1$1$userCallback$1$callback$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PostViewModel viewModel = this.this$0.getViewModel();
            String str = this.$postId;
            String str2 = this.$voteId;
            String str3 = this.$voteOptionId;
            this.label = 1;
            if (viewModel.postVote(str, str2, str3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
