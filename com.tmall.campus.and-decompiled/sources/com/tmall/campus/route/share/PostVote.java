package com.tmall.campus.route.share;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostVote.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000e¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/route/share/PostVote;", "Ljava/io/Serializable;", "voteId", "", "voteOptionId", "totalVotedTimes", "voteBeginTime", "voteEndTime", "actStageIdx", "actTopicId", "actType", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActStageIdx", "()Ljava/lang/String;", "getActTopicId", "getActType", "getJumpUrl", "getTotalVotedTimes", "setTotalVotedTimes", "(Ljava/lang/String;)V", "getVoteBeginTime", "getVoteEndTime", "getVoteId", "getVoteOptionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostVote implements Serializable {

    @Nullable
    private final String actStageIdx;

    @Nullable
    private final String actTopicId;

    @Nullable
    private final String actType;

    @Nullable
    private final String jumpUrl;

    @Nullable
    private String totalVotedTimes;

    @Nullable
    private final String voteBeginTime;

    @Nullable
    private final String voteEndTime;

    @Nullable
    private final String voteId;

    @Nullable
    private final String voteOptionId;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVoteId() {
        return this.voteId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVoteOptionId() {
        return this.voteOptionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalVotedTimes() {
        return this.totalVotedTimes;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVoteBeginTime() {
        return this.voteBeginTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVoteEndTime() {
        return this.voteEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getActStageIdx() {
        return this.actStageIdx;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getActTopicId() {
        return this.actTopicId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getActType() {
        return this.actType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final PostVote copy(@Nullable String voteId, @Nullable String voteOptionId, @Nullable String totalVotedTimes, @Nullable String voteBeginTime, @Nullable String voteEndTime, @Nullable String actStageIdx, @Nullable String actTopicId, @Nullable String actType, @Nullable String jumpUrl) {
        return new PostVote(voteId, voteOptionId, totalVotedTimes, voteBeginTime, voteEndTime, actStageIdx, actTopicId, actType, jumpUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostVote)) {
            return false;
        }
        PostVote postVote = (PostVote) other;
        return Intrinsics.areEqual(this.voteId, postVote.voteId) && Intrinsics.areEqual(this.voteOptionId, postVote.voteOptionId) && Intrinsics.areEqual(this.totalVotedTimes, postVote.totalVotedTimes) && Intrinsics.areEqual(this.voteBeginTime, postVote.voteBeginTime) && Intrinsics.areEqual(this.voteEndTime, postVote.voteEndTime) && Intrinsics.areEqual(this.actStageIdx, postVote.actStageIdx) && Intrinsics.areEqual(this.actTopicId, postVote.actTopicId) && Intrinsics.areEqual(this.actType, postVote.actType) && Intrinsics.areEqual(this.jumpUrl, postVote.jumpUrl);
    }

    public int hashCode() {
        String str = this.voteId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.voteOptionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.totalVotedTimes;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.voteBeginTime;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.voteEndTime;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.actStageIdx;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.actTopicId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.actType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.jumpUrl;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostVote(voteId=" + this.voteId + ", voteOptionId=" + this.voteOptionId + ", totalVotedTimes=" + this.totalVotedTimes + ", voteBeginTime=" + this.voteBeginTime + ", voteEndTime=" + this.voteEndTime + ", actStageIdx=" + this.actStageIdx + ", actTopicId=" + this.actTopicId + ", actType=" + this.actType + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
    }

    public PostVote(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this.voteId = str;
        this.voteOptionId = str2;
        this.totalVotedTimes = str3;
        this.voteBeginTime = str4;
        this.voteEndTime = str5;
        this.actStageIdx = str6;
        this.actTopicId = str7;
        this.actType = str8;
        this.jumpUrl = str9;
    }

    @Nullable
    public final String getVoteId() {
        return this.voteId;
    }

    @Nullable
    public final String getVoteOptionId() {
        return this.voteOptionId;
    }

    @Nullable
    public final String getTotalVotedTimes() {
        return this.totalVotedTimes;
    }

    public final void setTotalVotedTimes(@Nullable String str) {
        this.totalVotedTimes = str;
    }

    @Nullable
    public final String getVoteBeginTime() {
        return this.voteBeginTime;
    }

    @Nullable
    public final String getVoteEndTime() {
        return this.voteEndTime;
    }

    @Nullable
    public final String getActStageIdx() {
        return this.actStageIdx;
    }

    @Nullable
    public final String getActTopicId() {
        return this.actTopicId;
    }

    @Nullable
    public final String getActType() {
        return this.actType;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }
}
