package com.tmall.campus.community;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.p1499ui.bean.CommentOnResult;
import com.tmall.campus.utils.UUIDGenerator;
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

/* JADX INFO: compiled from: PostDetailUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/ui/bean/CommentOnResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.PostDetailUtils$commentOnPostToServer$2$commentOnResult$1", m86453f = "PostDetailUtils.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class PostDetailUtils$commentOnPostToServer$2$commentOnResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CommentOnResult>, Object> {
    final /* synthetic */ String $content;
    final /* synthetic */ long $it;
    final /* synthetic */ String $mediaListStr;
    final /* synthetic */ String $mediaType;
    final /* synthetic */ String $mentionList;
    final /* synthetic */ long $parentCommentId;
    final /* synthetic */ long $refCommentId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostDetailUtils$commentOnPostToServer$2$commentOnResult$1(long j, long j2, long j3, String str, String str2, String str3, String str4, Continuation<? super PostDetailUtils$commentOnPostToServer$2$commentOnResult$1> continuation) {
        super(2, continuation);
        this.$it = j;
        this.$parentCommentId = j2;
        this.$refCommentId = j3;
        this.$content = str;
        this.$mediaType = str2;
        this.$mediaListStr = str3;
        this.$mentionList = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PostDetailUtils$commentOnPostToServer$2$commentOnResult$1(this.$it, this.$parentCommentId, this.$refCommentId, this.$content, this.$mediaType, this.$mediaListStr, this.$mentionList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super CommentOnResult> continuation) {
        return ((PostDetailUtils$commentOnPostToServer$2$commentOnResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        APIResponse<CommentOnResult> aPIResponseExecute;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            APICall<CommentOnResult> aPICallCommentOn = PostDetailUtils.INSTANCE.getCommunityApiService().commentOn(this.$it, 1, this.$parentCommentId, this.$refCommentId, this.$content, UUIDGenerator.INSTANCE.newOne(), this.$mediaType, this.$mediaListStr, this.$mentionList);
            if (aPICallCommentOn == null || (aPIResponseExecute = aPICallCommentOn.execute()) == null) {
                return null;
            }
            return aPIResponseExecute.body();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
