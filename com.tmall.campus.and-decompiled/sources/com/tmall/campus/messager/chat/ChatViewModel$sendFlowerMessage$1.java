package com.tmall.campus.messager.chat;

import androidx.fragment.app.FragmentManager;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$sendFlowerMessage$1", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {154, 155}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
final class ChatViewModel$sendFlowerMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $count;
    final /* synthetic */ FragmentManager $fragmentManager;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatViewModel$sendFlowerMessage$1(int i, ChatViewModel chatViewModel, FragmentManager fragmentManager, Continuation<? super ChatViewModel$sendFlowerMessage$1> continuation) {
        super(2, continuation);
        this.$count = i;
        this.this$0 = chatViewModel;
        this.$fragmentManager = fragmentManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChatViewModel$sendFlowerMessage$1(this.$count, this.this$0, this.$fragmentManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ChatViewModel$sendFlowerMessage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                String string = new JSONObject((Map<?, ?>) MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to(MUSMonitor.MODULE_MEASURE_KEY_COUNT, Boxing.boxInt(this.$count)))).toString();
                Intrinsics.checkNotNull(string);
                MessageSender messageSender = MessageSender.INSTANCE;
                AIMConversation conv = this.this$0.getConv();
                if (conv == null) {
                    return Unit.INSTANCE;
                }
                FragmentManager fragmentManager = this.$fragmentManager;
                this.label = 1;
                obj = messageSender.sendCustomTextMessage(401, conv, string, fragmentManager, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception unused) {
                return Unit.INSTANCE;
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
        MessageSendResult messageSendResult = (MessageSendResult) obj;
        AIMMessage message = messageSendResult.getMessage();
        ErrorMessageInfo errorMessageInfo = messageSendResult.getErrorMessageInfo();
        ChatViewModel chatViewModel = this.this$0;
        this.label = 2;
        if (chatViewModel.onSend(message, errorMessageInfo, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
