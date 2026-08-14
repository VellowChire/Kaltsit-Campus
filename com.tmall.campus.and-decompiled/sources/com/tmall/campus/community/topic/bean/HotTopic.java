package com.tmall.campus.community.topic.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.xstate.util.XStateConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HotTopic.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b8\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bë\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010D\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¢\u0002\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010NJ\t\u0010O\u001a\u00020\u0018HÖ\u0001J\u0013\u0010P\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010SHÖ\u0003J\t\u0010T\u001a\u00020\u0018HÖ\u0001J\t\u0010U\u001a\u00020\u0003HÖ\u0001J\u0019\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001d¨\u0006["}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/HotTopic;", "Landroid/os/Parcelable;", "topicId", "", "topicName", "cornerPic", "cornerHeight", "cornerWidth", "backgroundPic", RemoteMessageConst.Notification.PRIORITY, "description", "descriptionColorHex", XStateConstants.KEY_PV, "uv", "createTime", "official", "status", "backgroundPicJumpUrl", "buttonIcon", "buttonJumpUrl", "actType", "pageBgColor", "actRuleImg", "actRuleImgHeight", "", "actRuleImgWidth", "actRulePageLink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getActRuleImg", "()Ljava/lang/String;", "getActRuleImgHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getActRuleImgWidth", "getActRulePageLink", "getActType", "getBackgroundPic", "getBackgroundPicJumpUrl", "getButtonIcon", "getButtonJumpUrl", "getCornerHeight", "getCornerPic", "getCornerWidth", "getCreateTime", "getDescription", "getDescriptionColorHex", "getOfficial", "getPageBgColor", "getPriority", "getPv", "getStatus", "getTopicId", "getTopicName", "getUv", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tmall/campus/community/topic/bean/HotTopic;", "describeContents", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class HotTopic implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HotTopic> CREATOR = new Creator();

    @Nullable
    private final String actRuleImg;

    @Nullable
    private final Integer actRuleImgHeight;

    @Nullable
    private final Integer actRuleImgWidth;

    @Nullable
    private final String actRulePageLink;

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
    private final String cornerHeight;

    @Nullable
    private final String cornerPic;

    @Nullable
    private final String cornerWidth;

    @Nullable
    private final String createTime;

    @Nullable
    private final String description;

    @Nullable
    private final String descriptionColorHex;

    @Nullable
    private final String official;

    @Nullable
    private final String pageBgColor;

    @Nullable
    private final String priority;

    @Nullable
    private final String pv;

    @Nullable
    private final String status;

    @Nullable
    private final String topicId;

    @Nullable
    private final String topicName;

    @Nullable
    private final String uv;

    /* JADX INFO: compiled from: HotTopic.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<HotTopic> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final HotTopic createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HotTopic(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final HotTopic[] newArray(int i) {
            return new HotTopic[i];
        }
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopicId() {
        return this.topicId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPv() {
        return this.pv;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUv() {
        return this.uv;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOfficial() {
        return this.official;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getBackgroundPicJumpUrl() {
        return this.backgroundPicJumpUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getButtonIcon() {
        return this.buttonIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getButtonJumpUrl() {
        return this.buttonJumpUrl;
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
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getActRuleImgHeight() {
        return this.actRuleImgHeight;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getActRuleImgWidth() {
        return this.actRuleImgWidth;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getActRulePageLink() {
        return this.actRulePageLink;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCornerPic() {
        return this.cornerPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCornerHeight() {
        return this.cornerHeight;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCornerWidth() {
        return this.cornerWidth;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundPic() {
        return this.backgroundPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPriority() {
        return this.priority;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDescriptionColorHex() {
        return this.descriptionColorHex;
    }

    @NotNull
    public final HotTopic copy(@Nullable String topicId, @Nullable String topicName, @Nullable String cornerPic, @Nullable String cornerHeight, @Nullable String cornerWidth, @Nullable String backgroundPic, @Nullable String priority, @Nullable String description, @Nullable String descriptionColorHex, @Nullable String pv, @Nullable String uv, @Nullable String createTime, @Nullable String official, @Nullable String status, @Nullable String backgroundPicJumpUrl, @Nullable String buttonIcon, @Nullable String buttonJumpUrl, @Nullable String actType, @Nullable String pageBgColor, @Nullable String actRuleImg, @Nullable Integer actRuleImgHeight, @Nullable Integer actRuleImgWidth, @Nullable String actRulePageLink) {
        return new HotTopic(topicId, topicName, cornerPic, cornerHeight, cornerWidth, backgroundPic, priority, description, descriptionColorHex, pv, uv, createTime, official, status, backgroundPicJumpUrl, buttonIcon, buttonJumpUrl, actType, pageBgColor, actRuleImg, actRuleImgHeight, actRuleImgWidth, actRulePageLink);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotTopic)) {
            return false;
        }
        HotTopic hotTopic = (HotTopic) other;
        return Intrinsics.areEqual(this.topicId, hotTopic.topicId) && Intrinsics.areEqual(this.topicName, hotTopic.topicName) && Intrinsics.areEqual(this.cornerPic, hotTopic.cornerPic) && Intrinsics.areEqual(this.cornerHeight, hotTopic.cornerHeight) && Intrinsics.areEqual(this.cornerWidth, hotTopic.cornerWidth) && Intrinsics.areEqual(this.backgroundPic, hotTopic.backgroundPic) && Intrinsics.areEqual(this.priority, hotTopic.priority) && Intrinsics.areEqual(this.description, hotTopic.description) && Intrinsics.areEqual(this.descriptionColorHex, hotTopic.descriptionColorHex) && Intrinsics.areEqual(this.pv, hotTopic.pv) && Intrinsics.areEqual(this.uv, hotTopic.uv) && Intrinsics.areEqual(this.createTime, hotTopic.createTime) && Intrinsics.areEqual(this.official, hotTopic.official) && Intrinsics.areEqual(this.status, hotTopic.status) && Intrinsics.areEqual(this.backgroundPicJumpUrl, hotTopic.backgroundPicJumpUrl) && Intrinsics.areEqual(this.buttonIcon, hotTopic.buttonIcon) && Intrinsics.areEqual(this.buttonJumpUrl, hotTopic.buttonJumpUrl) && Intrinsics.areEqual(this.actType, hotTopic.actType) && Intrinsics.areEqual(this.pageBgColor, hotTopic.pageBgColor) && Intrinsics.areEqual(this.actRuleImg, hotTopic.actRuleImg) && Intrinsics.areEqual(this.actRuleImgHeight, hotTopic.actRuleImgHeight) && Intrinsics.areEqual(this.actRuleImgWidth, hotTopic.actRuleImgWidth) && Intrinsics.areEqual(this.actRulePageLink, hotTopic.actRulePageLink);
    }

    public int hashCode() {
        String str = this.topicId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.topicName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cornerPic;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cornerHeight;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cornerWidth;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.backgroundPic;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.priority;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.description;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.descriptionColorHex;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.pv;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.uv;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.createTime;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.official;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.status;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.backgroundPicJumpUrl;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.buttonIcon;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.buttonJumpUrl;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.actType;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.pageBgColor;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.actRuleImg;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Integer num = this.actRuleImgHeight;
        int iHashCode21 = (iHashCode20 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.actRuleImgWidth;
        int iHashCode22 = (iHashCode21 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str21 = this.actRulePageLink;
        return iHashCode22 + (str21 != null ? str21.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HotTopic(topicId=" + this.topicId + ", topicName=" + this.topicName + ", cornerPic=" + this.cornerPic + ", cornerHeight=" + this.cornerHeight + ", cornerWidth=" + this.cornerWidth + ", backgroundPic=" + this.backgroundPic + ", priority=" + this.priority + ", description=" + this.description + ", descriptionColorHex=" + this.descriptionColorHex + ", pv=" + this.pv + ", uv=" + this.uv + ", createTime=" + this.createTime + ", official=" + this.official + ", status=" + this.status + ", backgroundPicJumpUrl=" + this.backgroundPicJumpUrl + ", buttonIcon=" + this.buttonIcon + ", buttonJumpUrl=" + this.buttonJumpUrl + ", actType=" + this.actType + ", pageBgColor=" + this.pageBgColor + ", actRuleImg=" + this.actRuleImg + ", actRuleImgHeight=" + this.actRuleImgHeight + ", actRuleImgWidth=" + this.actRuleImgWidth + ", actRulePageLink=" + this.actRulePageLink + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.topicId);
        parcel.writeString(this.topicName);
        parcel.writeString(this.cornerPic);
        parcel.writeString(this.cornerHeight);
        parcel.writeString(this.cornerWidth);
        parcel.writeString(this.backgroundPic);
        parcel.writeString(this.priority);
        parcel.writeString(this.description);
        parcel.writeString(this.descriptionColorHex);
        parcel.writeString(this.pv);
        parcel.writeString(this.uv);
        parcel.writeString(this.createTime);
        parcel.writeString(this.official);
        parcel.writeString(this.status);
        parcel.writeString(this.backgroundPicJumpUrl);
        parcel.writeString(this.buttonIcon);
        parcel.writeString(this.buttonJumpUrl);
        parcel.writeString(this.actType);
        parcel.writeString(this.pageBgColor);
        parcel.writeString(this.actRuleImg);
        Integer num = this.actRuleImgHeight;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.actRuleImgWidth;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.actRulePageLink);
    }

    public HotTopic(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable Integer num, @Nullable Integer num2, @Nullable String str21) {
        this.topicId = str;
        this.topicName = str2;
        this.cornerPic = str3;
        this.cornerHeight = str4;
        this.cornerWidth = str5;
        this.backgroundPic = str6;
        this.priority = str7;
        this.description = str8;
        this.descriptionColorHex = str9;
        this.pv = str10;
        this.uv = str11;
        this.createTime = str12;
        this.official = str13;
        this.status = str14;
        this.backgroundPicJumpUrl = str15;
        this.buttonIcon = str16;
        this.buttonJumpUrl = str17;
        this.actType = str18;
        this.pageBgColor = str19;
        this.actRuleImg = str20;
        this.actRuleImgHeight = num;
        this.actRuleImgWidth = num2;
        this.actRulePageLink = str21;
    }

    @Nullable
    public final String getTopicId() {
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
    public final String getCornerHeight() {
        return this.cornerHeight;
    }

    @Nullable
    public final String getCornerWidth() {
        return this.cornerWidth;
    }

    @Nullable
    public final String getBackgroundPic() {
        return this.backgroundPic;
    }

    @Nullable
    public final String getPriority() {
        return this.priority;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getDescriptionColorHex() {
        return this.descriptionColorHex;
    }

    @Nullable
    public final String getPv() {
        return this.pv;
    }

    @Nullable
    public final String getUv() {
        return this.uv;
    }

    @Nullable
    public final String getCreateTime() {
        return this.createTime;
    }

    @Nullable
    public final String getOfficial() {
        return this.official;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getBackgroundPicJumpUrl() {
        return this.backgroundPicJumpUrl;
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

    @Nullable
    public final Integer getActRuleImgHeight() {
        return this.actRuleImgHeight;
    }

    @Nullable
    public final Integer getActRuleImgWidth() {
        return this.actRuleImgWidth;
    }

    @Nullable
    public final String getActRulePageLink() {
        return this.actRulePageLink;
    }
}
