package com.tmall.campus.community.post.p1489ui;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.MentionUser;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentAddEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/CommentAddEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "parentCommentId", "Ljava/lang/String;", "getParentCommentId", "refCommentId", "getRefCommentId", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "refUser", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "getRefUser", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "commentId", "getCommentId", "content", "getContent", "Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "audioMediaInfo", "Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "getAudioMediaInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "", "Lcom/tmall/campus/ui/bean/MentionUser;", "mentionList", "Ljava/util/List;", "getMentionList", "()Ljava/util/List;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;Ljava/util/List;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class CommentAddEvent {

    @Nullable
    public final PostInfo.AudioMediaInfo audioMediaInfo;

    @NotNull
    public final String commentId;

    @NotNull
    public final String content;

    @Nullable
    public final List<MentionUser> mentionList;

    @Nullable
    public final String parentCommentId;

    @Nullable
    public final String refCommentId;

    @Nullable
    public final PostUserInfo refUser;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentAddEvent)) {
            return false;
        }
        CommentAddEvent commentAddEvent = (CommentAddEvent) other;
        return Intrinsics.areEqual(this.parentCommentId, commentAddEvent.parentCommentId) && Intrinsics.areEqual(this.refCommentId, commentAddEvent.refCommentId) && Intrinsics.areEqual(this.refUser, commentAddEvent.refUser) && Intrinsics.areEqual(this.commentId, commentAddEvent.commentId) && Intrinsics.areEqual(this.content, commentAddEvent.content) && Intrinsics.areEqual(this.audioMediaInfo, commentAddEvent.audioMediaInfo) && Intrinsics.areEqual(this.mentionList, commentAddEvent.mentionList);
    }

    public int hashCode() {
        String str = this.parentCommentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.refCommentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PostUserInfo postUserInfo = this.refUser;
        int iHashCode3 = (((((iHashCode2 + (postUserInfo == null ? 0 : postUserInfo.hashCode())) * 31) + this.commentId.hashCode()) * 31) + this.content.hashCode()) * 31;
        PostInfo.AudioMediaInfo audioMediaInfo = this.audioMediaInfo;
        int iHashCode4 = (iHashCode3 + (audioMediaInfo == null ? 0 : audioMediaInfo.hashCode())) * 31;
        List<MentionUser> list = this.mentionList;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommentAddEvent(parentCommentId=" + this.parentCommentId + ", refCommentId=" + this.refCommentId + ", refUser=" + this.refUser + ", commentId=" + this.commentId + ", content=" + this.content + ", audioMediaInfo=" + this.audioMediaInfo + ", mentionList=" + this.mentionList + DinamicTokenizer.TokenRPR;
    }

    public CommentAddEvent(@Nullable String str, @Nullable String str2, @Nullable PostUserInfo postUserInfo, @NotNull String commentId, @NotNull String content, @Nullable PostInfo.AudioMediaInfo audioMediaInfo, @Nullable List<MentionUser> list) {
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.parentCommentId = str;
        this.refCommentId = str2;
        this.refUser = postUserInfo;
        this.commentId = commentId;
        this.content = content;
        this.audioMediaInfo = audioMediaInfo;
        this.mentionList = list;
    }

    public /* synthetic */ CommentAddEvent(String str, String str2, PostUserInfo postUserInfo, String str3, String str4, PostInfo.AudioMediaInfo audioMediaInfo, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, postUserInfo, str3, str4, (i & 32) != 0 ? null : audioMediaInfo, (i & 64) != 0 ? null : list);
    }

    @Nullable
    public final String getParentCommentId() {
        return this.parentCommentId;
    }

    @Nullable
    public final String getRefCommentId() {
        return this.refCommentId;
    }

    @Nullable
    public final PostUserInfo getRefUser() {
        return this.refUser;
    }

    @NotNull
    public final String getCommentId() {
        return this.commentId;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final PostInfo.AudioMediaInfo getAudioMediaInfo() {
        return this.audioMediaInfo;
    }

    @Nullable
    public final List<MentionUser> getMentionList() {
        return this.mentionList;
    }
}
