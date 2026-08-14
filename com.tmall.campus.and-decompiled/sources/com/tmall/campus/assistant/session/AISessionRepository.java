package com.tmall.campus.assistant.session;

import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.assistant.session.apiservice.AISessionApiService;
import com.tmall.campus.assistant.session.apiservice.AISessionCreateResponse;
import com.tmall.campus.assistant.session.bean.AIChatConversationResponse;
import com.tmall.campus.assistant.session.bean.SessionDeleteResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AISessionRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010\u0006J(\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\fJ \u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\u000f¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/AISessionRepository;", "", "()V", "clearSession", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/assistant/session/bean/SessionDeleteResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSession", "Lcom/tmall/campus/assistant/session/apiservice/AISessionCreateResponse;", "initialTopic", "", "extend", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSession", ChannelProtocol.SessionId, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConversationList", "Lcom/tmall/campus/assistant/session/bean/AIChatConversationResponse;", "pageCursor", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AISessionRepository {

    @NotNull
    public static final AISessionRepository INSTANCE = new AISessionRepository();

    /* JADX INFO: renamed from: com.tmall.campus.assistant.session.AISessionRepository$createSession$2 */
    /* JADX INFO: compiled from: AISessionRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/assistant/session/apiservice/AISessionCreateResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.session.AISessionRepository$createSession$2", m86453f = "AISessionRepository.kt", m86454i = {}, m86455l = {19}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AISessionCreateResponse>, Object> {
        final /* synthetic */ String $extend;
        final /* synthetic */ String $initialTopic;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214012(String str, String str2, Continuation<? super C214012> continuation) {
            super(2, continuation);
            this.$initialTopic = str;
            this.$extend = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214012(this.$initialTopic, this.$extend, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super AISessionCreateResponse> continuation) {
            return ((C214012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                APICall<AISessionCreateResponse> aPICallCreateSession = ((AISessionApiService) APICenter.get().create(AISessionApiService.class)).createSession(this.$initialTopic, this.$extend);
                if (aPICallCreateSession != null) {
                    this.label = 1;
                    obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallCreateSession, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null) {
                return (AISessionCreateResponse) baseResponse.getData();
            }
            return null;
        }
    }

    @Nullable
    public final Object createSession(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super AISessionCreateResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C214012(str, str2, null), continuation);
    }

    @Nullable
    public final Object getConversationList(@Nullable String str, @NotNull Continuation<? super BaseResponse<AIChatConversationResponse>> continuation) {
        Object objCreate = APICenter.get().create(AISessionApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        APICall list$default = AISessionApiService.DefaultImpls.getList$default((AISessionApiService) objCreate, 0, str, 1, null);
        if (list$default == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(list$default, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object deleteSession(@NotNull String str, @NotNull Continuation<? super BaseResponse<SessionDeleteResponse>> continuation) {
        APICall<SessionDeleteResponse> aPICallDeleteSession = ((AISessionApiService) APICenter.get().create(AISessionApiService.class)).deleteSession(str);
        if (aPICallDeleteSession == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallDeleteSession, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object clearSession(@NotNull Continuation<? super BaseResponse<SessionDeleteResponse>> continuation) {
        APICall<SessionDeleteResponse> aPICallClearSession = ((AISessionApiService) APICenter.get().create(AISessionApiService.class)).clearSession();
        if (aPICallClearSession == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallClearSession, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
