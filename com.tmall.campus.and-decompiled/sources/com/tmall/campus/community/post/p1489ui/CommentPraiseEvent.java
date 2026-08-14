package com.tmall.campus.community.post.p1489ui;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentPraiseEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/CommentPraiseEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "commentId", "Ljava/lang/String;", "getCommentId", "isPraise", "Z", "()Z", "<init>", "(Ljava/lang/String;Z)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class CommentPraiseEvent {

    @NotNull
    public final String commentId;
    public final boolean isPraise;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentPraiseEvent)) {
            return false;
        }
        CommentPraiseEvent commentPraiseEvent = (CommentPraiseEvent) other;
        return Intrinsics.areEqual(this.commentId, commentPraiseEvent.commentId) && this.isPraise == commentPraiseEvent.isPraise;
    }

    public int hashCode() {
        return (this.commentId.hashCode() * 31) + Boolean.hashCode(this.isPraise);
    }

    @NotNull
    public String toString() {
        return "CommentPraiseEvent(commentId=" + this.commentId + ", isPraise=" + this.isPraise + DinamicTokenizer.TokenRPR;
    }

    public CommentPraiseEvent(@NotNull String commentId, boolean z) {
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        this.commentId = commentId;
        this.isPraise = z;
    }

    @NotNull
    public final String getCommentId() {
        return this.commentId;
    }

    /* JADX INFO: renamed from: isPraise, reason: from getter */
    public final boolean getIsPraise() {
        return this.isPraise;
    }
}
