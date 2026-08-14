package com.tmall.campus.community.post.p1489ui;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentDeleteEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/CommentDeleteEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "postId", "Ljava/lang/String;", "getPostId", "", "commentId", "J", "getCommentId", "()J", "childCount", "Ljava/lang/Integer;", "getChildCount", "()Ljava/lang/Integer;", "<init>", "(Ljava/lang/String;JLjava/lang/Integer;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class CommentDeleteEvent {

    @Nullable
    public final Integer childCount;
    public final long commentId;

    @Nullable
    public final String postId;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentDeleteEvent)) {
            return false;
        }
        CommentDeleteEvent commentDeleteEvent = (CommentDeleteEvent) other;
        return Intrinsics.areEqual(this.postId, commentDeleteEvent.postId) && this.commentId == commentDeleteEvent.commentId && Intrinsics.areEqual(this.childCount, commentDeleteEvent.childCount);
    }

    public int hashCode() {
        String str = this.postId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.commentId)) * 31;
        Integer num = this.childCount;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommentDeleteEvent(postId=" + this.postId + ", commentId=" + this.commentId + ", childCount=" + this.childCount + DinamicTokenizer.TokenRPR;
    }

    public CommentDeleteEvent(@Nullable String str, long j, @Nullable Integer num) {
        this.postId = str;
        this.commentId = j;
        this.childCount = num;
    }

    @Nullable
    public final Integer getChildCount() {
        return this.childCount;
    }

    public final long getCommentId() {
        return this.commentId;
    }
}
