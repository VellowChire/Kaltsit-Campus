package com.tmall.campus.assistant.session.apiservice;

import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.assistant.session.bean.AIChatConversationResponse;
import com.tmall.campus.assistant.session.bean.SessionDeleteResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AISessionApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H'J*\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00032\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bH'J\u001c\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u000b\u001a\u00020\bH'J(\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00032\b\b\u0003\u0010\u000e\u001a\u00020\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\bH'¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/apiservice/AISessionApiService;", "", "clearSession", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/assistant/session/bean/SessionDeleteResponse;", "createSession", "Lcom/tmall/campus/assistant/session/apiservice/AISessionCreateResponse;", "initialTopic", "", "extend", "deleteSession", ChannelProtocol.SessionId, "getList", "Lcom/tmall/campus/assistant/session/bean/AIChatConversationResponse;", "pageSize", "", "pageCursor", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface AISessionApiService {
    @API(value = "mtop.tmall.campus.ai.agent.assistant.conversation.delete.all", version = "1.0")
    @Nullable
    APICall<SessionDeleteResponse> clearSession();

    @API(value = "mtop.tmall.campus.ai.agent.assistant.conversation.create", version = "1.0")
    @Nullable
    APICall<AISessionCreateResponse> createSession(@Field("initialTopic") @Nullable String initialTopic, @Field("extend") @Nullable String extend);

    @API(value = "mtop.tmall.campus.ai.agent.assistant.conversation.delete", version = "1.0")
    @Nullable
    APICall<SessionDeleteResponse> deleteSession(@Field(ChannelProtocol.SessionId) @NotNull String sessionId);

    @API(value = "mtop.tmall.campus.ai.agent.assistant.conversation.list", version = "1.0")
    @Nullable
    APICall<AIChatConversationResponse> getList(@Field("pageSize") int pageSize, @Field("pageCursor") @Nullable String pageCursor);

    /* JADX INFO: compiled from: AISessionApiService.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ APICall getList$default(AISessionApiService aISessionApiService, int i, String str, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getList");
            }
            if ((i2 & 1) != 0) {
                i = 20;
            }
            if ((i2 & 2) != 0) {
                str = null;
            }
            return aISessionApiService.getList(i, str);
        }
    }
}
