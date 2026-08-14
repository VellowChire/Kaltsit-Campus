package com.tmall.campus.community.topic.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VotePostArgument.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001JB\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010-J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00109\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010:\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J´\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u0010>J\t\u0010?\u001a\u00020\nHÖ\u0001J\u0013\u0010@\u001a\u00020\b2\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020\nHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001J\u0019\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010!\u001a\u0004\b#\u0010\u001eR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b$\u0010\u001bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010!\u001a\u0004\b'\u0010\u001eR\u0015\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010!\u001a\u0004\b(\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b*\u0010\u001e\"\u0004\b+\u0010 R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-¨\u0006K"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "Landroid/os/Parcelable;", "topicId", "", "voteId", "", "actType", "mergeVoteAndDiscuss", "", "totalTicketLeft", "", "afterVoteEnd", "pointPurchaseLimit", "pointTicketBoughtNum", "cycleType", "cycleTicketLeft", "globalTicketLeft", "pageBgColor", "inVote", "actParas", "Lcom/tmall/campus/community/topic/bean/VotePostArgument$ActParam;", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lcom/tmall/campus/community/topic/bean/VotePostArgument$ActParam;)V", "getActParas", "()Lcom/tmall/campus/community/topic/bean/VotePostArgument$ActParam;", "getActType", "()Ljava/lang/String;", "getAfterVoteEnd", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCycleTicketLeft", "()Ljava/lang/Integer;", "setCycleTicketLeft", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCycleType", "getGlobalTicketLeft", "getInVote", "getMergeVoteAndDiscuss", "getPageBgColor", "getPointPurchaseLimit", "getPointTicketBoughtNum", "getTopicId", "getTotalTicketLeft", "setTotalTicketLeft", "getVoteId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lcom/tmall/campus/community/topic/bean/VotePostArgument$ActParam;)Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "describeContents", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "ActParam", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class VotePostArgument implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<VotePostArgument> CREATOR = new Creator();

    @Nullable
    private final ActParam actParas;

    @Nullable
    private final String actType;

    @Nullable
    private final Boolean afterVoteEnd;

    @Nullable
    private Integer cycleTicketLeft;

    @Nullable
    private final String cycleType;

    @Nullable
    private final Integer globalTicketLeft;

    @Nullable
    private final Boolean inVote;

    @Nullable
    private final Boolean mergeVoteAndDiscuss;

    @Nullable
    private final String pageBgColor;

    @Nullable
    private final Integer pointPurchaseLimit;

    @Nullable
    private final Integer pointTicketBoughtNum;

    @NotNull
    private final String topicId;

    @Nullable
    private Integer totalTicketLeft;

    @Nullable
    private final Long voteId;

    /* JADX INFO: compiled from: VotePostArgument.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<VotePostArgument> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final VotePostArgument createFromParcel(@NotNull Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string3 = parcel.readString();
            Integer numValueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf5 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new VotePostArgument(string, lValueOf, string2, boolValueOf, numValueOf, boolValueOf2, numValueOf2, numValueOf3, string3, numValueOf4, numValueOf5, string4, boolValueOf3, parcel.readInt() != 0 ? ActParam.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final VotePostArgument[] newArray(int i) {
            return new VotePostArgument[i];
        }
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopicId() {
        return this.topicId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getCycleTicketLeft() {
        return this.cycleTicketLeft;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getGlobalTicketLeft() {
        return this.globalTicketLeft;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPageBgColor() {
        return this.pageBgColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getInVote() {
        return this.inVote;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ActParam getActParas() {
        return this.actParas;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getVoteId() {
        return this.voteId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActType() {
        return this.actType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getMergeVoteAndDiscuss() {
        return this.mergeVoteAndDiscuss;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTotalTicketLeft() {
        return this.totalTicketLeft;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getAfterVoteEnd() {
        return this.afterVoteEnd;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPointPurchaseLimit() {
        return this.pointPurchaseLimit;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getPointTicketBoughtNum() {
        return this.pointTicketBoughtNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCycleType() {
        return this.cycleType;
    }

    @NotNull
    public final VotePostArgument copy(@NotNull String topicId, @Nullable Long voteId, @Nullable String actType, @Nullable Boolean mergeVoteAndDiscuss, @Nullable Integer totalTicketLeft, @Nullable Boolean afterVoteEnd, @Nullable Integer pointPurchaseLimit, @Nullable Integer pointTicketBoughtNum, @Nullable String cycleType, @Nullable Integer cycleTicketLeft, @Nullable Integer globalTicketLeft, @Nullable String pageBgColor, @Nullable Boolean inVote, @Nullable ActParam actParas) {
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        return new VotePostArgument(topicId, voteId, actType, mergeVoteAndDiscuss, totalTicketLeft, afterVoteEnd, pointPurchaseLimit, pointTicketBoughtNum, cycleType, cycleTicketLeft, globalTicketLeft, pageBgColor, inVote, actParas);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VotePostArgument)) {
            return false;
        }
        VotePostArgument votePostArgument = (VotePostArgument) other;
        return Intrinsics.areEqual(this.topicId, votePostArgument.topicId) && Intrinsics.areEqual(this.voteId, votePostArgument.voteId) && Intrinsics.areEqual(this.actType, votePostArgument.actType) && Intrinsics.areEqual(this.mergeVoteAndDiscuss, votePostArgument.mergeVoteAndDiscuss) && Intrinsics.areEqual(this.totalTicketLeft, votePostArgument.totalTicketLeft) && Intrinsics.areEqual(this.afterVoteEnd, votePostArgument.afterVoteEnd) && Intrinsics.areEqual(this.pointPurchaseLimit, votePostArgument.pointPurchaseLimit) && Intrinsics.areEqual(this.pointTicketBoughtNum, votePostArgument.pointTicketBoughtNum) && Intrinsics.areEqual(this.cycleType, votePostArgument.cycleType) && Intrinsics.areEqual(this.cycleTicketLeft, votePostArgument.cycleTicketLeft) && Intrinsics.areEqual(this.globalTicketLeft, votePostArgument.globalTicketLeft) && Intrinsics.areEqual(this.pageBgColor, votePostArgument.pageBgColor) && Intrinsics.areEqual(this.inVote, votePostArgument.inVote) && Intrinsics.areEqual(this.actParas, votePostArgument.actParas);
    }

    public int hashCode() {
        int iHashCode = this.topicId.hashCode() * 31;
        Long l = this.voteId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.actType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.mergeVoteAndDiscuss;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.totalTicketLeft;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.afterVoteEnd;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.pointPurchaseLimit;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.pointTicketBoughtNum;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.cycleType;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num4 = this.cycleTicketLeft;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.globalTicketLeft;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str3 = this.pageBgColor;
        int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool3 = this.inVote;
        int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        ActParam actParam = this.actParas;
        return iHashCode13 + (actParam != null ? actParam.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VotePostArgument(topicId=" + this.topicId + ", voteId=" + this.voteId + ", actType=" + this.actType + ", mergeVoteAndDiscuss=" + this.mergeVoteAndDiscuss + ", totalTicketLeft=" + this.totalTicketLeft + ", afterVoteEnd=" + this.afterVoteEnd + ", pointPurchaseLimit=" + this.pointPurchaseLimit + ", pointTicketBoughtNum=" + this.pointTicketBoughtNum + ", cycleType=" + this.cycleType + ", cycleTicketLeft=" + this.cycleTicketLeft + ", globalTicketLeft=" + this.globalTicketLeft + ", pageBgColor=" + this.pageBgColor + ", inVote=" + this.inVote + ", actParas=" + this.actParas + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.topicId);
        Long l = this.voteId;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        parcel.writeString(this.actType);
        Boolean bool = this.mergeVoteAndDiscuss;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.totalTicketLeft;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Boolean bool2 = this.afterVoteEnd;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.pointPurchaseLimit;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.pointTicketBoughtNum;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        parcel.writeString(this.cycleType);
        Integer num4 = this.cycleTicketLeft;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        }
        Integer num5 = this.globalTicketLeft;
        if (num5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num5.intValue());
        }
        parcel.writeString(this.pageBgColor);
        Boolean bool3 = this.inVote;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        ActParam actParam = this.actParas;
        if (actParam == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            actParam.writeToParcel(parcel, flags);
        }
    }

    public VotePostArgument(@NotNull String topicId, @Nullable Long l, @Nullable String str, @Nullable Boolean bool, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable String str2, @Nullable Integer num4, @Nullable Integer num5, @Nullable String str3, @Nullable Boolean bool3, @Nullable ActParam actParam) {
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        this.topicId = topicId;
        this.voteId = l;
        this.actType = str;
        this.mergeVoteAndDiscuss = bool;
        this.totalTicketLeft = num;
        this.afterVoteEnd = bool2;
        this.pointPurchaseLimit = num2;
        this.pointTicketBoughtNum = num3;
        this.cycleType = str2;
        this.cycleTicketLeft = num4;
        this.globalTicketLeft = num5;
        this.pageBgColor = str3;
        this.inVote = bool3;
        this.actParas = actParam;
    }

    @NotNull
    public final String getTopicId() {
        return this.topicId;
    }

    @Nullable
    public final Long getVoteId() {
        return this.voteId;
    }

    @Nullable
    public final String getActType() {
        return this.actType;
    }

    @Nullable
    public final Boolean getMergeVoteAndDiscuss() {
        return this.mergeVoteAndDiscuss;
    }

    @Nullable
    public final Integer getTotalTicketLeft() {
        return this.totalTicketLeft;
    }

    public final void setTotalTicketLeft(@Nullable Integer num) {
        this.totalTicketLeft = num;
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
    public final Integer getPointTicketBoughtNum() {
        return this.pointTicketBoughtNum;
    }

    @Nullable
    public final String getCycleType() {
        return this.cycleType;
    }

    @Nullable
    public final Integer getCycleTicketLeft() {
        return this.cycleTicketLeft;
    }

    public final void setCycleTicketLeft(@Nullable Integer num) {
        this.cycleTicketLeft = num;
    }

    @Nullable
    public final Integer getGlobalTicketLeft() {
        return this.globalTicketLeft;
    }

    @Nullable
    public final String getPageBgColor() {
        return this.pageBgColor;
    }

    @Nullable
    public final Boolean getInVote() {
        return this.inVote;
    }

    @Nullable
    public final ActParam getActParas() {
        return this.actParas;
    }

    /* JADX INFO: compiled from: VotePostArgument.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/VotePostArgument$ActParam;", "Landroid/os/Parcelable;", "stageIdx", "", "tab", "", "keyword", "firstPostId", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFirstPostId", "()Ljava/lang/String;", "setFirstPostId", "(Ljava/lang/String;)V", "getKeyword", "setKeyword", "getStageIdx", "()I", "getTab", "setTab", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ActParam implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<ActParam> CREATOR = new Creator();

        @Nullable
        private String firstPostId;

        @Nullable
        private String keyword;
        private final int stageIdx;

        @NotNull
        private String tab;

        /* JADX INFO: compiled from: VotePostArgument.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<ActParam> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final ActParam createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ActParam(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final ActParam[] newArray(int i) {
                return new ActParam[i];
            }
        }

        public static /* synthetic */ ActParam copy$default(ActParam actParam, int i, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = actParam.stageIdx;
            }
            if ((i2 & 2) != 0) {
                str = actParam.tab;
            }
            if ((i2 & 4) != 0) {
                str2 = actParam.keyword;
            }
            if ((i2 & 8) != 0) {
                str3 = actParam.firstPostId;
            }
            return actParam.copy(i, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStageIdx() {
            return this.stageIdx;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTab() {
            return this.tab;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getKeyword() {
            return this.keyword;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFirstPostId() {
            return this.firstPostId;
        }

        @NotNull
        public final ActParam copy(int stageIdx, @NotNull String tab, @Nullable String keyword, @Nullable String firstPostId) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            return new ActParam(stageIdx, tab, keyword, firstPostId);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActParam)) {
                return false;
            }
            ActParam actParam = (ActParam) other;
            return this.stageIdx == actParam.stageIdx && Intrinsics.areEqual(this.tab, actParam.tab) && Intrinsics.areEqual(this.keyword, actParam.keyword) && Intrinsics.areEqual(this.firstPostId, actParam.firstPostId);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.stageIdx) * 31) + this.tab.hashCode()) * 31;
            String str = this.keyword;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.firstPostId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActParam(stageIdx=" + this.stageIdx + ", tab=" + this.tab + ", keyword=" + this.keyword + ", firstPostId=" + this.firstPostId + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeInt(this.stageIdx);
            parcel.writeString(this.tab);
            parcel.writeString(this.keyword);
            parcel.writeString(this.firstPostId);
        }

        public ActParam(int i, @NotNull String tab, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            this.stageIdx = i;
            this.tab = tab;
            this.keyword = str;
            this.firstPostId = str2;
        }

        public final int getStageIdx() {
            return this.stageIdx;
        }

        @NotNull
        public final String getTab() {
            return this.tab;
        }

        public final void setTab(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.tab = str;
        }

        @Nullable
        public final String getKeyword() {
            return this.keyword;
        }

        public final void setKeyword(@Nullable String str) {
            this.keyword = str;
        }

        @Nullable
        public final String getFirstPostId() {
            return this.firstPostId;
        }

        public final void setFirstPostId(@Nullable String str) {
            this.firstPostId = str;
        }
    }
}
