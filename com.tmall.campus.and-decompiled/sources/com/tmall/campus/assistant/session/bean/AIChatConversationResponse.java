package com.tmall.campus.assistant.session.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.session.apiservice.AISessionInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatConversationResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ!\u0010\u0017\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003JT\u0010\u001b\u001a\u00020\u00002 \b\u0002\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020\u000bHÖ\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR)\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/bean/AIChatConversationResponse;", "", "list", "Ljava/util/ArrayList;", "Lcom/tmall/campus/assistant/session/apiservice/AISessionInfo;", "Lkotlin/collections/ArrayList;", "totalCount", "", ProtocolConst.KEY_HAS_MORE, "", "pageCursor", "", "(Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getHasMore", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getList", "()Ljava/util/ArrayList;", "getPageCursor", "()Ljava/lang/String;", "getTotalCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/assistant/session/bean/AIChatConversationResponse;", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIChatConversationResponse {

    @Nullable
    private final Boolean hasMore;

    @Nullable
    private final ArrayList<AISessionInfo> list;

    @Nullable
    private final String pageCursor;

    @Nullable
    private final Integer totalCount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIChatConversationResponse copy$default(AIChatConversationResponse aIChatConversationResponse, ArrayList arrayList, Integer num, Boolean bool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = aIChatConversationResponse.list;
        }
        if ((i & 2) != 0) {
            num = aIChatConversationResponse.totalCount;
        }
        if ((i & 4) != 0) {
            bool = aIChatConversationResponse.hasMore;
        }
        if ((i & 8) != 0) {
            str = aIChatConversationResponse.pageCursor;
        }
        return aIChatConversationResponse.copy(arrayList, num, bool, str);
    }

    @Nullable
    public final ArrayList<AISessionInfo> component1() {
        return this.list;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTotalCount() {
        return this.totalCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPageCursor() {
        return this.pageCursor;
    }

    @NotNull
    public final AIChatConversationResponse copy(@Nullable ArrayList<AISessionInfo> list, @Nullable Integer totalCount, @Nullable Boolean hasMore, @Nullable String pageCursor) {
        return new AIChatConversationResponse(list, totalCount, hasMore, pageCursor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIChatConversationResponse)) {
            return false;
        }
        AIChatConversationResponse aIChatConversationResponse = (AIChatConversationResponse) other;
        return Intrinsics.areEqual(this.list, aIChatConversationResponse.list) && Intrinsics.areEqual(this.totalCount, aIChatConversationResponse.totalCount) && Intrinsics.areEqual(this.hasMore, aIChatConversationResponse.hasMore) && Intrinsics.areEqual(this.pageCursor, aIChatConversationResponse.pageCursor);
    }

    public int hashCode() {
        ArrayList<AISessionInfo> arrayList = this.list;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        Integer num = this.totalCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.hasMore;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.pageCursor;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIChatConversationResponse(list=" + this.list + ", totalCount=" + this.totalCount + ", hasMore=" + this.hasMore + ", pageCursor=" + this.pageCursor + DinamicTokenizer.TokenRPR;
    }

    public AIChatConversationResponse(@Nullable ArrayList<AISessionInfo> arrayList, @Nullable Integer num, @Nullable Boolean bool, @Nullable String str) {
        this.list = arrayList;
        this.totalCount = num;
        this.hasMore = bool;
        this.pageCursor = str;
    }

    @Nullable
    public final ArrayList<AISessionInfo> getList() {
        return this.list;
    }

    @Nullable
    public final Integer getTotalCount() {
        return this.totalCount;
    }

    @Nullable
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    @Nullable
    public final String getPageCursor() {
        return this.pageCursor;
    }
}
