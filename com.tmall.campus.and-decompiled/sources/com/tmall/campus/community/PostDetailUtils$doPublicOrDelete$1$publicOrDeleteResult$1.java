package com.tmall.campus.community;

import com.tmall.campus.apicenter.APICall;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostDetailUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/community/post/bean/PublicOrDeleteResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.PostDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1", m86453f = "PostDetailUtils.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nPostDetailUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailUtils.kt\ncom/tmall/campus/community/PostDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n1#2:224\n*E\n"})
public final class PostDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PublicOrDeleteResult>, Object> {
    final /* synthetic */ boolean $isDelete;
    final /* synthetic */ long $postId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1(boolean z, long j, Continuation<? super PostDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1> continuation) {
        super(2, continuation);
        this.$isDelete = z;
        this.$postId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PostDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1(this.$isDelete, this.$postId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PublicOrDeleteResult> continuation) {
        return ((PostDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        APIResponse<PublicOrDeleteResult> aPIResponseExecute;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CommunityApiService communityApiService = PostDetailUtils.INSTANCE.getCommunityApiService();
            if (communityApiService != null) {
                boolean z = this.$isDelete;
                long j = this.$postId;
                APICall<PublicOrDeleteResult> aPICallDeletePost = z ? communityApiService.deletePost(j) : communityApiService.makePostPublic(j);
                if (aPICallDeletePost != null && (aPIResponseExecute = aPICallDeletePost.execute()) != null) {
                    return aPIResponseExecute.body();
                }
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
