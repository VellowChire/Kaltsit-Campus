package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomPostRequest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\bM\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0017J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010M\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010P\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010S\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010U\u001a\u00020\bHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010X\u001a\u0004\u0018\u00010\bHÆ\u0003JÔ\u0001\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010ZJ\u0013\u0010[\u001a\u00020\u000f2\b\u0010\\\u001a\u0004\u0018\u00010]HÖ\u0003J\t\u0010^\u001a\u00020\u0003HÖ\u0001J\t\u0010_\u001a\u00020\bHÖ\u0001R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b\u0015\u00100\"\u0004\b1\u00102R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010+\"\u0004\b5\u0010-R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010+\"\u0004\b7\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010+\"\u0004\b9\u0010-R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010+\"\u0004\b;\u0010-R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b<\u00100\"\u0004\b=\u00102R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010$R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010+\"\u0004\bA\u0010-R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010+\"\u0004\bC\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010+\"\u0004\bE\u0010-R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010+\"\u0004\bG\u0010-¨\u0006`"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/CustomPostRequest;", "Lcom/tmall/campus/community/post/bean/PostRequest;", "bizType", "", "category", "", "subCategory", "threeLevelClassification", "", "title", "content", "ossKeys", "campusAreaId", "topicTags", "sameCampusVisible", "", "vote", "linkTags", "aiPhotoStyleId", "extra", "paidContent", "isVoicePost", "mentionList", "(IJLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAiPhotoStyleId", "()Ljava/lang/Integer;", "setAiPhotoStyleId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBizType", "()I", "setBizType", "(I)V", "getCampusAreaId", "()Ljava/lang/Long;", "setCampusAreaId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getCategory", "()J", "setCategory", "(J)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getExtra", "setExtra", "()Ljava/lang/Boolean;", "setVoicePost", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getLinkTags", "setLinkTags", "getMentionList", "setMentionList", "getOssKeys", "setOssKeys", "getPaidContent", "setPaidContent", "getSameCampusVisible", "setSameCampusVisible", "getSubCategory", "setSubCategory", "getThreeLevelClassification", "setThreeLevelClassification", "getTitle", C3793d.f5684o, "getTopicTags", "setTopicTags", "getVote", "setVote", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IJLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/CustomPostRequest;", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CustomPostRequest extends PostRequest {

    @Nullable
    private Integer aiPhotoStyleId;
    private int bizType;

    @Nullable
    private Long campusAreaId;
    private long category;

    @NotNull
    private String content;

    @Nullable
    private String extra;

    @Nullable
    private Boolean isVoicePost;

    @Nullable
    private String linkTags;

    @Nullable
    private String mentionList;

    @Nullable
    private String ossKeys;

    @Nullable
    private String paidContent;

    @Nullable
    private Boolean sameCampusVisible;

    @Nullable
    private Long subCategory;

    @Nullable
    private String threeLevelClassification;

    @Nullable
    private String title;

    @Nullable
    private String topicTags;

    @Nullable
    private String vote;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBizType() {
        return this.bizType;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getSameCampusVisible() {
        return this.sameCampusVisible;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVote() {
        return this.vote;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLinkTags() {
        return this.linkTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getAiPhotoStyleId() {
        return this.aiPhotoStyleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPaidContent() {
        return this.paidContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getIsVoicePost() {
        return this.isVoicePost;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getMentionList() {
        return this.mentionList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getSubCategory() {
        return this.subCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThreeLevelClassification() {
        return this.threeLevelClassification;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOssKeys() {
        return this.ossKeys;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getCampusAreaId() {
        return this.campusAreaId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTopicTags() {
        return this.topicTags;
    }

    @NotNull
    public final CustomPostRequest copy(int bizType, long category, @Nullable Long subCategory, @Nullable String threeLevelClassification, @Nullable String title, @NotNull String content, @Nullable String ossKeys, @Nullable Long campusAreaId, @Nullable String topicTags, @Nullable Boolean sameCampusVisible, @Nullable String vote, @Nullable String linkTags, @Nullable Integer aiPhotoStyleId, @Nullable String extra, @Nullable String paidContent, @Nullable Boolean isVoicePost, @Nullable String mentionList) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new CustomPostRequest(bizType, category, subCategory, threeLevelClassification, title, content, ossKeys, campusAreaId, topicTags, sameCampusVisible, vote, linkTags, aiPhotoStyleId, extra, paidContent, isVoicePost, mentionList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomPostRequest)) {
            return false;
        }
        CustomPostRequest customPostRequest = (CustomPostRequest) other;
        return this.bizType == customPostRequest.bizType && this.category == customPostRequest.category && Intrinsics.areEqual(this.subCategory, customPostRequest.subCategory) && Intrinsics.areEqual(this.threeLevelClassification, customPostRequest.threeLevelClassification) && Intrinsics.areEqual(this.title, customPostRequest.title) && Intrinsics.areEqual(this.content, customPostRequest.content) && Intrinsics.areEqual(this.ossKeys, customPostRequest.ossKeys) && Intrinsics.areEqual(this.campusAreaId, customPostRequest.campusAreaId) && Intrinsics.areEqual(this.topicTags, customPostRequest.topicTags) && Intrinsics.areEqual(this.sameCampusVisible, customPostRequest.sameCampusVisible) && Intrinsics.areEqual(this.vote, customPostRequest.vote) && Intrinsics.areEqual(this.linkTags, customPostRequest.linkTags) && Intrinsics.areEqual(this.aiPhotoStyleId, customPostRequest.aiPhotoStyleId) && Intrinsics.areEqual(this.extra, customPostRequest.extra) && Intrinsics.areEqual(this.paidContent, customPostRequest.paidContent) && Intrinsics.areEqual(this.isVoicePost, customPostRequest.isVoicePost) && Intrinsics.areEqual(this.mentionList, customPostRequest.mentionList);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.bizType) * 31) + Long.hashCode(this.category)) * 31;
        Long l = this.subCategory;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.threeLevelClassification;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.content.hashCode()) * 31;
        String str3 = this.ossKeys;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.campusAreaId;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.topicTags;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.sameCampusVisible;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.vote;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.linkTags;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.aiPhotoStyleId;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.extra;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.paidContent;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool2 = this.isVoicePost;
        int iHashCode14 = (iHashCode13 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str9 = this.mentionList;
        return iHashCode14 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CustomPostRequest(bizType=" + this.bizType + ", category=" + this.category + ", subCategory=" + this.subCategory + ", threeLevelClassification=" + this.threeLevelClassification + ", title=" + this.title + ", content=" + this.content + ", ossKeys=" + this.ossKeys + ", campusAreaId=" + this.campusAreaId + ", topicTags=" + this.topicTags + ", sameCampusVisible=" + this.sameCampusVisible + ", vote=" + this.vote + ", linkTags=" + this.linkTags + ", aiPhotoStyleId=" + this.aiPhotoStyleId + ", extra=" + this.extra + ", paidContent=" + this.paidContent + ", isVoicePost=" + this.isVoicePost + ", mentionList=" + this.mentionList + DinamicTokenizer.TokenRPR;
    }

    public final int getBizType() {
        return this.bizType;
    }

    public final void setBizType(int i) {
        this.bizType = i;
    }

    public final long getCategory() {
        return this.category;
    }

    public final void setCategory(long j) {
        this.category = j;
    }

    @Nullable
    public final Long getSubCategory() {
        return this.subCategory;
    }

    public final void setSubCategory(@Nullable Long l) {
        this.subCategory = l;
    }

    @Nullable
    public final String getThreeLevelClassification() {
        return this.threeLevelClassification;
    }

    public final void setThreeLevelClassification(@Nullable String str) {
        this.threeLevelClassification = str;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    @Nullable
    public final String getOssKeys() {
        return this.ossKeys;
    }

    public final void setOssKeys(@Nullable String str) {
        this.ossKeys = str;
    }

    @Nullable
    public final Long getCampusAreaId() {
        return this.campusAreaId;
    }

    public final void setCampusAreaId(@Nullable Long l) {
        this.campusAreaId = l;
    }

    @Nullable
    public final String getTopicTags() {
        return this.topicTags;
    }

    public final void setTopicTags(@Nullable String str) {
        this.topicTags = str;
    }

    @Nullable
    public final Boolean getSameCampusVisible() {
        return this.sameCampusVisible;
    }

    public final void setSameCampusVisible(@Nullable Boolean bool) {
        this.sameCampusVisible = bool;
    }

    @Nullable
    public final String getVote() {
        return this.vote;
    }

    public final void setVote(@Nullable String str) {
        this.vote = str;
    }

    @Nullable
    public final String getLinkTags() {
        return this.linkTags;
    }

    public final void setLinkTags(@Nullable String str) {
        this.linkTags = str;
    }

    @Nullable
    public final Integer getAiPhotoStyleId() {
        return this.aiPhotoStyleId;
    }

    public final void setAiPhotoStyleId(@Nullable Integer num) {
        this.aiPhotoStyleId = num;
    }

    @Nullable
    public final String getExtra() {
        return this.extra;
    }

    public final void setExtra(@Nullable String str) {
        this.extra = str;
    }

    @Nullable
    public final String getPaidContent() {
        return this.paidContent;
    }

    public final void setPaidContent(@Nullable String str) {
        this.paidContent = str;
    }

    public /* synthetic */ CustomPostRequest(int i, long j, Long l, String str, String str2, String str3, String str4, Long l2, String str5, Boolean bool, String str6, String str7, Integer num, String str8, String str9, Boolean bool2, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, j, l, str, str2, str3, str4, l2, str5, bool, str6, str7, num, str8, str9, (i2 & 32768) != 0 ? Boolean.FALSE : bool2, (i2 & 65536) != 0 ? null : str10);
    }

    @Nullable
    public final Boolean isVoicePost() {
        return this.isVoicePost;
    }

    public final void setVoicePost(@Nullable Boolean bool) {
        this.isVoicePost = bool;
    }

    @Nullable
    public final String getMentionList() {
        return this.mentionList;
    }

    public final void setMentionList(@Nullable String str) {
        this.mentionList = str;
    }

    public CustomPostRequest(int i, long j, @Nullable Long l, @Nullable String str, @Nullable String str2, @NotNull String content, @Nullable String str3, @Nullable Long l2, @Nullable String str4, @Nullable Boolean bool, @Nullable String str5, @Nullable String str6, @Nullable Integer num, @Nullable String str7, @Nullable String str8, @Nullable Boolean bool2, @Nullable String str9) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.bizType = i;
        this.category = j;
        this.subCategory = l;
        this.threeLevelClassification = str;
        this.title = str2;
        this.content = content;
        this.ossKeys = str3;
        this.campusAreaId = l2;
        this.topicTags = str4;
        this.sameCampusVisible = bool;
        this.vote = str5;
        this.linkTags = str6;
        this.aiPhotoStyleId = num;
        this.extra = str7;
        this.paidContent = str8;
        this.isVoicePost = bool2;
        this.mentionList = str9;
    }
}
