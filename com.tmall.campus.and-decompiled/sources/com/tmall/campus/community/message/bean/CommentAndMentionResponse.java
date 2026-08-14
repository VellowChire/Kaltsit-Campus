package com.tmall.campus.community.message.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentAndMentionResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003JB\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\nHÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/community/message/bean/CommentAndMentionResponse;", "", "list", "", "Lcom/tmall/campus/community/message/bean/CommentWrapperInfo;", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", ProtocolConst.KEY_HAS_MORE, "", "nextCursor", "", "(Ljava/util/List;Ljava/lang/Integer;ZLjava/lang/String;)V", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHasMore", "()Z", "getList", "()Ljava/util/List;", "getNextCursor", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/Integer;ZLjava/lang/String;)Lcom/tmall/campus/community/message/bean/CommentAndMentionResponse;", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CommentAndMentionResponse {

    @Nullable
    private final Integer count;
    private final boolean hasMore;

    @Nullable
    private final List<CommentWrapperInfo> list;

    @Nullable
    private final String nextCursor;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommentAndMentionResponse copy$default(CommentAndMentionResponse commentAndMentionResponse, List list, Integer num, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = commentAndMentionResponse.list;
        }
        if ((i & 2) != 0) {
            num = commentAndMentionResponse.count;
        }
        if ((i & 4) != 0) {
            z = commentAndMentionResponse.hasMore;
        }
        if ((i & 8) != 0) {
            str = commentAndMentionResponse.nextCursor;
        }
        return commentAndMentionResponse.copy(list, num, z, str);
    }

    @Nullable
    public final List<CommentWrapperInfo> component1() {
        return this.list;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasMore() {
        return this.hasMore;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNextCursor() {
        return this.nextCursor;
    }

    @NotNull
    public final CommentAndMentionResponse copy(@Nullable List<CommentWrapperInfo> list, @Nullable Integer count, boolean hasMore, @Nullable String nextCursor) {
        return new CommentAndMentionResponse(list, count, hasMore, nextCursor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentAndMentionResponse)) {
            return false;
        }
        CommentAndMentionResponse commentAndMentionResponse = (CommentAndMentionResponse) other;
        return Intrinsics.areEqual(this.list, commentAndMentionResponse.list) && Intrinsics.areEqual(this.count, commentAndMentionResponse.count) && this.hasMore == commentAndMentionResponse.hasMore && Intrinsics.areEqual(this.nextCursor, commentAndMentionResponse.nextCursor);
    }

    public int hashCode() {
        List<CommentWrapperInfo> list = this.list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.count;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.hasMore)) * 31;
        String str = this.nextCursor;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommentAndMentionResponse(list=" + this.list + ", count=" + this.count + ", hasMore=" + this.hasMore + ", nextCursor=" + this.nextCursor + DinamicTokenizer.TokenRPR;
    }

    public CommentAndMentionResponse(@Nullable List<CommentWrapperInfo> list, @Nullable Integer num, boolean z, @Nullable String str) {
        this.list = list;
        this.count = num;
        this.hasMore = z;
        this.nextCursor = str;
    }

    public /* synthetic */ CommentAndMentionResponse(List list, Integer num, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : num, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str);
    }

    @Nullable
    public final List<CommentWrapperInfo> getList() {
        return this.list;
    }

    @Nullable
    public final Integer getCount() {
        return this.count;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @Nullable
    public final String getNextCursor() {
        return this.nextCursor;
    }
}
