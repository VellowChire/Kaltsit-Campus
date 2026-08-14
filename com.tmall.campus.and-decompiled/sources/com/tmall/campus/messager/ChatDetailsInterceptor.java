package com.tmall.campus.messager;

import android.app.Activity;
import android.content.Context;
import com.alibaba.dingpaas.aim.AIMConvCreateSingleConvListener;
import com.alibaba.dingpaas.aim.AIMConvGetConvListener;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.base.DPSError;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.tmall.campus.messager.session.SessionUtils;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatDetailsInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JN\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\nH\u0084@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0084@¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0094@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0004H\u0014¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/messager/ChatDetailsInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "createSession", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "targetUserId", "", "bizType", "extMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalSession", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handle", "", "request", "Lcom/didi/drouter/router/Request;", "handleRoute", "(Lcom/didi/drouter/router/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putExtras", "conversation", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nChatDetailsInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatDetailsInterceptor.kt\ncom/tmall/campus/messager/ChatDetailsInterceptor\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,133:1\n314#2,11:134\n314#2,11:145\n*S KotlinDebug\n*F\n+ 1 ChatDetailsInterceptor.kt\ncom/tmall/campus/messager/ChatDetailsInterceptor\n*L\n101#1:134,11\n117#1:145,11\n*E\n"})
public class ChatDetailsInterceptor implements IRouterInterceptor {

    /* JADX INFO: renamed from: com.tmall.campus.messager.ChatDetailsInterceptor$handleRoute$1 */
    /* JADX INFO: compiled from: ChatDetailsInterceptor.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.ChatDetailsInterceptor", m86453f = "ChatDetailsInterceptor.kt", m86454i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, m86455l = {39, 66, 66}, m86456m = "handleRoute$suspendImpl", m86457n = {"$this", "request", "$this", "request", "targetUserId", "bizType", "extensionMap", "$this", "request", "targetUserId"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
    public static final class C224831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C224831(Continuation<? super C224831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatDetailsInterceptor.handleRoute$suspendImpl(ChatDetailsInterceptor.this, null, this);
        }
    }

    @Nullable
    public Object handleRoute(@NotNull Request request, @NotNull Continuation<? super Unit> continuation) {
        return handleRoute$suspendImpl(this, request, continuation);
    }

    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!Messager.INSTANCE.isEnable()) {
            ToastUtils.showToast$default(Resource.getString(R$string.messager_disable_tooltip), 0, 2, null);
            request.getInterceptor().onInterrupt();
            return;
        }
        Context context = request.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            request.getInterceptor().onInterrupt();
        } else {
            CoroutineExtensionsKt.launch$default(activity, (CoroutineContext) null, (CoroutineStart) null, new C224821(request, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.ChatDetailsInterceptor$handle$1 */
    /* JADX INFO: compiled from: ChatDetailsInterceptor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.ChatDetailsInterceptor$handle$1", m86453f = "ChatDetailsInterceptor.kt", m86454i = {}, m86455l = {35}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Request $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224821(Request request, Continuation<? super C224821> continuation) {
            super(2, continuation);
            this.$request = request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChatDetailsInterceptor.this.new C224821(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChatDetailsInterceptor chatDetailsInterceptor = ChatDetailsInterceptor.this;
                Request request = this.$request;
                this.label = 1;
                if (chatDetailsInterceptor.handleRoute(request, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object handleRoute$suspendImpl(ChatDetailsInterceptor chatDetailsInterceptor, Request request, Continuation<? super Unit> continuation) throws UnsupportedEncodingException {
        C224831 c224831;
        HashMap<String, String> map;
        AIMConversation aIMConversation;
        int iHashCode;
        ChatDetailsInterceptor chatDetailsInterceptor2;
        String str;
        Request request2;
        String str2;
        AIMConversation aIMConversation2;
        ChatDetailsInterceptor chatDetailsInterceptor3;
        if (continuation instanceof C224831) {
            c224831 = (C224831) continuation;
            int i = c224831.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224831.label = i - Integer.MIN_VALUE;
            } else {
                c224831 = chatDetailsInterceptor.new C224831(continuation);
            }
        }
        Object objImFullLogin = c224831.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224831.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objImFullLogin);
            LoginHandler loginHandler = LoginHandler.INSTANCE;
            if (!loginHandler.isLogin()) {
                c224831.L$0 = chatDetailsInterceptor;
                c224831.L$1 = request;
                c224831.label = 1;
                objImFullLogin = loginHandler.imFullLogin(c224831);
                if (objImFullLogin == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String string = request.getString("uid");
            String string2 = request.getString("bizType");
            Serializable serializable = request.getSerializable("extension");
            map = !(serializable instanceof HashMap) ? (HashMap) serializable : null;
            Serializable serializable2 = request.getSerializable("session");
            aIMConversation = !(serializable2 instanceof AIMConversation) ? (AIMConversation) serializable2 : null;
            if (aIMConversation == null) {
                if (string == null || string.length() == 0) {
                    if (string2 != null && ((iHashCode = string2.hashCode()) == -769119170 ? string2.equals("xycomment") : iHashCode == 1723614706 ? string2.equals("xyfollow") : !(iHashCode != 2012346301 || !string2.equals("xypraise")))) {
                        request.getInterceptor().onContinue();
                        return Unit.INSTANCE;
                    }
                    MessagerTracker.INSTANCE.trackMessage(false, "targetUserId is " + string);
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                    request.getInterceptor().onInterrupt();
                    return Unit.INSTANCE;
                }
                if (request.extra.getBoolean("needDecode", true)) {
                    string = DecryptUtil.INSTANCE.decryptUserId(string);
                }
                if (string == null || string.length() == 0) {
                    MessagerTracker.INSTANCE.trackMessage(false, "targetUserId is " + string + " after decode");
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                    request.getInterceptor().onInterrupt();
                    return Unit.INSTANCE;
                }
                c224831.L$0 = chatDetailsInterceptor;
                c224831.L$1 = request;
                c224831.L$2 = string;
                c224831.L$3 = string2;
                c224831.L$4 = map;
                c224831.label = 2;
                Object localSession = chatDetailsInterceptor.getLocalSession(string, c224831);
                if (localSession == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatDetailsInterceptor2 = chatDetailsInterceptor;
                str = string;
                objImFullLogin = localSession;
                request2 = request;
                str2 = string2;
                aIMConversation2 = (AIMConversation) objImFullLogin;
                if (aIMConversation2 != null) {
                }
            }
            chatDetailsInterceptor.putExtras(request, aIMConversation);
            if (!SessionExtensionsKt.isService(aIMConversation)) {
            }
            request.getInterceptor().onContinue();
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            request = (Request) c224831.L$1;
            chatDetailsInterceptor = (ChatDetailsInterceptor) c224831.L$0;
            ResultKt.throwOnFailure(objImFullLogin);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c224831.L$2;
                request = (Request) c224831.L$1;
                chatDetailsInterceptor3 = (ChatDetailsInterceptor) c224831.L$0;
                ResultKt.throwOnFailure(objImFullLogin);
                aIMConversation = (AIMConversation) objImFullLogin;
                if (aIMConversation == null) {
                    MessagerTracker.INSTANCE.trackMessage(false, "conversation is null after create " + str);
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                    request.getInterceptor().onInterrupt();
                    return Unit.INSTANCE;
                }
                chatDetailsInterceptor = chatDetailsInterceptor3;
                chatDetailsInterceptor.putExtras(request, aIMConversation);
                if (!SessionExtensionsKt.isService(aIMConversation) && !Intrinsics.areEqual(request.getUri().getPath(), "/chat/customerServiceDetails")) {
                    ((Request) Request.build(request.getUri().buildUpon().path("/chat/customerServiceDetails").build().toString()).putExtras(request.extra)).start(request.getContext());
                    request.getInterceptor().onInterrupt();
                    return Unit.INSTANCE;
                }
                request.getInterceptor().onContinue();
                return Unit.INSTANCE;
            }
            HashMap<String, String> map2 = (HashMap) c224831.L$4;
            str2 = (String) c224831.L$3;
            String str3 = (String) c224831.L$2;
            request2 = (Request) c224831.L$1;
            ChatDetailsInterceptor chatDetailsInterceptor4 = (ChatDetailsInterceptor) c224831.L$0;
            ResultKt.throwOnFailure(objImFullLogin);
            map = map2;
            str = str3;
            chatDetailsInterceptor2 = chatDetailsInterceptor4;
            aIMConversation2 = (AIMConversation) objImFullLogin;
            if (aIMConversation2 != null) {
                c224831.L$0 = chatDetailsInterceptor2;
                c224831.L$1 = request2;
                c224831.L$2 = str;
                c224831.L$3 = null;
                c224831.L$4 = null;
                c224831.label = 3;
                objImFullLogin = chatDetailsInterceptor2.createSession(str, str2, map, c224831);
                if (objImFullLogin == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatDetailsInterceptor3 = chatDetailsInterceptor2;
                request = request2;
                aIMConversation = (AIMConversation) objImFullLogin;
                if (aIMConversation == null) {
                }
            } else {
                aIMConversation = aIMConversation2;
                chatDetailsInterceptor3 = chatDetailsInterceptor2;
                request = request2;
                if (aIMConversation == null) {
                }
            }
        }
        if (!((Boolean) objImFullLogin).booleanValue()) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
            request.getInterceptor().onInterrupt();
            return Unit.INSTANCE;
        }
        String string3 = request.getString("uid");
        String string22 = request.getString("bizType");
        Serializable serializable3 = request.getSerializable("extension");
        if (!(serializable3 instanceof HashMap)) {
        }
        Serializable serializable22 = request.getSerializable("session");
        if (!(serializable22 instanceof AIMConversation)) {
        }
        if (aIMConversation == null) {
        }
        chatDetailsInterceptor.putExtras(request, aIMConversation);
        if (!SessionExtensionsKt.isService(aIMConversation)) {
        }
        request.getInterceptor().onContinue();
        return Unit.INSTANCE;
    }

    public void putExtras(@NotNull Request request, @NotNull AIMConversation conversation) {
        ExtUserInfo otherInfo;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (SessionExtensionsKt.isService(conversation)) {
            otherInfo = SessionUtils.INSTANCE.getShopInfo(conversation);
        } else {
            otherInfo = SessionUtils.INSTANCE.getOtherInfo(conversation);
        }
        ((Request) ((Request) ((Request) request.putExtra("draft", conversation.draft)).putExtra("other", otherInfo)).putExtra("self", SessionUtils.INSTANCE.getSelfInfo(conversation))).putExtra("session", conversation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object createSession$default(ChatDetailsInterceptor chatDetailsInterceptor, String str, String str2, HashMap map, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSession");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        return chatDetailsInterceptor.createSession(str, str2, map, continuation);
    }

    @Nullable
    public final Object createSession(@NotNull String str, @Nullable String str2, @Nullable HashMap<String, String> map, @NotNull Continuation<? super AIMConversation> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        DingPaaS.INSTANCE.createSingleSession(str, str2, map, new AIMConvCreateSingleConvListener() { // from class: com.tmall.campus.messager.ChatDetailsInterceptor$createSession$2$1
            @Override // com.alibaba.dingpaas.aim.AIMConvCreateSingleConvListener
            public void onSuccess(@Nullable AIMConversation conversation) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, conversation, null, 2, null);
            }

            @Override // com.alibaba.dingpaas.aim.AIMConvCreateSingleConvListener
            public void onFailure(@Nullable DPSError error) {
                String str3 = error != null ? error.reason : null;
                if (str3 != null) {
                    if (str3.length() <= 0) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        ToastUtils.showToast$default(str3, 0, 2, null);
                    }
                }
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object getLocalSession(@NotNull String str, @NotNull Continuation<? super AIMConversation> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        DingPaaS.INSTANCE.getSingleSession(str, new AIMConvGetConvListener() { // from class: com.tmall.campus.messager.ChatDetailsInterceptor$getLocalSession$2$1
            @Override // com.alibaba.dingpaas.aim.AIMConvGetConvListener
            public void onSuccess(@Nullable ArrayList<AIMConversation> list) {
                if (list == null || list.isEmpty()) {
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
                } else {
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, list.get(0), null, 2, null);
                }
            }

            @Override // com.alibaba.dingpaas.aim.AIMConvGetConvListener
            public void onFailure(@Nullable DPSError error) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
