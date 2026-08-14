package com.tmall.campus.assistant.chat;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.assistant.chat.apiservice.AIChatApiService;
import com.tmall.campus.assistant.chat.bean.AIChatDetailResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/AIChatRepository;", "", "()V", "aiChatApiService", "Lcom/tmall/campus/assistant/chat/apiservice/AIChatApiService;", "getAiChatApiService", "()Lcom/tmall/campus/assistant/chat/apiservice/AIChatApiService;", "getDetail", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/assistant/chat/bean/AIChatDetailResponse;", "conversationId", "", "pageSize", "", "pageCursor", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AIChatRepository {

    @NotNull
    public static final AIChatRepository INSTANCE = new AIChatRepository();

    @NotNull
    public static final AIChatApiService aiChatApiService;

    static {
        Object objCreate = APICenter.get().create(AIChatApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        aiChatApiService = (AIChatApiService) objCreate;
    }

    @NotNull
    public final AIChatApiService getAiChatApiService() {
        return aiChatApiService;
    }

    @Nullable
    public final Object getDetail(@NotNull String str, int i, @Nullable String str2, @NotNull Continuation<? super BaseResponse<AIChatDetailResponse>> continuation) {
        APICall<AIChatDetailResponse> detail = aiChatApiService.getDetail(str, i, str2);
        if (detail == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(detail, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }
}
