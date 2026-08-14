package com.tmall.campus.p1499ui.bean;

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

/* JADX INFO: compiled from: FlowerRankInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0013R$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/FlowerRankInfo;", "Ljava/io/Serializable;", ProtocolConst.KEY_HAS_MORE, "", "rankList", "", "Lcom/tmall/campus/ui/bean/RankInfo;", "virtualRank", "totalGivePoint", "totalGiverCount", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getHasMore", "()Ljava/lang/String;", "getRankList", "()Ljava/util/List;", "setRankList", "(Ljava/util/List;)V", "getTotalGivePoint", "setTotalGivePoint", "(Ljava/lang/String;)V", "getTotalGiverCount", "setTotalGiverCount", "getVirtualRank", "setVirtualRank", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class FlowerRankInfo implements Serializable {

    @Nullable
    private final String hasMore;

    @Nullable
    private List<RankInfo> rankList;

    @Nullable
    private String totalGivePoint;

    @Nullable
    private String totalGiverCount;

    @Nullable
    private List<RankInfo> virtualRank;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlowerRankInfo copy$default(FlowerRankInfo flowerRankInfo, String str, List list, List list2, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = flowerRankInfo.hasMore;
        }
        if ((i & 2) != 0) {
            list = flowerRankInfo.rankList;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            list2 = flowerRankInfo.virtualRank;
        }
        List list4 = list2;
        if ((i & 8) != 0) {
            str2 = flowerRankInfo.totalGivePoint;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            str3 = flowerRankInfo.totalGiverCount;
        }
        return flowerRankInfo.copy(str, list3, list4, str4, str3);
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
    public final List<RankInfo> component3() {
        return this.virtualRank;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalGivePoint() {
        return this.totalGivePoint;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTotalGiverCount() {
        return this.totalGiverCount;
    }

    @NotNull
    public final FlowerRankInfo copy(@Nullable String hasMore, @Nullable List<RankInfo> rankList, @Nullable List<RankInfo> virtualRank, @Nullable String totalGivePoint, @Nullable String totalGiverCount) {
        return new FlowerRankInfo(hasMore, rankList, virtualRank, totalGivePoint, totalGiverCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowerRankInfo)) {
            return false;
        }
        FlowerRankInfo flowerRankInfo = (FlowerRankInfo) other;
        return Intrinsics.areEqual(this.hasMore, flowerRankInfo.hasMore) && Intrinsics.areEqual(this.rankList, flowerRankInfo.rankList) && Intrinsics.areEqual(this.virtualRank, flowerRankInfo.virtualRank) && Intrinsics.areEqual(this.totalGivePoint, flowerRankInfo.totalGivePoint) && Intrinsics.areEqual(this.totalGiverCount, flowerRankInfo.totalGiverCount);
    }

    public int hashCode() {
        String str = this.hasMore;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<RankInfo> list = this.rankList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<RankInfo> list2 = this.virtualRank;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.totalGivePoint;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.totalGiverCount;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlowerRankInfo(hasMore=" + this.hasMore + ", rankList=" + this.rankList + ", virtualRank=" + this.virtualRank + ", totalGivePoint=" + this.totalGivePoint + ", totalGiverCount=" + this.totalGiverCount + DinamicTokenizer.TokenRPR;
    }

    public FlowerRankInfo(@Nullable String str, @Nullable List<RankInfo> list, @Nullable List<RankInfo> list2, @Nullable String str2, @Nullable String str3) {
        this.hasMore = str;
        this.rankList = list;
        this.virtualRank = list2;
        this.totalGivePoint = str2;
        this.totalGiverCount = str3;
    }

    @Nullable
    public final String getHasMore() {
        return this.hasMore;
    }

    @Nullable
    public final List<RankInfo> getRankList() {
        return this.rankList;
    }

    public final void setRankList(@Nullable List<RankInfo> list) {
        this.rankList = list;
    }

    @Nullable
    public final List<RankInfo> getVirtualRank() {
        return this.virtualRank;
    }

    public final void setVirtualRank(@Nullable List<RankInfo> list) {
        this.virtualRank = list;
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
}
