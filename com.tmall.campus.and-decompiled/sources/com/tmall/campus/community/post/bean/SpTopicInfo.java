package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.xstate.util.XStateConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SpTopicBeans.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b>\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u001aJ\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00108\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010:\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010E\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jþ\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020\bHÖ\u0001J\t\u0010O\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b&\u0010#R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0015\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b0\u0010#R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b1\u0010#R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001cR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010)\u001a\u0004\b3\u0010(R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001cR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b5\u0010#¨\u0006P"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/SpTopicInfo;", "", "topicId", "", "topicName", "", "cornerPic", "cornerHeight", "", "cornerWidth", "backgroundPic", "backgroundPicJumpUrl", RemoteMessageConst.Notification.PRIORITY, "description", XStateConstants.KEY_PV, "uv", "createTime", "official", "", "status", "buttonIcon", "buttonJumpUrl", "descriptionColorHex", "actType", "pageBgColor", "actRuleImg", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActRuleImg", "()Ljava/lang/String;", "getActType", "getBackgroundPic", "getBackgroundPicJumpUrl", "getButtonIcon", "getButtonJumpUrl", "getCornerHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCornerPic", "getCornerWidth", "getCreateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDescription", "getDescriptionColorHex", "getOfficial", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPageBgColor", "getPriority", "getPv", "getStatus", "getTopicId", "getTopicName", "getUv", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/SpTopicInfo;", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SpTopicInfo {

    @Nullable
    private final String actRuleImg;

    @Nullable
    private final String actType;

    @Nullable
    private final String backgroundPic;

    @Nullable
    private final String backgroundPicJumpUrl;

    @Nullable
    private final String buttonIcon;

    @Nullable
    private final String buttonJumpUrl;

    @Nullable
    private final Integer cornerHeight;

    @Nullable
    private final String cornerPic;

    @Nullable
    private final Integer cornerWidth;

    @Nullable
    private final Long createTime;

    @Nullable
    private final String description;

    @Nullable
    private final String descriptionColorHex;

    @Nullable
    private final Boolean official;

    @Nullable
    private final String pageBgColor;

    @Nullable
    private final Integer priority;

    @Nullable
    private final Integer pv;

    @Nullable
    private final String status;

    @Nullable
    private final Long topicId;

    @Nullable
    private final String topicName;

    @Nullable
    private final Integer uv;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getTopicId() {
        return this.topicId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getPv() {
        return this.pv;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getUv() {
        return this.uv;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getCreateTime() {
        return this.createTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getOfficial() {
        return this.official;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getButtonIcon() {
        return this.buttonIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getButtonJumpUrl() {
        return this.buttonJumpUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getDescriptionColorHex() {
        return this.descriptionColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getActType() {
        return this.actType;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPageBgColor() {
        return this.pageBgColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTopicName() {
        return this.topicName;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getActRuleImg() {
        return this.actRuleImg;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCornerPic() {
        return this.cornerPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getCornerHeight() {
        return this.cornerHeight;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCornerWidth() {
        return this.cornerWidth;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundPic() {
        return this.backgroundPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundPicJumpUrl() {
        return this.backgroundPicJumpUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final SpTopicInfo copy(@Nullable Long topicId, @Nullable String topicName, @Nullable String cornerPic, @Nullable Integer cornerHeight, @Nullable Integer cornerWidth, @Nullable String backgroundPic, @Nullable String backgroundPicJumpUrl, @Nullable Integer priority, @Nullable String description, @Nullable Integer pv, @Nullable Integer uv, @Nullable Long createTime, @Nullable Boolean official, @Nullable String status, @Nullable String buttonIcon, @Nullable String buttonJumpUrl, @Nullable String descriptionColorHex, @Nullable String actType, @Nullable String pageBgColor, @Nullable String actRuleImg) {
        return new SpTopicInfo(topicId, topicName, cornerPic, cornerHeight, cornerWidth, backgroundPic, backgroundPicJumpUrl, priority, description, pv, uv, createTime, official, status, buttonIcon, buttonJumpUrl, descriptionColorHex, actType, pageBgColor, actRuleImg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpTopicInfo)) {
            return false;
        }
        SpTopicInfo spTopicInfo = (SpTopicInfo) other;
        return Intrinsics.areEqual(this.topicId, spTopicInfo.topicId) && Intrinsics.areEqual(this.topicName, spTopicInfo.topicName) && Intrinsics.areEqual(this.cornerPic, spTopicInfo.cornerPic) && Intrinsics.areEqual(this.cornerHeight, spTopicInfo.cornerHeight) && Intrinsics.areEqual(this.cornerWidth, spTopicInfo.cornerWidth) && Intrinsics.areEqual(this.backgroundPic, spTopicInfo.backgroundPic) && Intrinsics.areEqual(this.backgroundPicJumpUrl, spTopicInfo.backgroundPicJumpUrl) && Intrinsics.areEqual(this.priority, spTopicInfo.priority) && Intrinsics.areEqual(this.description, spTopicInfo.description) && Intrinsics.areEqual(this.pv, spTopicInfo.pv) && Intrinsics.areEqual(this.uv, spTopicInfo.uv) && Intrinsics.areEqual(this.createTime, spTopicInfo.createTime) && Intrinsics.areEqual(this.official, spTopicInfo.official) && Intrinsics.areEqual(this.status, spTopicInfo.status) && Intrinsics.areEqual(this.buttonIcon, spTopicInfo.buttonIcon) && Intrinsics.areEqual(this.buttonJumpUrl, spTopicInfo.buttonJumpUrl) && Intrinsics.areEqual(this.descriptionColorHex, spTopicInfo.descriptionColorHex) && Intrinsics.areEqual(this.actType, spTopicInfo.actType) && Intrinsics.areEqual(this.pageBgColor, spTopicInfo.pageBgColor) && Intrinsics.areEqual(this.actRuleImg, spTopicInfo.actRuleImg);
    }

    public int hashCode() {
        Long l = this.topicId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.topicName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cornerPic;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.cornerHeight;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.cornerWidth;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.backgroundPic;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundPicJumpUrl;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.priority;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num4 = this.pv;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.uv;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Long l2 = this.createTime;
        int iHashCode12 = (iHashCode11 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.official;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.status;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.buttonIcon;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.buttonJumpUrl;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.descriptionColorHex;
        int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.actType;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.pageBgColor;
        int iHashCode19 = (iHashCode18 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.actRuleImg;
        return iHashCode19 + (str12 != null ? str12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SpTopicInfo(topicId=" + this.topicId + ", topicName=" + this.topicName + ", cornerPic=" + this.cornerPic + ", cornerHeight=" + this.cornerHeight + ", cornerWidth=" + this.cornerWidth + ", backgroundPic=" + this.backgroundPic + ", backgroundPicJumpUrl=" + this.backgroundPicJumpUrl + ", priority=" + this.priority + ", description=" + this.description + ", pv=" + this.pv + ", uv=" + this.uv + ", createTime=" + this.createTime + ", official=" + this.official + ", status=" + this.status + ", buttonIcon=" + this.buttonIcon + ", buttonJumpUrl=" + this.buttonJumpUrl + ", descriptionColorHex=" + this.descriptionColorHex + ", actType=" + this.actType + ", pageBgColor=" + this.pageBgColor + ", actRuleImg=" + this.actRuleImg + DinamicTokenizer.TokenRPR;
    }

    public SpTopicInfo(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable String str3, @Nullable String str4, @Nullable Integer num3, @Nullable String str5, @Nullable Integer num4, @Nullable Integer num5, @Nullable Long l2, @Nullable Boolean bool, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        this.topicId = l;
        this.topicName = str;
        this.cornerPic = str2;
        this.cornerHeight = num;
        this.cornerWidth = num2;
        this.backgroundPic = str3;
        this.backgroundPicJumpUrl = str4;
        this.priority = num3;
        this.description = str5;
        this.pv = num4;
        this.uv = num5;
        this.createTime = l2;
        this.official = bool;
        this.status = str6;
        this.buttonIcon = str7;
        this.buttonJumpUrl = str8;
        this.descriptionColorHex = str9;
        this.actType = str10;
        this.pageBgColor = str11;
        this.actRuleImg = str12;
    }

    @Nullable
    public final Long getTopicId() {
        return this.topicId;
    }

    @Nullable
    public final String getTopicName() {
        return this.topicName;
    }

    @Nullable
    public final String getCornerPic() {
        return this.cornerPic;
    }

    @Nullable
    public final Integer getCornerHeight() {
        return this.cornerHeight;
    }

    @Nullable
    public final Integer getCornerWidth() {
        return this.cornerWidth;
    }

    @Nullable
    public final String getBackgroundPic() {
        return this.backgroundPic;
    }

    @Nullable
    public final String getBackgroundPicJumpUrl() {
        return this.backgroundPicJumpUrl;
    }

    @Nullable
    public final Integer getPriority() {
        return this.priority;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Integer getPv() {
        return this.pv;
    }

    @Nullable
    public final Integer getUv() {
        return this.uv;
    }

    @Nullable
    public final Long getCreateTime() {
        return this.createTime;
    }

    @Nullable
    public final Boolean getOfficial() {
        return this.official;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getButtonIcon() {
        return this.buttonIcon;
    }

    @Nullable
    public final String getButtonJumpUrl() {
        return this.buttonJumpUrl;
    }

    @Nullable
    public final String getDescriptionColorHex() {
        return this.descriptionColorHex;
    }

    @Nullable
    public final String getActType() {
        return this.actType;
    }

    @Nullable
    public final String getPageBgColor() {
        return this.pageBgColor;
    }

    @Nullable
    public final String getActRuleImg() {
        return this.actRuleImg;
    }
}
