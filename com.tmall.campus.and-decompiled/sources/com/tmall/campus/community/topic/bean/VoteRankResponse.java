package com.tmall.campus.community.topic.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteRankResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\\\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/VoteRankResponse;", "Ljava/io/Serializable;", "total", "", ProtocolConst.KEY_HAS_MORE, "", "pageNum", "pageSize", "list", "", "Lcom/tmall/campus/community/topic/bean/VoteRankItem;", "myRank", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lcom/tmall/campus/community/topic/bean/VoteRankItem;)V", "getHasMore", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getList", "()Ljava/util/List;", "getMyRank", "()Lcom/tmall/campus/community/topic/bean/VoteRankItem;", "getPageNum", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPageSize", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lcom/tmall/campus/community/topic/bean/VoteRankItem;)Lcom/tmall/campus/community/topic/bean/VoteRankResponse;", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class VoteRankResponse implements Serializable {

    @Nullable
    private final Boolean hasMore;

    @Nullable
    private final List<VoteRankItem> list;

    @Nullable
    private final VoteRankItem myRank;

    @Nullable
    private final Integer pageNum;

    @Nullable
    private final Integer pageSize;

    @Nullable
    private final Integer total;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoteRankResponse copy$default(VoteRankResponse voteRankResponse, Integer num, Boolean bool, Integer num2, Integer num3, List list, VoteRankItem voteRankItem, int i, Object obj) {
        if ((i & 1) != 0) {
            num = voteRankResponse.total;
        }
        if ((i & 2) != 0) {
            bool = voteRankResponse.hasMore;
        }
        Boolean bool2 = bool;
        if ((i & 4) != 0) {
            num2 = voteRankResponse.pageNum;
        }
        Integer num4 = num2;
        if ((i & 8) != 0) {
            num3 = voteRankResponse.pageSize;
        }
        Integer num5 = num3;
        if ((i & 16) != 0) {
            list = voteRankResponse.list;
        }
        List list2 = list;
        if ((i & 32) != 0) {
            voteRankItem = voteRankResponse.myRank;
        }
        return voteRankResponse.copy(num, bool2, num4, num5, list2, voteRankItem);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getTotal() {
        return this.total;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPageNum() {
        return this.pageNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPageSize() {
        return this.pageSize;
    }

    @Nullable
    public final List<VoteRankItem> component5() {
        return this.list;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VoteRankItem getMyRank() {
        return this.myRank;
    }

    @NotNull
    public final VoteRankResponse copy(@Nullable Integer total, @Nullable Boolean hasMore, @Nullable Integer pageNum, @Nullable Integer pageSize, @Nullable List<VoteRankItem> list, @Nullable VoteRankItem myRank) {
        return new VoteRankResponse(total, hasMore, pageNum, pageSize, list, myRank);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteRankResponse)) {
            return false;
        }
        VoteRankResponse voteRankResponse = (VoteRankResponse) other;
        return Intrinsics.areEqual(this.total, voteRankResponse.total) && Intrinsics.areEqual(this.hasMore, voteRankResponse.hasMore) && Intrinsics.areEqual(this.pageNum, voteRankResponse.pageNum) && Intrinsics.areEqual(this.pageSize, voteRankResponse.pageSize) && Intrinsics.areEqual(this.list, voteRankResponse.list) && Intrinsics.areEqual(this.myRank, voteRankResponse.myRank);
    }

    public int hashCode() {
        Integer num = this.total;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.hasMore;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.pageNum;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.pageSize;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<VoteRankItem> list = this.list;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        VoteRankItem voteRankItem = this.myRank;
        return iHashCode5 + (voteRankItem != null ? voteRankItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VoteRankResponse(total=" + this.total + ", hasMore=" + this.hasMore + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ", list=" + this.list + ", myRank=" + this.myRank + DinamicTokenizer.TokenRPR;
    }

    public VoteRankResponse(@Nullable Integer num, @Nullable Boolean bool, @Nullable Integer num2, @Nullable Integer num3, @Nullable List<VoteRankItem> list, @Nullable VoteRankItem voteRankItem) {
        this.total = num;
        this.hasMore = bool;
        this.pageNum = num2;
        this.pageSize = num3;
        this.list = list;
        this.myRank = voteRankItem;
    }

    @Nullable
    public final Integer getTotal() {
        return this.total;
    }

    @Nullable
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    @Nullable
    public final Integer getPageNum() {
        return this.pageNum;
    }

    @Nullable
    public final Integer getPageSize() {
        return this.pageSize;
    }

    @Nullable
    public final List<VoteRankItem> getList() {
        return this.list;
    }

    @Nullable
    public final VoteRankItem getMyRank() {
        return this.myRank;
    }
}
