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

/* JADX INFO: compiled from: AIPostRequest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b<\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0014J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010B\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010$J\t\u0010E\u001a\u00020\bHÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003J¬\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010LJ\u0013\u0010M\u001a\u00020\u00122\b\u0010N\u001a\u0004\u0018\u00010OHÖ\u0003J\t\u0010P\u001a\u00020\u0003HÖ\u0001J\t\u0010Q\u001a\u00020\bHÖ\u0001R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0016\"\u0004\b)\u0010\u0018R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b,\u0010$\"\u0004\b-\u0010&R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001a\"\u0004\b/\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010\u001cR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b7\u0010$\"\u0004\b8\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001a\"\u0004\b:\u0010\u001cR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001a\"\u0004\b<\u0010\u001c¨\u0006R"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/AIPostRequest;", "Lcom/tmall/campus/community/post/bean/PostRequest;", "bizType", "", "category", "", "subCategory", "aiKeywords", "", "aiCategory", "aiCategoryName", "title", "content", "ossKeys", "campusAreaId", "customCategory", "topicTags", "sameCampusVisible", "", "extra", "(IJLjava/lang/Long;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAiCategory", "()J", "setAiCategory", "(J)V", "getAiCategoryName", "()Ljava/lang/String;", "setAiCategoryName", "(Ljava/lang/String;)V", "getAiKeywords", "setAiKeywords", "getBizType", "()I", "setBizType", "(I)V", "getCampusAreaId", "()Ljava/lang/Long;", "setCampusAreaId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getCategory", "setCategory", "getContent", "setContent", "getCustomCategory", "setCustomCategory", "getExtra", "setExtra", "getOssKeys", "setOssKeys", "getSameCampusVisible", "()Ljava/lang/Boolean;", "setSameCampusVisible", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSubCategory", "setSubCategory", "getTitle", C3793d.f5684o, "getTopicTags", "setTopicTags", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IJLjava/lang/Long;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/AIPostRequest;", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIPostRequest extends PostRequest {
    private long aiCategory;

    @Nullable
    private String aiCategoryName;

    @NotNull
    private String aiKeywords;
    private int bizType;

    @Nullable
    private Long campusAreaId;
    private long category;

    @NotNull
    private String content;

    @Nullable
    private Long customCategory;

    @Nullable
    private String extra;

    @Nullable
    private String ossKeys;

    @Nullable
    private Boolean sameCampusVisible;

    @Nullable
    private Long subCategory;

    @Nullable
    private String title;

    @Nullable
    private String topicTags;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBizType() {
        return this.bizType;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getCampusAreaId() {
        return this.campusAreaId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getCustomCategory() {
        return this.customCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTopicTags() {
        return this.topicTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getSameCampusVisible() {
        return this.sameCampusVisible;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getExtra() {
        return this.extra;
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

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAiKeywords() {
        return this.aiKeywords;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getAiCategory() {
        return this.aiCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAiCategoryName() {
        return this.aiCategoryName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOssKeys() {
        return this.ossKeys;
    }

    @NotNull
    public final AIPostRequest copy(int bizType, long category, @Nullable Long subCategory, @NotNull String aiKeywords, long aiCategory, @Nullable String aiCategoryName, @Nullable String title, @NotNull String content, @Nullable String ossKeys, @Nullable Long campusAreaId, @Nullable Long customCategory, @Nullable String topicTags, @Nullable Boolean sameCampusVisible, @Nullable String extra) {
        Intrinsics.checkNotNullParameter(aiKeywords, "aiKeywords");
        Intrinsics.checkNotNullParameter(content, "content");
        return new AIPostRequest(bizType, category, subCategory, aiKeywords, aiCategory, aiCategoryName, title, content, ossKeys, campusAreaId, customCategory, topicTags, sameCampusVisible, extra);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIPostRequest)) {
            return false;
        }
        AIPostRequest aIPostRequest = (AIPostRequest) other;
        return this.bizType == aIPostRequest.bizType && this.category == aIPostRequest.category && Intrinsics.areEqual(this.subCategory, aIPostRequest.subCategory) && Intrinsics.areEqual(this.aiKeywords, aIPostRequest.aiKeywords) && this.aiCategory == aIPostRequest.aiCategory && Intrinsics.areEqual(this.aiCategoryName, aIPostRequest.aiCategoryName) && Intrinsics.areEqual(this.title, aIPostRequest.title) && Intrinsics.areEqual(this.content, aIPostRequest.content) && Intrinsics.areEqual(this.ossKeys, aIPostRequest.ossKeys) && Intrinsics.areEqual(this.campusAreaId, aIPostRequest.campusAreaId) && Intrinsics.areEqual(this.customCategory, aIPostRequest.customCategory) && Intrinsics.areEqual(this.topicTags, aIPostRequest.topicTags) && Intrinsics.areEqual(this.sameCampusVisible, aIPostRequest.sameCampusVisible) && Intrinsics.areEqual(this.extra, aIPostRequest.extra);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.bizType) * 31) + Long.hashCode(this.category)) * 31;
        Long l = this.subCategory;
        int iHashCode2 = (((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.aiKeywords.hashCode()) * 31) + Long.hashCode(this.aiCategory)) * 31;
        String str = this.aiCategoryName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.content.hashCode()) * 31;
        String str3 = this.ossKeys;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.campusAreaId;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.customCategory;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str4 = this.topicTags;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.sameCampusVisible;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.extra;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIPostRequest(bizType=" + this.bizType + ", category=" + this.category + ", subCategory=" + this.subCategory + ", aiKeywords=" + this.aiKeywords + ", aiCategory=" + this.aiCategory + ", aiCategoryName=" + this.aiCategoryName + ", title=" + this.title + ", content=" + this.content + ", ossKeys=" + this.ossKeys + ", campusAreaId=" + this.campusAreaId + ", customCategory=" + this.customCategory + ", topicTags=" + this.topicTags + ", sameCampusVisible=" + this.sameCampusVisible + ", extra=" + this.extra + DinamicTokenizer.TokenRPR;
    }

    public /* synthetic */ AIPostRequest(int i, long j, Long l, String str, long j2, String str2, String str3, String str4, String str5, Long l2, Long l3, String str6, Boolean bool, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, j, l, str, j2, str2, str3, str4, str5, l2, l3, str6, bool, str7);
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

    @NotNull
    public final String getAiKeywords() {
        return this.aiKeywords;
    }

    public final void setAiKeywords(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aiKeywords = str;
    }

    public final long getAiCategory() {
        return this.aiCategory;
    }

    public final void setAiCategory(long j) {
        this.aiCategory = j;
    }

    @Nullable
    public final String getAiCategoryName() {
        return this.aiCategoryName;
    }

    public final void setAiCategoryName(@Nullable String str) {
        this.aiCategoryName = str;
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
    public final Long getCustomCategory() {
        return this.customCategory;
    }

    public final void setCustomCategory(@Nullable Long l) {
        this.customCategory = l;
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
    public final String getExtra() {
        return this.extra;
    }

    public final void setExtra(@Nullable String str) {
        this.extra = str;
    }

    public AIPostRequest(int i, long j, @Nullable Long l, @NotNull String aiKeywords, long j2, @Nullable String str, @Nullable String str2, @NotNull String content, @Nullable String str3, @Nullable Long l2, @Nullable Long l3, @Nullable String str4, @Nullable Boolean bool, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(aiKeywords, "aiKeywords");
        Intrinsics.checkNotNullParameter(content, "content");
        this.bizType = i;
        this.category = j;
        this.subCategory = l;
        this.aiKeywords = aiKeywords;
        this.aiCategory = j2;
        this.aiCategoryName = str;
        this.title = str2;
        this.content = content;
        this.ossKeys = str3;
        this.campusAreaId = l2;
        this.customCategory = l3;
        this.topicTags = str4;
        this.sameCampusVisible = bool;
        this.extra = str5;
    }
}
