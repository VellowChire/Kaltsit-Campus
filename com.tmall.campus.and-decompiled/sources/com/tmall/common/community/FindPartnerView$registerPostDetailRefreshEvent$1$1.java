package com.tmall.common.community;

import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.widget.community.PostDetailRefreshEvent;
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

/* JADX INFO: compiled from: FindPartnerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$registerPostDetailRefreshEvent$1$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class FindPartnerView$registerPostDetailRefreshEvent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PostDetailRefreshEvent $it;
    int label;
    final /* synthetic */ FindPartnerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindPartnerView$registerPostDetailRefreshEvent$1$1(PostDetailRefreshEvent postDetailRefreshEvent, FindPartnerView findPartnerView, Continuation<? super FindPartnerView$registerPostDetailRefreshEvent$1$1> continuation) {
        super(2, continuation);
        this.$it = postDetailRefreshEvent;
        this.this$0 = findPartnerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FindPartnerView$registerPostDetailRefreshEvent$1$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FindPartnerView$registerPostDetailRefreshEvent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PostInfo postInfo = this.$it.getPostInfo();
        String strIsRealTop = this.$it.getPostInfo().isRealTop();
        String strIsTop = null;
        if (strIsRealTop == null) {
            PostInfo postInfo2 = this.this$0.data;
            strIsRealTop = postInfo2 != null ? postInfo2.isRealTop() : null;
        }
        postInfo.setRealTop(strIsRealTop);
        PostInfo postInfo3 = this.$it.getPostInfo();
        String strIsTop2 = this.$it.getPostInfo().isTop();
        if (strIsTop2 == null) {
            PostInfo postInfo4 = this.this$0.data;
            if (postInfo4 != null) {
                strIsTop = postInfo4.isTop();
            }
        } else {
            strIsTop = strIsTop2;
        }
        postInfo3.setTop(strIsTop);
        PostInfo postInfo5 = this.$it.getPostInfo();
        PostInfo postInfo6 = this.this$0.data;
        boolean z = false;
        if (postInfo6 != null && postInfo6.isRetract()) {
            z = true;
        }
        postInfo5.setRetract(z);
        this.this$0.data = this.$it.getPostInfo();
        this.this$0.updateViewData(this.$it.getPostInfo());
        return Unit.INSTANCE;
    }
}
