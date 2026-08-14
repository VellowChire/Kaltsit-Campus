package com.tmall.campus.assistant.session.interceptor;

import android.app.Activity;
import android.content.Context;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.tmall.campus.assistant.session.apiservice.AISessionInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AISessionInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0094@¢\u0006\u0002\u0010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/interceptor/AISessionInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "handle", "", "request", "Lcom/didi/drouter/router/Request;", "handleRoute", "(Lcom/didi/drouter/router/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public class AISessionInterceptor implements IRouterInterceptor {
    @Nullable
    public Object handleRoute(@NotNull Request request, @NotNull Continuation<? super Unit> continuation) {
        return handleRoute$suspendImpl(this, request, continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.session.interceptor.AISessionInterceptor$handle$1 */
    /* JADX INFO: compiled from: AISessionInterceptor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.session.interceptor.AISessionInterceptor$handle$1", m86453f = "AISessionInterceptor.kt", m86454i = {}, m86455l = {17}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Request $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214161(Request request, Continuation<? super C214161> continuation) {
            super(2, continuation);
            this.$request = request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AISessionInterceptor.this.new C214161(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AISessionInterceptor aISessionInterceptor = AISessionInterceptor.this;
                Request request = this.$request;
                this.label = 1;
                if (aISessionInterceptor.handleRoute(request, this) == coroutine_suspended) {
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

    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context context = request.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            request.getInterceptor().onInterrupt();
        } else {
            CoroutineExtensionsKt.launch$default(activity, (CoroutineContext) null, (CoroutineStart) null, new C214161(request, null), 3, (Object) null);
        }
    }

    public static /* synthetic */ Object handleRoute$suspendImpl(AISessionInterceptor aISessionInterceptor, Request request, Continuation<? super Unit> continuation) {
        String sessionId;
        AISessionInfo aISessionInfo = (AISessionInfo) request.getParcelable("aiSession");
        String string = request.getString("aiSessionId");
        if (aISessionInfo != null && (sessionId = aISessionInfo.getSessionId()) != null) {
            string = sessionId;
        }
        request.putExtra(ChannelProtocol.SessionId, string);
        request.getInterceptor().onContinue();
        return Unit.INSTANCE;
    }
}
