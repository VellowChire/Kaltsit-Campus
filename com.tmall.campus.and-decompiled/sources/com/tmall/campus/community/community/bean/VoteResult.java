package com.tmall.campus.community.community.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostVoteResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/VoteResult;", "", "totalVotedTimes", "", "userVoteLimit", "userVotedTimes", "globalTicketLeft", "totalTicketLeft", "cycleTicketLeft", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCycleTicketLeft", "()Ljava/lang/String;", "getGlobalTicketLeft", "getTotalTicketLeft", "getTotalVotedTimes", "getUserVoteLimit", "getUserVotedTimes", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class VoteResult {

    @Nullable
    private final String cycleTicketLeft;

    @Nullable
    private final String globalTicketLeft;

    @Nullable
    private final String totalTicketLeft;

    @Nullable
    private final String totalVotedTimes;

    @Nullable
    private final String userVoteLimit;

    @Nullable
    private final String userVotedTimes;

    public static /* synthetic */ VoteResult copy$default(VoteResult voteResult, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voteResult.totalVotedTimes;
        }
        if ((i & 2) != 0) {
            str2 = voteResult.userVoteLimit;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = voteResult.userVotedTimes;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = voteResult.globalTicketLeft;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = voteResult.totalTicketLeft;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = voteResult.cycleTicketLeft;
        }
        return voteResult.copy(str, str7, str8, str9, str10, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotalVotedTimes() {
        return this.totalVotedTimes;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserVoteLimit() {
        return this.userVoteLimit;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserVotedTimes() {
        return this.userVotedTimes;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGlobalTicketLeft() {
        return this.globalTicketLeft;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTotalTicketLeft() {
        return this.totalTicketLeft;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCycleTicketLeft() {
        return this.cycleTicketLeft;
    }

    @NotNull
    public final VoteResult copy(@Nullable String totalVotedTimes, @Nullable String userVoteLimit, @Nullable String userVotedTimes, @Nullable String globalTicketLeft, @Nullable String totalTicketLeft, @Nullable String cycleTicketLeft) {
        return new VoteResult(totalVotedTimes, userVoteLimit, userVotedTimes, globalTicketLeft, totalTicketLeft, cycleTicketLeft);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteResult)) {
            return false;
        }
        VoteResult voteResult = (VoteResult) other;
        return Intrinsics.areEqual(this.totalVotedTimes, voteResult.totalVotedTimes) && Intrinsics.areEqual(this.userVoteLimit, voteResult.userVoteLimit) && Intrinsics.areEqual(this.userVotedTimes, voteResult.userVotedTimes) && Intrinsics.areEqual(this.globalTicketLeft, voteResult.globalTicketLeft) && Intrinsics.areEqual(this.totalTicketLeft, voteResult.totalTicketLeft) && Intrinsics.areEqual(this.cycleTicketLeft, voteResult.cycleTicketLeft);
    }

    public int hashCode() {
        String str = this.totalVotedTimes;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userVoteLimit;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userVotedTimes;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.globalTicketLeft;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.totalTicketLeft;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cycleTicketLeft;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VoteResult(totalVotedTimes=" + this.totalVotedTimes + ", userVoteLimit=" + this.userVoteLimit + ", userVotedTimes=" + this.userVotedTimes + ", globalTicketLeft=" + this.globalTicketLeft + ", totalTicketLeft=" + this.totalTicketLeft + ", cycleTicketLeft=" + this.cycleTicketLeft + DinamicTokenizer.TokenRPR;
    }

    public VoteResult(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.totalVotedTimes = str;
        this.userVoteLimit = str2;
        this.userVotedTimes = str3;
        this.globalTicketLeft = str4;
        this.totalTicketLeft = str5;
        this.cycleTicketLeft = str6;
    }

    @Nullable
    public final String getTotalVotedTimes() {
        return this.totalVotedTimes;
    }

    @Nullable
    public final String getUserVoteLimit() {
        return this.userVoteLimit;
    }

    @Nullable
    public final String getUserVotedTimes() {
        return this.userVotedTimes;
    }

    @Nullable
    public final String getGlobalTicketLeft() {
        return this.globalTicketLeft;
    }

    @Nullable
    public final String getTotalTicketLeft() {
        return this.totalTicketLeft;
    }

    @Nullable
    public final String getCycleTicketLeft() {
        return this.cycleTicketLeft;
    }
}
