package com.tmall.campus.community.message;

import com.alibaba.dingpaas.aim.AIMConversation;
import com.didi.drouter.router.Request;
import com.tmall.campus.messager.ChatDetailsInterceptor;
import com.tmall.campus.messager.LoginHandler;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MessageDetailsInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0094@¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0014¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/message/MessageDetailsInterceptor;", "Lcom/tmall/campus/messager/ChatDetailsInterceptor;", "()V", "handleRoute", "", "request", "Lcom/didi/drouter/router/Request;", "(Lcom/didi/drouter/router/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putExtras", "conversation", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MessageDetailsInterceptor extends ChatDetailsInterceptor {

    /* JADX INFO: renamed from: com.tmall.campus.community.message.MessageDetailsInterceptor$handleRoute$1 */
    /* JADX INFO: compiled from: MessageDetailsInterceptor.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.message.MessageDetailsInterceptor", m86453f = "MessageDetailsInterceptor.kt", m86454i = {0, 0, 1, 1, 1, 2, 2}, m86455l = {23, 41, 41}, m86456m = "handleRoute", m86457n = {"this", "request", "this", "request", "targetUserId", "this", "request"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class C216841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C216841(Continuation<? super C216841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageDetailsInterceptor.this.handleRoute(null, this);
        }
    }

    @Override // com.tmall.campus.messager.ChatDetailsInterceptor
    public void putExtras(@NotNull Request request, @NotNull AIMConversation conversation) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        request.putExtra("session", conversation);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.tmall.campus.messager.ChatDetailsInterceptor
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object handleRoute(@NotNull Request request, @NotNull Continuation<? super Unit> continuation) throws UnsupportedEncodingException {
        C216841 c216841;
        MessageDetailsInterceptor messageDetailsInterceptor;
        AIMConversation aIMConversation;
        MessageDetailsInterceptor messageDetailsInterceptor2;
        String str;
        AIMConversation aIMConversation2;
        MessageDetailsInterceptor messageDetailsInterceptor3;
        if (continuation instanceof C216841) {
            c216841 = (C216841) continuation;
            int i = c216841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c216841.label = i - Integer.MIN_VALUE;
            } else {
                c216841 = new C216841(continuation);
            }
        }
        C216841 c2168412 = c216841;
        Object objImFullLogin = c2168412.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2168412.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objImFullLogin);
            LoginHandler loginHandler = LoginHandler.INSTANCE;
            if (loginHandler.isLogin()) {
                messageDetailsInterceptor = this;
                String string = request.getString("uid");
                Serializable serializable = request.getSerializable("session");
                aIMConversation = !(serializable instanceof AIMConversation) ? (AIMConversation) serializable : null;
                if (aIMConversation == null) {
                    if (string == null || string.length() == 0) {
                        request.getInterceptor().onContinue();
                        return Unit.INSTANCE;
                    }
                    if (request.extra.getBoolean("needDecode", true)) {
                        string = DecryptUtil.INSTANCE.decryptUserId(string);
                    }
                    if (string == null || string.length() == 0) {
                        ToastUtils.showToast$default(Resource.getString(R$string.common_server_error_toast), 0, 2, null);
                        request.getInterceptor().onInterrupt();
                        return Unit.INSTANCE;
                    }
                    c2168412.L$0 = messageDetailsInterceptor;
                    c2168412.L$1 = request;
                    c2168412.L$2 = string;
                    c2168412.label = 2;
                    Object localSession = messageDetailsInterceptor.getLocalSession(string, c2168412);
                    if (localSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    messageDetailsInterceptor2 = messageDetailsInterceptor;
                    str = string;
                    objImFullLogin = localSession;
                    aIMConversation2 = (AIMConversation) objImFullLogin;
                    if (aIMConversation2 == null) {
                    }
                }
                messageDetailsInterceptor.putExtras(request, aIMConversation);
                request.getInterceptor().onContinue();
                return Unit.INSTANCE;
            }
            c2168412.L$0 = this;
            c2168412.L$1 = request;
            c2168412.label = 1;
            objImFullLogin = loginHandler.imFullLogin(c2168412);
            if (objImFullLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            messageDetailsInterceptor = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    request = (Request) c2168412.L$1;
                    messageDetailsInterceptor3 = (MessageDetailsInterceptor) c2168412.L$0;
                    ResultKt.throwOnFailure(objImFullLogin);
                    aIMConversation = (AIMConversation) objImFullLogin;
                    messageDetailsInterceptor = messageDetailsInterceptor3;
                    if (aIMConversation == null) {
                        ToastUtils.showToast$default(Resource.getString(R$string.common_server_error_toast), 0, 2, null);
                        request.getInterceptor().onInterrupt();
                        return Unit.INSTANCE;
                    }
                    messageDetailsInterceptor.putExtras(request, aIMConversation);
                    request.getInterceptor().onContinue();
                    return Unit.INSTANCE;
                }
                String str2 = (String) c2168412.L$2;
                Request request2 = (Request) c2168412.L$1;
                MessageDetailsInterceptor messageDetailsInterceptor4 = (MessageDetailsInterceptor) c2168412.L$0;
                ResultKt.throwOnFailure(objImFullLogin);
                messageDetailsInterceptor2 = messageDetailsInterceptor4;
                str = str2;
                request = request2;
                aIMConversation2 = (AIMConversation) objImFullLogin;
                if (aIMConversation2 == null) {
                    aIMConversation = aIMConversation2;
                    messageDetailsInterceptor = messageDetailsInterceptor2;
                    if (aIMConversation == null) {
                    }
                    messageDetailsInterceptor.putExtras(request, aIMConversation);
                    request.getInterceptor().onContinue();
                    return Unit.INSTANCE;
                }
                c2168412.L$0 = messageDetailsInterceptor2;
                c2168412.L$1 = request;
                c2168412.L$2 = null;
                c2168412.label = 3;
                objImFullLogin = ChatDetailsInterceptor.createSession$default(messageDetailsInterceptor2, str, null, null, c2168412, 6, null);
                if (objImFullLogin == coroutine_suspended) {
                    return coroutine_suspended;
                }
                messageDetailsInterceptor3 = messageDetailsInterceptor2;
                aIMConversation = (AIMConversation) objImFullLogin;
                messageDetailsInterceptor = messageDetailsInterceptor3;
                if (aIMConversation == null) {
                }
                messageDetailsInterceptor.putExtras(request, aIMConversation);
                request.getInterceptor().onContinue();
                return Unit.INSTANCE;
            }
            request = (Request) c2168412.L$1;
            messageDetailsInterceptor = (MessageDetailsInterceptor) c2168412.L$0;
            ResultKt.throwOnFailure(objImFullLogin);
        }
        if (!((Boolean) objImFullLogin).booleanValue()) {
            ToastUtils.showToast$default(Resource.getString(R$string.common_server_error_toast), 0, 2, null);
            request.getInterceptor().onInterrupt();
            return Unit.INSTANCE;
        }
        String string2 = request.getString("uid");
        Serializable serializable2 = request.getSerializable("session");
        if (!(serializable2 instanceof AIMConversation)) {
        }
        if (aIMConversation == null) {
        }
        messageDetailsInterceptor.putExtras(request, aIMConversation);
        request.getInterceptor().onContinue();
        return Unit.INSTANCE;
    }
}
