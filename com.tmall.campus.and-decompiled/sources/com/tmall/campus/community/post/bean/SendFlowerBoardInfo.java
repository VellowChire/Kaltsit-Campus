package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.RankInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SendFlowerBoardInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/SendFlowerBoardInfo;", "", ProtocolConst.KEY_HAS_MORE, "", "rankList", "", "Lcom/tmall/campus/ui/bean/RankInfo;", "totalGivePoint", "totalGiverCount", "total", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHasMore", "()Ljava/lang/String;", "setHasMore", "(Ljava/lang/String;)V", "getRankList", "()Ljava/util/List;", "setRankList", "(Ljava/util/List;)V", "getTotal", "setTotal", "getTotalGivePoint", "setTotalGivePoint", "getTotalGiverCount", "setTotalGiverCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SendFlowerBoardInfo {

    @Nullable
    private String hasMore;

    @Nullable
    private List<RankInfo> rankList;

    @Nullable
    private String total;

    @Nullable
    private String totalGivePoint;

    @Nullable
    private String totalGiverCount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SendFlowerBoardInfo copy$default(SendFlowerBoardInfo sendFlowerBoardInfo, String str, List list, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sendFlowerBoardInfo.hasMore;
        }
        if ((i & 2) != 0) {
            list = sendFlowerBoardInfo.rankList;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            str2 = sendFlowerBoardInfo.totalGivePoint;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = sendFlowerBoardInfo.totalGiverCount;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = sendFlowerBoardInfo.total;
        }
        return sendFlowerBoardInfo.copy(str, list2, str5, str6, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHasMore() {
        return this.hasMore;
    }

    @Nullable
    public final List<RankInfo> component2() {
        return this.rankList;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalGivePoint() {
        return this.totalGivePoint;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalGiverCount() {
        return this.totalGiverCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    @NotNull
    public final SendFlowerBoardInfo copy(@Nullable String hasMore, @Nullable List<RankInfo> rankList, @Nullable String totalGivePoint, @Nullable String totalGiverCount, @Nullable String total) {
        return new SendFlowerBoardInfo(hasMore, rankList, totalGivePoint, totalGiverCount, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendFlowerBoardInfo)) {
            return false;
        }
        SendFlowerBoardInfo sendFlowerBoardInfo = (SendFlowerBoardInfo) other;
        return Intrinsics.areEqual(this.hasMore, sendFlowerBoardInfo.hasMore) && Intrinsics.areEqual(this.rankList, sendFlowerBoardInfo.rankList) && Intrinsics.areEqual(this.totalGivePoint, sendFlowerBoardInfo.totalGivePoint) && Intrinsics.areEqual(this.totalGiverCount, sendFlowerBoardInfo.totalGiverCount) && Intrinsics.areEqual(this.total, sendFlowerBoardInfo.total);
    }

    public int hashCode() {
        String str = this.hasMore;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<RankInfo> list = this.rankList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.totalGivePoint;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.totalGiverCount;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.total;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SendFlowerBoardInfo(hasMore=" + this.hasMore + ", rankList=" + this.rankList + ", totalGivePoint=" + this.totalGivePoint + ", totalGiverCount=" + this.totalGiverCount + ", total=" + this.total + DinamicTokenizer.TokenRPR;
    }

    public SendFlowerBoardInfo(@Nullable String str, @Nullable List<RankInfo> list, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.hasMore = str;
        this.rankList = list;
        this.totalGivePoint = str2;
        this.totalGiverCount = str3;
        this.total = str4;
    }

    @Nullable
    public final String getHasMore() {
        return this.hasMore;
    }

    public final void setHasMore(@Nullable String str) {
        this.hasMore = str;
    }

    @Nullable
    public final List<RankInfo> getRankList() {
        return this.rankList;
    }

    public final void setRankList(@Nullable List<RankInfo> list) {
        this.rankList = list;
    }

    @Nullable
    public final String getTotalGivePoint() {
        return this.totalGivePoint;
    }

    public final void setTotalGivePoint(@Nullable String str) {
        this.totalGivePoint = str;
    }

    @Nullable
    public final String getTotalGiverCount() {
        return this.totalGiverCount;
    }

    public final void setTotalGiverCount(@Nullable String str) {
        this.totalGiverCount = str;
    }

    @Nullable
    public final String getTotal() {
        return this.total;
    }

    public final void setTotal(@Nullable String str) {
        this.total = str;
    }
}
