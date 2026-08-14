package com.tmall.campus.community.post.adapter;

import android.widget.FrameLayout;
import com.tmall.campus.community.post.adapter.PostFileAdapter;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostFileAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.adapter.PostFileAdapter$ViewHolder$bindView$1", m86453f = "PostFileAdapter.kt", m86454i = {}, m86455l = {87}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class PostFileAdapter$ViewHolder$bindView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ PostFileAdapter this$0;
    final /* synthetic */ PostFileAdapter.ViewHolder this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostFileAdapter$ViewHolder$bindView$1(PostFileAdapter postFileAdapter, int i, PostFileAdapter.ViewHolder viewHolder, Continuation<? super PostFileAdapter$ViewHolder$bindView$1> continuation) {
        super(2, continuation);
        this.this$0 = postFileAdapter;
        this.$position = i;
        this.this$1 = viewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PostFileAdapter$ViewHolder$bindView$1(this.this$0, this.$position, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PostFileAdapter$ViewHolder$bindView$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.this$0.getData().get(this.$position);
            if (this.this$0.lastItemCount != this.this$0.getItemCount()) {
                Function1<Integer, Unit> onFileSizeChanged = this.this$0.getOnFileSizeChanged();
                if (onFileSizeChanged != null) {
                    onFileSizeChanged.invoke(Boxing.boxInt(this.this$0.getItemCount()));
                }
                PostFileAdapter postFileAdapter = this.this$0;
                postFileAdapter.lastItemCount = postFileAdapter.getItemCount();
            }
            PostFileAdapter.ViewHolder viewHolder = this.this$1;
            this.label = 1;
            obj = viewHolder.showFile(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final String str2 = (String) obj;
        FrameLayout frameLayout = this.this$1.flDelete;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "access$getFlDelete$p(...)");
        final PostFileAdapter postFileAdapter2 = this.this$0;
        final int i2 = this.$position;
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostFileAdapter$ViewHolder$bindView$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                postFileAdapter2.getData().remove(i2);
                postFileAdapter2.getFileNameSet().remove(str2);
                Function1<Integer, Unit> onFileSizeChanged2 = postFileAdapter2.getOnFileSizeChanged();
                if (onFileSizeChanged2 != null) {
                    onFileSizeChanged2.invoke(Integer.valueOf(postFileAdapter2.getItemCount()));
                }
                if (postFileAdapter2.getItemCount() == 0) {
                    postFileAdapter2.lastItemCount = 0;
                }
                postFileAdapter2.notifyItemRemoved(i2);
                postFileAdapter2.notifyDataSetChanged();
            }
        });
        return Unit.INSTANCE;
    }
}
