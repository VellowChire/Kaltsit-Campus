package com.tmall.campus.assistant.settings;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AISettingsApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H'J\u0012\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003H'¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/assistant/settings/AISettingsApiService;", "", "fetchAssistantSettings", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/assistant/settings/AIConfigResponse;", "scene", "", "fetchCategoryTopics", "Lcom/tmall/campus/assistant/settings/AITopicResponse;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface AISettingsApiService {
    @API(method = "POST", value = "mtop.tmall.campus.ai.agent.assistant.settings.get", version = "1.0")
    @Nullable
    APICall<AIConfigResponse> fetchAssistantSettings(@Field("scene") @Nullable String scene);

    @API(method = "POST", value = "mtop.tmall.campus.ai.agent.assistant.topic.list", version = "1.0")
    @Nullable
    APICall<AITopicResponse> fetchCategoryTopics();

    /* JADX INFO: compiled from: AISettingsApiService.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ APICall fetchAssistantSettings$default(AISettingsApiService aISettingsApiService, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchAssistantSettings");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return aISettingsApiService.fetchAssistantSettings(str);
        }
    }
}
