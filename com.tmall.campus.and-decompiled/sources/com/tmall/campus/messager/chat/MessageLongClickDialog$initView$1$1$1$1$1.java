package com.tmall.campus.messager.chat;

import com.tmall.campus.p1494im.DingPaaS;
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

/* JADX INFO: compiled from: MessageLongClickDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.messager.chat.MessageLongClickDialog$initView$1$1$1$1$1", m86453f = "MessageLongClickDialog.kt", m86454i = {}, m86455l = {76}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class MessageLongClickDialog$initView$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: $c */
    final /* synthetic */ String f71504$c;

    /* JADX INFO: renamed from: $m */
    final /* synthetic */ String f71505$m;
    int label;
    final /* synthetic */ MessageLongClickDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageLongClickDialog$initView$1$1$1$1$1(String str, String str2, MessageLongClickDialog messageLongClickDialog, Continuation<? super MessageLongClickDialog$initView$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.f71504$c = str;
        this.f71505$m = str2;
        this.this$0 = messageLongClickDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MessageLongClickDialog$initView$1$1$1$1$1(this.f71504$c, this.f71505$m, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MessageLongClickDialog$initView$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DingPaaS dingPaaS = DingPaaS.INSTANCE;
            String str = this.f71504$c;
            String str2 = this.f71505$m;
            this.label = 1;
            if (dingPaaS.recallMessage(str, str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.dismiss();
        return Unit.INSTANCE;
    }
}
