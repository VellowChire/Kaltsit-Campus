package com.tmall.campus.assistant.session.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatStreamResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/bean/AIChatStreamResponse;", "", "content", "", "finishReason", "components", "", "Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;", "recommend", "Lcom/tmall/campus/assistant/session/bean/Recommend;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/assistant/session/bean/Recommend;)V", "getComponents", "()Ljava/util/List;", "getContent", "()Ljava/lang/String;", "getFinishReason", "getRecommend", "()Lcom/tmall/campus/assistant/session/bean/Recommend;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "Companion", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIChatStreamResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final List<AICardDataComponent> components;

    @Nullable
    private final String content;

    @Nullable
    private final String finishReason;

    @Nullable
    private final Recommend recommend;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIChatStreamResponse copy$default(AIChatStreamResponse aIChatStreamResponse, String str, String str2, List list, Recommend recommend, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aIChatStreamResponse.content;
        }
        if ((i & 2) != 0) {
            str2 = aIChatStreamResponse.finishReason;
        }
        if ((i & 4) != 0) {
            list = aIChatStreamResponse.components;
        }
        if ((i & 8) != 0) {
            recommend = aIChatStreamResponse.recommend;
        }
        return aIChatStreamResponse.copy(str, str2, list, recommend);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFinishReason() {
        return this.finishReason;
    }

    @Nullable
    public final List<AICardDataComponent> component3() {
        return this.components;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Recommend getRecommend() {
        return this.recommend;
    }

    @NotNull
    public final AIChatStreamResponse copy(@Nullable String content, @Nullable String finishReason, @Nullable List<AICardDataComponent> components, @Nullable Recommend recommend) {
        return new AIChatStreamResponse(content, finishReason, components, recommend);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIChatStreamResponse)) {
            return false;
        }
        AIChatStreamResponse aIChatStreamResponse = (AIChatStreamResponse) other;
        return Intrinsics.areEqual(this.content, aIChatStreamResponse.content) && Intrinsics.areEqual(this.finishReason, aIChatStreamResponse.finishReason) && Intrinsics.areEqual(this.components, aIChatStreamResponse.components) && Intrinsics.areEqual(this.recommend, aIChatStreamResponse.recommend);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.finishReason;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<AICardDataComponent> list = this.components;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Recommend recommend = this.recommend;
        return iHashCode3 + (recommend != null ? recommend.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIChatStreamResponse(content=" + this.content + ", finishReason=" + this.finishReason + ", components=" + this.components + ", recommend=" + this.recommend + DinamicTokenizer.TokenRPR;
    }

    public AIChatStreamResponse(@Nullable String str, @Nullable String str2, @Nullable List<AICardDataComponent> list, @Nullable Recommend recommend) {
        this.content = str;
        this.finishReason = str2;
        this.components = list;
        this.recommend = recommend;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getFinishReason() {
        return this.finishReason;
    }

    @Nullable
    public final List<AICardDataComponent> getComponents() {
        return this.components;
    }

    @Nullable
    public final Recommend getRecommend() {
        return this.recommend;
    }

    /* JADX INFO: compiled from: AIChatStreamResponse.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/bean/AIChatStreamResponse$Companion;", "", "()V", "isLastFrame", "", "response", "Lcom/tmall/campus/assistant/session/bean/AIChatStreamResponse;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final boolean isLastFrame(@Nullable AIChatStreamResponse response) {
            return Intrinsics.areEqual(response != null ? response.getFinishReason() : null, DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX);
        }
    }
}
