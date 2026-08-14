package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.PostInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentDetailResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/CommentDetailResult;", "", "parentComment", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "childCommentList", "", "(Lcom/tmall/campus/ui/bean/PostInfo$Comment;Ljava/util/List;)V", "getChildCommentList", "()Ljava/util/List;", "getParentComment", "()Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CommentDetailResult {

    @Nullable
    private final List<PostInfo.Comment> childCommentList;

    @Nullable
    private final PostInfo.Comment parentComment;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommentDetailResult copy$default(CommentDetailResult commentDetailResult, PostInfo.Comment comment, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            comment = commentDetailResult.parentComment;
        }
        if ((i & 2) != 0) {
            list = commentDetailResult.childCommentList;
        }
        return commentDetailResult.copy(comment, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PostInfo.Comment getParentComment() {
        return this.parentComment;
    }

    @Nullable
    public final List<PostInfo.Comment> component2() {
        return this.childCommentList;
    }

    @NotNull
    public final CommentDetailResult copy(@Nullable PostInfo.Comment parentComment, @Nullable List<PostInfo.Comment> childCommentList) {
        return new CommentDetailResult(parentComment, childCommentList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentDetailResult)) {
            return false;
        }
        CommentDetailResult commentDetailResult = (CommentDetailResult) other;
        return Intrinsics.areEqual(this.parentComment, commentDetailResult.parentComment) && Intrinsics.areEqual(this.childCommentList, commentDetailResult.childCommentList);
    }

    public int hashCode() {
        PostInfo.Comment comment = this.parentComment;
        int iHashCode = (comment == null ? 0 : comment.hashCode()) * 31;
        List<PostInfo.Comment> list = this.childCommentList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommentDetailResult(parentComment=" + this.parentComment + ", childCommentList=" + this.childCommentList + DinamicTokenizer.TokenRPR;
    }

    public CommentDetailResult(@Nullable PostInfo.Comment comment, @Nullable List<PostInfo.Comment> list) {
        this.parentComment = comment;
        this.childCommentList = list;
    }

    @Nullable
    public final List<PostInfo.Comment> getChildCommentList() {
        return this.childCommentList;
    }

    @Nullable
    public final PostInfo.Comment getParentComment() {
        return this.parentComment;
    }
}
