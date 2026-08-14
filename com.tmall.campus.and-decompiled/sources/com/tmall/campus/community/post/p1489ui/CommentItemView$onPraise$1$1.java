package com.tmall.campus.community.post.p1489ui;

import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.p1499ui.bean.PostInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.CommentItemView$onPraise$1$1", m86453f = "CommentItemView.kt", m86454i = {0}, m86455l = {263}, m86456m = "invokeSuspend", m86457n = {"isPraise"}, m86458s = {"I$0"})
public final class CommentItemView$onPraise$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $commentId;
    final /* synthetic */ PostInfo.Comment $it;
    int I$0;
    int label;
    final /* synthetic */ CommentItemView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentItemView$onPraise$1$1(PostInfo.Comment comment, CommentItemView commentItemView, long j, Continuation<? super CommentItemView$onPraise$1$1> continuation) {
        super(2, continuation);
        this.$it = comment;
        this.this$0 = commentItemView;
        this.$commentId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CommentItemView$onPraise$1$1(this.$it, this.this$0, this.$commentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((CommentItemView$onPraise$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tmall.campus.community.post.PostViewModel] */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ?? r0;
        Boolean booleanStrictOrNull;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strIsPraise = this.$it.isPraise();
            ?? BooleanValue = (strIsPraise == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsPraise)) == null) ? 0 : booleanStrictOrNull.booleanValue();
            this.I$0 = BooleanValue;
            this.label = 1;
            if (this.this$0.getViewModel().praiseComment(this.$commentId, BooleanValue ^ 1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            r0 = BooleanValue;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = this.I$0;
            ResultKt.throwOnFailure(obj);
            r0 = i2;
        }
        this.this$0.updateLikeNum(r0 == 0);
        this.this$0.updateLikeStatus();
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new CommentPraiseEvent(String.valueOf(this.$commentId), r0 == 0), false, false, 4, null);
        return Unit.INSTANCE;
    }
}
