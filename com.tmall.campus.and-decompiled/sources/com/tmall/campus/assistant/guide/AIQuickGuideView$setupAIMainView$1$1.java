package com.tmall.campus.assistant.guide;

import com.tmall.campus.assistant.guide.AIQuickGuideView;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIQuickGuideView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.assistant.guide.AIQuickGuideView$setupAIMainView$1$1", m86453f = "AIQuickGuideView.kt", m86454i = {}, m86455l = {90, 91}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class AIQuickGuideView$setupAIMainView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AIQuickGuideView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIQuickGuideView$setupAIMainView$1$1(AIQuickGuideView aIQuickGuideView, Continuation<? super AIQuickGuideView$setupAIMainView$1$1> continuation) {
        super(2, continuation);
        this.this$0 = aIQuickGuideView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AIQuickGuideView$setupAIMainView$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AIQuickGuideView$setupAIMainView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UserCenter userCenter = UserCenter.INSTANCE;
            this.label = 1;
            obj = userCenter.isLogin(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            if (this.this$0.currentMode == AIQuickGuideView.DisplayMode.DEFAULT) {
                this.this$0.switchToGuideMode();
                this.this$0.isLongPressing = true;
                if (!this.this$0.isClicked) {
                    KVPreferences.INSTANCE.put("ai_main_guide_long_clicked", Boxing.boxBoolean(true));
                }
            }
            return Unit.INSTANCE;
        }
        UserCenter userCenter2 = UserCenter.INSTANCE;
        this.label = 2;
        if (userCenter2.startLogin(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
