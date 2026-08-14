package com.tmall.campus.community.message.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentWrapperInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/community/message/bean/CommentWrapperInfo;", "", "itemType", "", "user", "Lcom/tmall/campus/ui/bean/PostUserInfo;", TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST, "Lcom/tmall/campus/ui/bean/PostInfo;", "myComment", "Lcom/tmall/campus/community/message/bean/MyCommentInfo;", "receiveComment", "Lcom/tmall/campus/community/message/bean/ReceiveCommentInfo;", "refUser", "contentSnippet", "gmtCreate", "(Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Lcom/tmall/campus/ui/bean/PostInfo;Lcom/tmall/campus/community/message/bean/MyCommentInfo;Lcom/tmall/campus/community/message/bean/ReceiveCommentInfo;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/lang/String;Ljava/lang/String;)V", "getContentSnippet", "()Ljava/lang/String;", "getGmtCreate", "getItemType", "getMyComment", "()Lcom/tmall/campus/community/message/bean/MyCommentInfo;", "getPost", "()Lcom/tmall/campus/ui/bean/PostInfo;", "getReceiveComment", "()Lcom/tmall/campus/community/message/bean/ReceiveCommentInfo;", "getRefUser", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "getUser", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CommentWrapperInfo {

    @Nullable
    private final String contentSnippet;

    @Nullable
    private final String gmtCreate;

    @Nullable
    private final String itemType;

    @Nullable
    private final MyCommentInfo myComment;

    @Nullable
    private final PostInfo post;

    @Nullable
    private final ReceiveCommentInfo receiveComment;

    @Nullable
    private final PostUserInfo refUser;

    @Nullable
    private final PostUserInfo user;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PostUserInfo getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PostInfo getPost() {
        return this.post;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MyCommentInfo getMyComment() {
        return this.myComment;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ReceiveCommentInfo getReceiveComment() {
        return this.receiveComment;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PostUserInfo getRefUser() {
        return this.refUser;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getContentSnippet() {
        return this.contentSnippet;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGmtCreate() {
        return this.gmtCreate;
    }

    @NotNull
    public final CommentWrapperInfo copy(@Nullable String itemType, @Nullable PostUserInfo user, @Nullable PostInfo post, @Nullable MyCommentInfo myComment, @Nullable ReceiveCommentInfo receiveComment, @Nullable PostUserInfo refUser, @Nullable String contentSnippet, @Nullable String gmtCreate) {
        return new CommentWrapperInfo(itemType, user, post, myComment, receiveComment, refUser, contentSnippet, gmtCreate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentWrapperInfo)) {
            return false;
        }
        CommentWrapperInfo commentWrapperInfo = (CommentWrapperInfo) other;
        return Intrinsics.areEqual(this.itemType, commentWrapperInfo.itemType) && Intrinsics.areEqual(this.user, commentWrapperInfo.user) && Intrinsics.areEqual(this.post, commentWrapperInfo.post) && Intrinsics.areEqual(this.myComment, commentWrapperInfo.myComment) && Intrinsics.areEqual(this.receiveComment, commentWrapperInfo.receiveComment) && Intrinsics.areEqual(this.refUser, commentWrapperInfo.refUser) && Intrinsics.areEqual(this.contentSnippet, commentWrapperInfo.contentSnippet) && Intrinsics.areEqual(this.gmtCreate, commentWrapperInfo.gmtCreate);
    }

    public int hashCode() {
        String str = this.itemType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PostUserInfo postUserInfo = this.user;
        int iHashCode2 = (iHashCode + (postUserInfo == null ? 0 : postUserInfo.hashCode())) * 31;
        PostInfo postInfo = this.post;
        int iHashCode3 = (iHashCode2 + (postInfo == null ? 0 : postInfo.hashCode())) * 31;
        MyCommentInfo myCommentInfo = this.myComment;
        int iHashCode4 = (iHashCode3 + (myCommentInfo == null ? 0 : myCommentInfo.hashCode())) * 31;
        ReceiveCommentInfo receiveCommentInfo = this.receiveComment;
        int iHashCode5 = (iHashCode4 + (receiveCommentInfo == null ? 0 : receiveCommentInfo.hashCode())) * 31;
        PostUserInfo postUserInfo2 = this.refUser;
        int iHashCode6 = (iHashCode5 + (postUserInfo2 == null ? 0 : postUserInfo2.hashCode())) * 31;
        String str2 = this.contentSnippet;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gmtCreate;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommentWrapperInfo(itemType=" + this.itemType + ", user=" + this.user + ", post=" + this.post + ", myComment=" + this.myComment + ", receiveComment=" + this.receiveComment + ", refUser=" + this.refUser + ", contentSnippet=" + this.contentSnippet + ", gmtCreate=" + this.gmtCreate + DinamicTokenizer.TokenRPR;
    }

    public CommentWrapperInfo(@Nullable String str, @Nullable PostUserInfo postUserInfo, @Nullable PostInfo postInfo, @Nullable MyCommentInfo myCommentInfo, @Nullable ReceiveCommentInfo receiveCommentInfo, @Nullable PostUserInfo postUserInfo2, @Nullable String str2, @Nullable String str3) {
        this.itemType = str;
        this.user = postUserInfo;
        this.post = postInfo;
        this.myComment = myCommentInfo;
        this.receiveComment = receiveCommentInfo;
        this.refUser = postUserInfo2;
        this.contentSnippet = str2;
        this.gmtCreate = str3;
    }

    @Nullable
    public final String getItemType() {
        return this.itemType;
    }

    @Nullable
    public final PostUserInfo getUser() {
        return this.user;
    }

    @Nullable
    public final PostInfo getPost() {
        return this.post;
    }

    @Nullable
    public final MyCommentInfo getMyComment() {
        return this.myComment;
    }

    @Nullable
    public final ReceiveCommentInfo getReceiveComment() {
        return this.receiveComment;
    }

    @Nullable
    public final PostUserInfo getRefUser() {
        return this.refUser;
    }

    @Nullable
    public final String getContentSnippet() {
        return this.contentSnippet;
    }

    @Nullable
    public final String getGmtCreate() {
        return this.gmtCreate;
    }
}
