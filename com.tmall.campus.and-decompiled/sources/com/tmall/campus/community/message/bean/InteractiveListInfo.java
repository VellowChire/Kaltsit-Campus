package com.tmall.campus.community.message.bean;

import androidx.annotation.Keep;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InteractiveListInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b7\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u000fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010&J\t\u0010<\u001a\u00020\u000fHÆ\u0003J\t\u0010=\u001a\u00020\u000fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÔ\u0001\u0010G\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0002\u0010HJ\u0013\u0010I\u001a\u00020\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\u0006HÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0019\"\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010 R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b\u0012\u0010&\"\u0004\b'\u0010(R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0019R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0019¨\u0006M"}, m86443d2 = {"Lcom/tmall/campus/community/message/bean/InteractiveListInfo;", "", "avatar", "", "nickname", ArticleInfo.USER_SEX, "", "campus", "actionText", "highLightText", "postImage", "postContent", "referencePostContent", "timeStr", "isDelete", "", "postId", "userId", "isPraise", "isCommentDelete", "byAI", "originComment", "Lcom/tmall/campus/community/message/bean/CommentWrapperInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZZLcom/tmall/campus/community/message/bean/CommentWrapperInfo;)V", "getActionText", "()Ljava/lang/String;", "authStatus", "getAuthStatus", "setAuthStatus", "(Ljava/lang/String;)V", "getAvatar", "getByAI", "()Z", "getCampus", "followedStatus", "getFollowedStatus", "setFollowedStatus", "getHighLightText", "()Ljava/lang/Boolean;", "setPraise", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getNickname", "getOriginComment", "()Lcom/tmall/campus/community/message/bean/CommentWrapperInfo;", "getPostContent", "getPostId", "getPostImage", "getReferencePostContent", "getSex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTimeStr", "getUserId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZZLcom/tmall/campus/community/message/bean/CommentWrapperInfo;)Lcom/tmall/campus/community/message/bean/InteractiveListInfo;", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class InteractiveListInfo {

    @Nullable
    private final String actionText;

    @Nullable
    private String authStatus;

    @Nullable
    private final String avatar;
    private final boolean byAI;

    @Nullable
    private final String campus;

    @Nullable
    private String followedStatus;

    @Nullable
    private final String highLightText;
    private final boolean isCommentDelete;
    private final boolean isDelete;

    @Nullable
    private Boolean isPraise;

    @Nullable
    private final String nickname;

    @Nullable
    private final CommentWrapperInfo originComment;

    @Nullable
    private final String postContent;

    @Nullable
    private final String postId;

    @Nullable
    private final String postImage;

    @Nullable
    private final String referencePostContent;

    @Nullable
    private final Integer sex;

    @Nullable
    private final String timeStr;

    @Nullable
    private final String userId;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTimeStr() {
        return this.timeStr;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsDelete() {
        return this.isDelete;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPostId() {
        return this.postId;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getIsPraise() {
        return this.isPraise;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsCommentDelete() {
        return this.isCommentDelete;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getByAI() {
        return this.byAI;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CommentWrapperInfo getOriginComment() {
        return this.originComment;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSex() {
        return this.sex;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCampus() {
        return this.campus;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getActionText() {
        return this.actionText;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHighLightText() {
        return this.highLightText;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPostImage() {
        return this.postImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPostContent() {
        return this.postContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getReferencePostContent() {
        return this.referencePostContent;
    }

    @NotNull
    public final InteractiveListInfo copy(@Nullable String avatar, @Nullable String nickname, @Nullable Integer sex, @Nullable String campus, @Nullable String actionText, @Nullable String highLightText, @Nullable String postImage, @Nullable String postContent, @Nullable String referencePostContent, @Nullable String timeStr, boolean isDelete, @Nullable String postId, @Nullable String userId, @Nullable Boolean isPraise, boolean isCommentDelete, boolean byAI, @Nullable CommentWrapperInfo originComment) {
        return new InteractiveListInfo(avatar, nickname, sex, campus, actionText, highLightText, postImage, postContent, referencePostContent, timeStr, isDelete, postId, userId, isPraise, isCommentDelete, byAI, originComment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractiveListInfo)) {
            return false;
        }
        InteractiveListInfo interactiveListInfo = (InteractiveListInfo) other;
        return Intrinsics.areEqual(this.avatar, interactiveListInfo.avatar) && Intrinsics.areEqual(this.nickname, interactiveListInfo.nickname) && Intrinsics.areEqual(this.sex, interactiveListInfo.sex) && Intrinsics.areEqual(this.campus, interactiveListInfo.campus) && Intrinsics.areEqual(this.actionText, interactiveListInfo.actionText) && Intrinsics.areEqual(this.highLightText, interactiveListInfo.highLightText) && Intrinsics.areEqual(this.postImage, interactiveListInfo.postImage) && Intrinsics.areEqual(this.postContent, interactiveListInfo.postContent) && Intrinsics.areEqual(this.referencePostContent, interactiveListInfo.referencePostContent) && Intrinsics.areEqual(this.timeStr, interactiveListInfo.timeStr) && this.isDelete == interactiveListInfo.isDelete && Intrinsics.areEqual(this.postId, interactiveListInfo.postId) && Intrinsics.areEqual(this.userId, interactiveListInfo.userId) && Intrinsics.areEqual(this.isPraise, interactiveListInfo.isPraise) && this.isCommentDelete == interactiveListInfo.isCommentDelete && this.byAI == interactiveListInfo.byAI && Intrinsics.areEqual(this.originComment, interactiveListInfo.originComment);
    }

    public int hashCode() {
        String str = this.avatar;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickname;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.sex;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.campus;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.actionText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.highLightText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.postImage;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.postContent;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.referencePostContent;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.timeStr;
        int iHashCode10 = (((iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31) + Boolean.hashCode(this.isDelete)) * 31;
        String str10 = this.postId;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.userId;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool = this.isPraise;
        int iHashCode13 = (((((iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.isCommentDelete)) * 31) + Boolean.hashCode(this.byAI)) * 31;
        CommentWrapperInfo commentWrapperInfo = this.originComment;
        return iHashCode13 + (commentWrapperInfo != null ? commentWrapperInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InteractiveListInfo(avatar=" + this.avatar + ", nickname=" + this.nickname + ", sex=" + this.sex + ", campus=" + this.campus + ", actionText=" + this.actionText + ", highLightText=" + this.highLightText + ", postImage=" + this.postImage + ", postContent=" + this.postContent + ", referencePostContent=" + this.referencePostContent + ", timeStr=" + this.timeStr + ", isDelete=" + this.isDelete + ", postId=" + this.postId + ", userId=" + this.userId + ", isPraise=" + this.isPraise + ", isCommentDelete=" + this.isCommentDelete + ", byAI=" + this.byAI + ", originComment=" + this.originComment + DinamicTokenizer.TokenRPR;
    }

    public InteractiveListInfo(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, boolean z, @Nullable String str10, @Nullable String str11, @Nullable Boolean bool, boolean z2, boolean z3, @Nullable CommentWrapperInfo commentWrapperInfo) {
        this.avatar = str;
        this.nickname = str2;
        this.sex = num;
        this.campus = str3;
        this.actionText = str4;
        this.highLightText = str5;
        this.postImage = str6;
        this.postContent = str7;
        this.referencePostContent = str8;
        this.timeStr = str9;
        this.isDelete = z;
        this.postId = str10;
        this.userId = str11;
        this.isPraise = bool;
        this.isCommentDelete = z2;
        this.byAI = z3;
        this.originComment = commentWrapperInfo;
    }

    @Nullable
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    public final Integer getSex() {
        return this.sex;
    }

    @Nullable
    public final String getCampus() {
        return this.campus;
    }

    @Nullable
    public final String getActionText() {
        return this.actionText;
    }

    @Nullable
    public final String getHighLightText() {
        return this.highLightText;
    }

    @Nullable
    public final String getPostImage() {
        return this.postImage;
    }

    @Nullable
    public final String getPostContent() {
        return this.postContent;
    }

    @Nullable
    public final String getReferencePostContent() {
        return this.referencePostContent;
    }

    @Nullable
    public final String getTimeStr() {
        return this.timeStr;
    }

    public final boolean isDelete() {
        return this.isDelete;
    }

    @Nullable
    public final String getPostId() {
        return this.postId;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    public final Boolean isPraise() {
        return this.isPraise;
    }

    public final void setPraise(@Nullable Boolean bool) {
        this.isPraise = bool;
    }

    public final boolean isCommentDelete() {
        return this.isCommentDelete;
    }

    public final boolean getByAI() {
        return this.byAI;
    }

    @Nullable
    public final CommentWrapperInfo getOriginComment() {
        return this.originComment;
    }

    @Nullable
    public final String getFollowedStatus() {
        return this.followedStatus;
    }

    public final void setFollowedStatus(@Nullable String str) {
        this.followedStatus = str;
    }

    @Nullable
    public final String getAuthStatus() {
        return this.authStatus;
    }

    public final void setAuthStatus(@Nullable String str) {
        this.authStatus = str;
    }
}
