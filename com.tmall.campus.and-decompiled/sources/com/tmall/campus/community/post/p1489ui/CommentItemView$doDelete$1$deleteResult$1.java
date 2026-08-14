package com.tmall.campus.community.post.p1489ui;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.community.api.CommunityApiService;
import com.tmall.campus.community.post.bean.PublicOrDeleteResult;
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

/* JADX INFO: compiled from: CommentItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/community/post/bean/PublicOrDeleteResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentItemView$doDelete$1$deleteResult$1", m86453f = "CommentItemView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class CommentItemView$doDelete$1$deleteResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PublicOrDeleteResult>, Object> {
    final /* synthetic */ long $id;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentItemView$doDelete$1$deleteResult$1(long j, Continuation<? super CommentItemView$doDelete$1$deleteResult$1> continuation) {
        super(2, continuation);
        this.$id = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CommentItemView$doDelete$1$deleteResult$1(this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PublicOrDeleteResult> continuation) {
        return ((CommentItemView$doDelete$1$deleteResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        APIResponse<PublicOrDeleteResult> aPIResponseExecute;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        APICall<PublicOrDeleteResult> aPICallDeleteComment = ((CommunityApiService) APICenter.get().create(CommunityApiService.class)).deleteComment(this.$id);
        if (aPICallDeleteComment == null || (aPIResponseExecute = aPICallDeleteComment.execute()) == null) {
            return null;
        }
        return aPIResponseExecute.body();
    }
}
