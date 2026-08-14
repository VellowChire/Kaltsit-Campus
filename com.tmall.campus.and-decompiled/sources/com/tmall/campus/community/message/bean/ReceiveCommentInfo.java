package com.tmall.campus.community.message.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentWrapperInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0002\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003J\u008c\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0005\u0010\u0017R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0007\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/community/message/bean/ReceiveCommentInfo;", "", "id", "", "content", "isDelete", "", "isPraise", "commentTime", "parentId", "mediaType", "byAI", "refUser", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "mentionList", "", "Lcom/tmall/campus/community/message/bean/CommentMentionInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/util/List;)V", "getByAI", "()Ljava/lang/String;", "getCommentTime", "getContent", "getId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "setPraise", "(Ljava/lang/Boolean;)V", "getMediaType", "getMentionList", "()Ljava/util/List;", "getParentId", "getRefUser", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/util/List;)Lcom/tmall/campus/community/message/bean/ReceiveCommentInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ReceiveCommentInfo {

    @Nullable
    private final String byAI;

    @Nullable
    private final String commentTime;

    @Nullable
    private final String content;

    @Nullable
    private final String id;

    @Nullable
    private final Boolean isDelete;

    @Nullable
    private Boolean isPraise;

    @Nullable
    private final String mediaType;

    @Nullable
    private final List<CommentMentionInfo> mentionList;

    @Nullable
    private final String parentId;

    @Nullable
    private final PostUserInfo refUser;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<CommentMentionInfo> component10() {
        return this.mentionList;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsDelete() {
        return this.isDelete;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsPraise() {
        return this.isPraise;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCommentTime() {
        return this.commentTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getByAI() {
        return this.byAI;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PostUserInfo getRefUser() {
        return this.refUser;
    }

    @NotNull
    public final ReceiveCommentInfo copy(@Nullable String id, @Nullable String content, @Nullable Boolean isDelete, @Nullable Boolean isPraise, @Nullable String commentTime, @Nullable String parentId, @Nullable String mediaType, @Nullable String byAI, @Nullable PostUserInfo refUser, @Nullable List<CommentMentionInfo> mentionList) {
        return new ReceiveCommentInfo(id, content, isDelete, isPraise, commentTime, parentId, mediaType, byAI, refUser, mentionList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiveCommentInfo)) {
            return false;
        }
        ReceiveCommentInfo receiveCommentInfo = (ReceiveCommentInfo) other;
        return Intrinsics.areEqual(this.id, receiveCommentInfo.id) && Intrinsics.areEqual(this.content, receiveCommentInfo.content) && Intrinsics.areEqual(this.isDelete, receiveCommentInfo.isDelete) && Intrinsics.areEqual(this.isPraise, receiveCommentInfo.isPraise) && Intrinsics.areEqual(this.commentTime, receiveCommentInfo.commentTime) && Intrinsics.areEqual(this.parentId, receiveCommentInfo.parentId) && Intrinsics.areEqual(this.mediaType, receiveCommentInfo.mediaType) && Intrinsics.areEqual(this.byAI, receiveCommentInfo.byAI) && Intrinsics.areEqual(this.refUser, receiveCommentInfo.refUser) && Intrinsics.areEqual(this.mentionList, receiveCommentInfo.mentionList);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isDelete;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isPraise;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.commentTime;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.parentId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mediaType;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.byAI;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        PostUserInfo postUserInfo = this.refUser;
        int iHashCode9 = (iHashCode8 + (postUserInfo == null ? 0 : postUserInfo.hashCode())) * 31;
        List<CommentMentionInfo> list = this.mentionList;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReceiveCommentInfo(id=" + this.id + ", content=" + this.content + ", isDelete=" + this.isDelete + ", isPraise=" + this.isPraise + ", commentTime=" + this.commentTime + ", parentId=" + this.parentId + ", mediaType=" + this.mediaType + ", byAI=" + this.byAI + ", refUser=" + this.refUser + ", mentionList=" + this.mentionList + DinamicTokenizer.TokenRPR;
    }

    public ReceiveCommentInfo(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable PostUserInfo postUserInfo, @Nullable List<CommentMentionInfo> list) {
        this.id = str;
        this.content = str2;
        this.isDelete = bool;
        this.isPraise = bool2;
        this.commentTime = str3;
        this.parentId = str4;
        this.mediaType = str5;
        this.byAI = str6;
        this.refUser = postUserInfo;
        this.mentionList = list;
    }

    public /* synthetic */ ReceiveCommentInfo(String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, String str5, String str6, PostUserInfo postUserInfo, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bool, bool2, str3, str4, str5, str6, postUserInfo, (i & 512) != 0 ? null : list);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final Boolean isDelete() {
        return this.isDelete;
    }

    @Nullable
    public final Boolean isPraise() {
        return this.isPraise;
    }

    public final void setPraise(@Nullable Boolean bool) {
        this.isPraise = bool;
    }

    @Nullable
    public final String getCommentTime() {
        return this.commentTime;
    }

    @Nullable
    public final String getParentId() {
        return this.parentId;
    }

    @Nullable
    public final String getMediaType() {
        return this.mediaType;
    }

    @Nullable
    public final String getByAI() {
        return this.byAI;
    }

    @Nullable
    public final PostUserInfo getRefUser() {
        return this.refUser;
    }

    @Nullable
    public final List<CommentMentionInfo> getMentionList() {
        return this.mentionList;
    }
}
