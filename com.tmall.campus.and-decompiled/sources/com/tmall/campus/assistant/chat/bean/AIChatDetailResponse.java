package com.tmall.campus.assistant.chat.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatDetailResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\rJF\u0010\u001a\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/bean/AIChatDetailResponse;", "", "messages", "", "Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "pageCursor", "", "totalCount", "", ProtocolConst.KEY_HAS_MORE, "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getHasMore", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMessages", "()Ljava/util/List;", "getPageCursor", "()Ljava/lang/String;", "getTotalCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/tmall/campus/assistant/chat/bean/AIChatDetailResponse;", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIChatDetailResponse {

    @Nullable
    private final Boolean hasMore;

    @Nullable
    private final List<AIChatMessage> messages;

    @Nullable
    private final String pageCursor;

    @Nullable
    private final Integer totalCount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIChatDetailResponse copy$default(AIChatDetailResponse aIChatDetailResponse, List list, String str, Integer num, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aIChatDetailResponse.messages;
        }
        if ((i & 2) != 0) {
            str = aIChatDetailResponse.pageCursor;
        }
        if ((i & 4) != 0) {
            num = aIChatDetailResponse.totalCount;
        }
        if ((i & 8) != 0) {
            bool = aIChatDetailResponse.hasMore;
        }
        return aIChatDetailResponse.copy(list, str, num, bool);
    }

    @Nullable
    public final List<AIChatMessage> component1() {
        return this.messages;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageCursor() {
        return this.pageCursor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTotalCount() {
        return this.totalCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final AIChatDetailResponse copy(@Nullable List<AIChatMessage> messages, @Nullable String pageCursor, @Nullable Integer totalCount, @Nullable Boolean hasMore) {
        return new AIChatDetailResponse(messages, pageCursor, totalCount, hasMore);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIChatDetailResponse)) {
            return false;
        }
        AIChatDetailResponse aIChatDetailResponse = (AIChatDetailResponse) other;
        return Intrinsics.areEqual(this.messages, aIChatDetailResponse.messages) && Intrinsics.areEqual(this.pageCursor, aIChatDetailResponse.pageCursor) && Intrinsics.areEqual(this.totalCount, aIChatDetailResponse.totalCount) && Intrinsics.areEqual(this.hasMore, aIChatDetailResponse.hasMore);
    }

    public int hashCode() {
        List<AIChatMessage> list = this.messages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.pageCursor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.totalCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.hasMore;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIChatDetailResponse(messages=" + this.messages + ", pageCursor=" + this.pageCursor + ", totalCount=" + this.totalCount + ", hasMore=" + this.hasMore + DinamicTokenizer.TokenRPR;
    }

    public AIChatDetailResponse(@Nullable List<AIChatMessage> list, @Nullable String str, @Nullable Integer num, @Nullable Boolean bool) {
        this.messages = list;
        this.pageCursor = str;
        this.totalCount = num;
        this.hasMore = bool;
    }

    @Nullable
    public final List<AIChatMessage> getMessages() {
        return this.messages;
    }

    @Nullable
    public final String getPageCursor() {
        return this.pageCursor;
    }

    @Nullable
    public final Integer getTotalCount() {
        return this.totalCount;
    }

    @Nullable
    public final Boolean getHasMore() {
        return this.hasMore;
    }
}
