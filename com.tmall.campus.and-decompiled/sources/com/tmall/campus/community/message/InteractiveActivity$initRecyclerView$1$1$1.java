package com.tmall.campus.community.message;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.message.bean.InteractiveListInfo;
import com.tmall.campus.community.message.bean.ReceiveCommentInfo;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InteractiveActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.message.InteractiveActivity$initRecyclerView$1$1$1", m86453f = "InteractiveActivity.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE}, m86456m = "invokeSuspend", m86457n = {"receiveCommentInfo", "isPraise"}, m86458s = {"L$0", "I$0"})
public final class InteractiveActivity$initRecyclerView$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ InteractiveListInfo $item;
    final /* synthetic */ TextView $view;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ InteractiveActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractiveActivity$initRecyclerView$1$1$1(InteractiveListInfo interactiveListInfo, InteractiveActivity interactiveActivity, TextView textView, Continuation<? super InteractiveActivity$initRecyclerView$1$1$1> continuation) {
        super(2, continuation);
        this.$item = interactiveListInfo;
        this.this$0 = interactiveActivity;
        this.$view = textView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new InteractiveActivity$initRecyclerView$1$1$1(this.$item, this.this$0, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((InteractiveActivity$initRecyclerView$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.tmall.campus.community.message.InteractiveViewModel] */
    /* JADX WARN: Type inference failed for: r7v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ReceiveCommentInfo receiveComment;
        String id;
        Long longOrNull;
        ?? r0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            receiveComment = this.$item.getOriginComment().getReceiveComment();
            if (receiveComment == null || (id = receiveComment.getId()) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(id)) == null) {
                return Unit.INSTANCE;
            }
            long jLongValue = longOrNull.longValue();
            Boolean boolIsPraise = receiveComment.isPraise();
            ?? BooleanValue = boolIsPraise != null ? boolIsPraise.booleanValue() : 0;
            this.L$0 = receiveComment;
            this.I$0 = BooleanValue;
            this.label = 1;
            if (this.this$0.getViewModel().praiseComment(jLongValue, BooleanValue ^ 1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            r0 = BooleanValue;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = this.I$0;
            receiveComment = (ReceiveCommentInfo) this.L$0;
            ResultKt.throwOnFailure(obj);
            r0 = i2;
        }
        receiveComment.setPraise(Boxing.boxBoolean(r0 == 0));
        this.$item.setPraise(Boxing.boxBoolean(r0 == 0));
        if (r0 == 0) {
            TextView textView = this.$view;
            Resource resource = Resource.INSTANCE;
            textView.setTextColor(resource.getColor(R$color.comment_praised));
            this.$view.setCompoundDrawablesWithIntrinsicBounds(resource.getDrawable(R$drawable.ic_liked), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            TextView textView2 = this.$view;
            Resource resource2 = Resource.INSTANCE;
            textView2.setTextColor(resource2.getColor(R$color.comment_no_praise));
            this.$view.setCompoundDrawablesWithIntrinsicBounds(resource2.getDrawable(com.tmall.campus.community.R$drawable.ic_comment_like), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        return Unit.INSTANCE;
    }
}
