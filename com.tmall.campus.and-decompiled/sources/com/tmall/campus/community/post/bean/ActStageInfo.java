package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SpTopicBeans.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\bD\b\u0087\b\u0018\u00002\u00020\u0001Bá\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u001cJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010?\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010@\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010A\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010K\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010L\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010M\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010&J\u0096\u0002\u0010P\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020\u00122\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020\u0005HÖ\u0001J\t\u0010U\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001eR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b(\u0010\u001eR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010+\u001a\u0004\b,\u0010*R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010+\u001a\u0004\b-\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b/\u0010&R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b0\u0010&R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010+\u001a\u0004\b3\u0010*R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010+\u001a\u0004\b7\u0010*R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b8\u0010&R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b9\u0010&¨\u0006V"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/ActStageInfo;", "", "topicId", "", "stageIdx", "", "stageName", "signUpBeginTime", "", "signUpEndTime", "voteBeginTime", "voteEndTime", "cycleType", "cycleVoteLimit", "showRank", "selectNum", "stageTime", "beforeStageBegin", "", "afterStageEnd", "beforeVoteBegin", "afterVoteEnd", "pointPurchaseLimit", "totalTicketLeft", "pointTicketBoughtNum", "signUpText", "signUpStatus", "mergeVoteAndDiscuss", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAfterStageEnd", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAfterVoteEnd", "getBeforeStageBegin", "getBeforeVoteBegin", "getCycleType", "()Ljava/lang/String;", "getCycleVoteLimit", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMergeVoteAndDiscuss", "getPointPurchaseLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPointTicketBoughtNum", "getSelectNum", "getShowRank", "getSignUpBeginTime", "getSignUpEndTime", "getSignUpStatus", "getSignUpText", "getStageIdx", "getStageName", "getStageTime", "getTopicId", "getTotalTicketLeft", "getVoteBeginTime", "getVoteEndTime", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/community/post/bean/ActStageInfo;", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ActStageInfo {

    @Nullable
    private final Boolean afterStageEnd;

    @Nullable
    private final Boolean afterVoteEnd;

    @Nullable
    private final Boolean beforeStageBegin;

    @Nullable
    private final Boolean beforeVoteBegin;

    @Nullable
    private final String cycleType;

    @Nullable
    private final Long cycleVoteLimit;

    @Nullable
    private final Boolean mergeVoteAndDiscuss;

    @Nullable
    private final Integer pointPurchaseLimit;

    @Nullable
    private final Integer pointTicketBoughtNum;

    @Nullable
    private final Integer selectNum;

    @Nullable
    private final String showRank;

    @Nullable
    private final Long signUpBeginTime;

    @Nullable
    private final Long signUpEndTime;

    @Nullable
    private final String signUpStatus;

    @Nullable
    private final String signUpText;

    @Nullable
    private final Integer stageIdx;

    @Nullable
    private final String stageName;

    @Nullable
    private final String stageTime;

    @Nullable
    private final String topicId;

    @Nullable
    private final Integer totalTicketLeft;

    @Nullable
    private final Long voteBeginTime;

    @Nullable
    private final Long voteEndTime;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopicId() {
        return this.topicId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getShowRank() {
        return this.showRank;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getSelectNum() {
        return this.selectNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStageTime() {
        return this.stageTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getBeforeStageBegin() {
        return this.beforeStageBegin;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getAfterStageEnd() {
        return this.afterStageEnd;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getBeforeVoteBegin() {
        return this.beforeVoteBegin;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getAfterVoteEnd() {
        return this.afterVoteEnd;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getPointPurchaseLimit() {
        return this.pointPurchaseLimit;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getTotalTicketLeft() {
        return this.totalTicketLeft;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getPointTicketBoughtNum() {
        return this.pointTicketBoughtNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStageIdx() {
        return this.stageIdx;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSignUpText() {
        return this.signUpText;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSignUpStatus() {
        return this.signUpStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Boolean getMergeVoteAndDiscuss() {
        return this.mergeVoteAndDiscuss;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStageName() {
        return this.stageName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getSignUpBeginTime() {
        return this.signUpBeginTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getSignUpEndTime() {
        return this.signUpEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getVoteBeginTime() {
        return this.voteBeginTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getVoteEndTime() {
        return this.voteEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCycleType() {
        return this.cycleType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getCycleVoteLimit() {
        return this.cycleVoteLimit;
    }

    @NotNull
    public final ActStageInfo copy(@Nullable String topicId, @Nullable Integer stageIdx, @Nullable String stageName, @Nullable Long signUpBeginTime, @Nullable Long signUpEndTime, @Nullable Long voteBeginTime, @Nullable Long voteEndTime, @Nullable String cycleType, @Nullable Long cycleVoteLimit, @Nullable String showRank, @Nullable Integer selectNum, @Nullable String stageTime, @Nullable Boolean beforeStageBegin, @Nullable Boolean afterStageEnd, @Nullable Boolean beforeVoteBegin, @Nullable Boolean afterVoteEnd, @Nullable Integer pointPurchaseLimit, @Nullable Integer totalTicketLeft, @Nullable Integer pointTicketBoughtNum, @Nullable String signUpText, @Nullable String signUpStatus, @Nullable Boolean mergeVoteAndDiscuss) {
        return new ActStageInfo(topicId, stageIdx, stageName, signUpBeginTime, signUpEndTime, voteBeginTime, voteEndTime, cycleType, cycleVoteLimit, showRank, selectNum, stageTime, beforeStageBegin, afterStageEnd, beforeVoteBegin, afterVoteEnd, pointPurchaseLimit, totalTicketLeft, pointTicketBoughtNum, signUpText, signUpStatus, mergeVoteAndDiscuss);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActStageInfo)) {
            return false;
        }
        ActStageInfo actStageInfo = (ActStageInfo) other;
        return Intrinsics.areEqual(this.topicId, actStageInfo.topicId) && Intrinsics.areEqual(this.stageIdx, actStageInfo.stageIdx) && Intrinsics.areEqual(this.stageName, actStageInfo.stageName) && Intrinsics.areEqual(this.signUpBeginTime, actStageInfo.signUpBeginTime) && Intrinsics.areEqual(this.signUpEndTime, actStageInfo.signUpEndTime) && Intrinsics.areEqual(this.voteBeginTime, actStageInfo.voteBeginTime) && Intrinsics.areEqual(this.voteEndTime, actStageInfo.voteEndTime) && Intrinsics.areEqual(this.cycleType, actStageInfo.cycleType) && Intrinsics.areEqual(this.cycleVoteLimit, actStageInfo.cycleVoteLimit) && Intrinsics.areEqual(this.showRank, actStageInfo.showRank) && Intrinsics.areEqual(this.selectNum, actStageInfo.selectNum) && Intrinsics.areEqual(this.stageTime, actStageInfo.stageTime) && Intrinsics.areEqual(this.beforeStageBegin, actStageInfo.beforeStageBegin) && Intrinsics.areEqual(this.afterStageEnd, actStageInfo.afterStageEnd) && Intrinsics.areEqual(this.beforeVoteBegin, actStageInfo.beforeVoteBegin) && Intrinsics.areEqual(this.afterVoteEnd, actStageInfo.afterVoteEnd) && Intrinsics.areEqual(this.pointPurchaseLimit, actStageInfo.pointPurchaseLimit) && Intrinsics.areEqual(this.totalTicketLeft, actStageInfo.totalTicketLeft) && Intrinsics.areEqual(this.pointTicketBoughtNum, actStageInfo.pointTicketBoughtNum) && Intrinsics.areEqual(this.signUpText, actStageInfo.signUpText) && Intrinsics.areEqual(this.signUpStatus, actStageInfo.signUpStatus) && Intrinsics.areEqual(this.mergeVoteAndDiscuss, actStageInfo.mergeVoteAndDiscuss);
    }

    public int hashCode() {
        String str = this.topicId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.stageIdx;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.stageName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.signUpBeginTime;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.signUpEndTime;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.voteBeginTime;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.voteEndTime;
        int iHashCode7 = (iHashCode6 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str3 = this.cycleType;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l5 = this.cycleVoteLimit;
        int iHashCode9 = (iHashCode8 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str4 = this.showRank;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.selectNum;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.stageTime;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.beforeStageBegin;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.afterStageEnd;
        int iHashCode14 = (iHashCode13 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.beforeVoteBegin;
        int iHashCode15 = (iHashCode14 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.afterVoteEnd;
        int iHashCode16 = (iHashCode15 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num3 = this.pointPurchaseLimit;
        int iHashCode17 = (iHashCode16 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.totalTicketLeft;
        int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.pointTicketBoughtNum;
        int iHashCode19 = (iHashCode18 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str6 = this.signUpText;
        int iHashCode20 = (iHashCode19 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.signUpStatus;
        int iHashCode21 = (iHashCode20 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool5 = this.mergeVoteAndDiscuss;
        return iHashCode21 + (bool5 != null ? bool5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActStageInfo(topicId=" + this.topicId + ", stageIdx=" + this.stageIdx + ", stageName=" + this.stageName + ", signUpBeginTime=" + this.signUpBeginTime + ", signUpEndTime=" + this.signUpEndTime + ", voteBeginTime=" + this.voteBeginTime + ", voteEndTime=" + this.voteEndTime + ", cycleType=" + this.cycleType + ", cycleVoteLimit=" + this.cycleVoteLimit + ", showRank=" + this.showRank + ", selectNum=" + this.selectNum + ", stageTime=" + this.stageTime + ", beforeStageBegin=" + this.beforeStageBegin + ", afterStageEnd=" + this.afterStageEnd + ", beforeVoteBegin=" + this.beforeVoteBegin + ", afterVoteEnd=" + this.afterVoteEnd + ", pointPurchaseLimit=" + this.pointPurchaseLimit + ", totalTicketLeft=" + this.totalTicketLeft + ", pointTicketBoughtNum=" + this.pointTicketBoughtNum + ", signUpText=" + this.signUpText + ", signUpStatus=" + this.signUpStatus + ", mergeVoteAndDiscuss=" + this.mergeVoteAndDiscuss + DinamicTokenizer.TokenRPR;
    }

    public ActStageInfo(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable Long l4, @Nullable String str3, @Nullable Long l5, @Nullable String str4, @Nullable Integer num2, @Nullable String str5, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, @Nullable String str6, @Nullable String str7, @Nullable Boolean bool5) {
        this.topicId = str;
        this.stageIdx = num;
        this.stageName = str2;
        this.signUpBeginTime = l;
        this.signUpEndTime = l2;
        this.voteBeginTime = l3;
        this.voteEndTime = l4;
        this.cycleType = str3;
        this.cycleVoteLimit = l5;
        this.showRank = str4;
        this.selectNum = num2;
        this.stageTime = str5;
        this.beforeStageBegin = bool;
        this.afterStageEnd = bool2;
        this.beforeVoteBegin = bool3;
        this.afterVoteEnd = bool4;
        this.pointPurchaseLimit = num3;
        this.totalTicketLeft = num4;
        this.pointTicketBoughtNum = num5;
        this.signUpText = str6;
        this.signUpStatus = str7;
        this.mergeVoteAndDiscuss = bool5;
    }

    @Nullable
    public final String getTopicId() {
        return this.topicId;
    }

    @Nullable
    public final Integer getStageIdx() {
        return this.stageIdx;
    }

    @Nullable
    public final String getStageName() {
        return this.stageName;
    }

    @Nullable
    public final Long getSignUpBeginTime() {
        return this.signUpBeginTime;
    }

    @Nullable
    public final Long getSignUpEndTime() {
        return this.signUpEndTime;
    }

    @Nullable
    public final Long getVoteBeginTime() {
        return this.voteBeginTime;
    }

    @Nullable
    public final Long getVoteEndTime() {
        return this.voteEndTime;
    }

    @Nullable
    public final String getCycleType() {
        return this.cycleType;
    }

    @Nullable
    public final Long getCycleVoteLimit() {
        return this.cycleVoteLimit;
    }

    @Nullable
    public final String getShowRank() {
        return this.showRank;
    }

    @Nullable
    public final Integer getSelectNum() {
        return this.selectNum;
    }

    @Nullable
    public final String getStageTime() {
        return this.stageTime;
    }

    @Nullable
    public final Boolean getBeforeStageBegin() {
        return this.beforeStageBegin;
    }

    @Nullable
    public final Boolean getAfterStageEnd() {
        return this.afterStageEnd;
    }

    @Nullable
    public final Boolean getBeforeVoteBegin() {
        return this.beforeVoteBegin;
    }

    @Nullable
    public final Boolean getAfterVoteEnd() {
        return this.afterVoteEnd;
    }

    @Nullable
    public final Integer getPointPurchaseLimit() {
        return this.pointPurchaseLimit;
    }

    @Nullable
    public final Integer getTotalTicketLeft() {
        return this.totalTicketLeft;
    }

    @Nullable
    public final Integer getPointTicketBoughtNum() {
        return this.pointTicketBoughtNum;
    }

    @Nullable
    public final String getSignUpText() {
        return this.signUpText;
    }

    @Nullable
    public final String getSignUpStatus() {
        return this.signUpStatus;
    }

    @Nullable
    public final Boolean getMergeVoteAndDiscuss() {
        return this.mergeVoteAndDiscuss;
    }
}
