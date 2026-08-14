package com.tmall.campus.messager.chat;

import com.tmall.campus.messager.chat.bean.DisplayInfo;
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

/* JADX INFO: compiled from: BaseChatViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m86443d2 = {"<anonymous>", "", "T", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.messager.chat.BaseChatViewModel$updateTargetMessage$2$1", m86453f = "BaseChatViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class BaseChatViewModel$updateTargetMessage$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;

    /* JADX INFO: Incorrect field signature: TT; */
    final /* synthetic */ DisplayInfo $item;
    int label;
    final /* synthetic */ BaseChatViewModel<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/tmall/campus/messager/chat/BaseChatViewModel<TT;>;ITT;Lkotlin/coroutines/Continuation<-Lcom/tmall/campus/messager/chat/BaseChatViewModel$updateTargetMessage$2$1;>;)V */
    public BaseChatViewModel$updateTargetMessage$2$1(BaseChatViewModel baseChatViewModel, int i, DisplayInfo displayInfo, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseChatViewModel;
        this.$index = i;
        this.$item = displayInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BaseChatViewModel$updateTargetMessage$2$1(this.this$0, this.$index, this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((BaseChatViewModel$updateTargetMessage$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getAdapter().set(this.$index, this.$item);
        return Unit.INSTANCE;
    }
}
