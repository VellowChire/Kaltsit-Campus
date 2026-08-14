package com.tmall.campus.community.post.p1489ui;

import com.luck.picture.lib.entity.LocalMedia;
import com.tmall.campus.community.post.PostFileUtils;
import com.tmall.campus.community.post.adapter.PostFileAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$openCamera$selectResultListener$1$onResult$1 */
/* JADX INFO: compiled from: SecondHandTradePostActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.SecondHandTradePostActivity$openCamera$selectResultListener$1$onResult$1", m86453f = "SecondHandTradePostActivity.kt", m86454i = {}, m86455l = {444}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class C21862x2495a52 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<LocalMedia> $result;
    int label;
    final /* synthetic */ SecondHandTradePostActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C21862x2495a52(List<? extends LocalMedia> list, SecondHandTradePostActivity secondHandTradePostActivity, Continuation<? super C21862x2495a52> continuation) {
        super(2, continuation);
        this.$result = list;
        this.this$0 = secondHandTradePostActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new C21862x2495a52(this.$result, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((C21862x2495a52) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PostFileAdapter postFileAdapter;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$result.isEmpty()) {
                PostFileUtils postFileUtils = PostFileUtils.INSTANCE;
                SecondHandTradePostActivity secondHandTradePostActivity = this.this$0;
                String path = this.$result.get(0).getPath();
                this.label = 1;
                obj = postFileUtils.isPostFileValid(secondHandTradePostActivity, path, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue() && (postFileAdapter = this.this$0.fileAdapter) != null) {
            String path2 = this.$result.get(0).getPath();
            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
            postFileAdapter.addData(path2);
        }
        return Unit.INSTANCE;
    }
}
