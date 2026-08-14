package com.tmall.campus.assistant.chat.apiservice;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.assistant.chat.bean.AIChatDetailResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jk\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00032\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0005H'¢\u0006\u0002\u0010\rJ4\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0010\u001a\u00020\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0005H'¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/apiservice/AIChatApiService;", "", "chat", "Lcom/tmall/campus/apicenter/APICall;", ChannelProtocol.SessionId, "", "localMsgId", "content", "messageType", "attachments", "retry", "", MediationConstant.KEY_EXTRA_INFO, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "getDetail", "Lcom/tmall/campus/assistant/chat/bean/AIChatDetailResponse;", "pageSize", "", "pageCursor", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface AIChatApiService {
    @API(method = "POST", value = "mtop.tmall.campus.ai.agent.assistant.chat", version = "1.0")
    @Nullable
    APICall<Object> chat(@Field(ChannelProtocol.SessionId) @Nullable String sessionId, @Field("localMsgId") @Nullable String localMsgId, @Field("content") @Nullable String content, @Field("messageType") @Nullable String messageType, @Field("attachments") @Nullable String attachments, @Field("retry") @Nullable Boolean retry, @Field(MediationConstant.KEY_EXTRA_INFO) @Nullable String extraInfo);

    @API(value = "mtop.tmall.campus.ai.agent.assistant.conversation.detail", version = "1.0")
    @Nullable
    APICall<AIChatDetailResponse> getDetail(@Field(ChannelProtocol.SessionId) @Nullable String sessionId, @Field("pageSize") int pageSize, @Field("pageCursor") @Nullable String pageCursor);
}
