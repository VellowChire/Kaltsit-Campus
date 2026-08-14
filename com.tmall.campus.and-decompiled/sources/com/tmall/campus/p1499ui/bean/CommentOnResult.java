package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentOnResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/CommentOnResult;", "", "commentId", "", "parentCommentId", "refCommentId", "refUser", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;)V", "getCommentId", "()Ljava/lang/String;", "getParentCommentId", "getRefCommentId", "getRefUser", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CommentOnResult {

    @Nullable
    private final String commentId;

    @Nullable
    private final String parentCommentId;

    @Nullable
    private final String refCommentId;

    @Nullable
    private final PostUserInfo refUser;

    public static /* synthetic */ CommentOnResult copy$default(CommentOnResult commentOnResult, String str, String str2, String str3, PostUserInfo postUserInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = commentOnResult.commentId;
        }
        if ((i & 2) != 0) {
            str2 = commentOnResult.parentCommentId;
        }
        if ((i & 4) != 0) {
            str3 = commentOnResult.refCommentId;
        }
        if ((i & 8) != 0) {
            postUserInfo = commentOnResult.refUser;
        }
        return commentOnResult.copy(str, str2, str3, postUserInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommentId() {
        return this.commentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentCommentId() {
        return this.parentCommentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRefCommentId() {
        return this.refCommentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PostUserInfo getRefUser() {
        return this.refUser;
    }

    @NotNull
    public final CommentOnResult copy(@Nullable String commentId, @Nullable String parentCommentId, @Nullable String refCommentId, @Nullable PostUserInfo refUser) {
        return new CommentOnResult(commentId, parentCommentId, refCommentId, refUser);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentOnResult)) {
            return false;
        }
        CommentOnResult commentOnResult = (CommentOnResult) other;
        return Intrinsics.areEqual(this.commentId, commentOnResult.commentId) && Intrinsics.areEqual(this.parentCommentId, commentOnResult.parentCommentId) && Intrinsics.areEqual(this.refCommentId, commentOnResult.refCommentId) && Intrinsics.areEqual(this.refUser, commentOnResult.refUser);
    }

    public int hashCode() {
        String str = this.commentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parentCommentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.refCommentId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PostUserInfo postUserInfo = this.refUser;
        return iHashCode3 + (postUserInfo != null ? postUserInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommentOnResult(commentId=" + this.commentId + ", parentCommentId=" + this.parentCommentId + ", refCommentId=" + this.refCommentId + ", refUser=" + this.refUser + DinamicTokenizer.TokenRPR;
    }

    public CommentOnResult(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable PostUserInfo postUserInfo) {
        this.commentId = str;
        this.parentCommentId = str2;
        this.refCommentId = str3;
        this.refUser = postUserInfo;
    }

    @Nullable
    public final String getCommentId() {
        return this.commentId;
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
}
