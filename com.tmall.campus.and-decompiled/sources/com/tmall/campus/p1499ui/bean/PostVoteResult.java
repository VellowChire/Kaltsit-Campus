package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostVoteResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostVoteResult;", "", "postId", "", "voteId", "voteOptionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPostId", "()Ljava/lang/String;", "getVoteId", "getVoteOptionId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostVoteResult {

    @NotNull
    private final String postId;

    @NotNull
    private final String voteId;

    @NotNull
    private final String voteOptionId;

    public static /* synthetic */ PostVoteResult copy$default(PostVoteResult postVoteResult, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postVoteResult.postId;
        }
        if ((i & 2) != 0) {
            str2 = postVoteResult.voteId;
        }
        if ((i & 4) != 0) {
            str3 = postVoteResult.voteOptionId;
        }
        return postVoteResult.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPostId() {
        return this.postId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVoteId() {
        return this.voteId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVoteOptionId() {
        return this.voteOptionId;
    }

    @NotNull
    public final PostVoteResult copy(@NotNull String postId, @NotNull String voteId, @NotNull String voteOptionId) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        Intrinsics.checkNotNullParameter(voteId, "voteId");
        Intrinsics.checkNotNullParameter(voteOptionId, "voteOptionId");
        return new PostVoteResult(postId, voteId, voteOptionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostVoteResult)) {
            return false;
        }
        PostVoteResult postVoteResult = (PostVoteResult) other;
        return Intrinsics.areEqual(this.postId, postVoteResult.postId) && Intrinsics.areEqual(this.voteId, postVoteResult.voteId) && Intrinsics.areEqual(this.voteOptionId, postVoteResult.voteOptionId);
    }

    public int hashCode() {
        return (((this.postId.hashCode() * 31) + this.voteId.hashCode()) * 31) + this.voteOptionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PostVoteResult(postId=" + this.postId + ", voteId=" + this.voteId + ", voteOptionId=" + this.voteOptionId + DinamicTokenizer.TokenRPR;
    }

    public PostVoteResult(@NotNull String postId, @NotNull String voteId, @NotNull String voteOptionId) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        Intrinsics.checkNotNullParameter(voteId, "voteId");
        Intrinsics.checkNotNullParameter(voteOptionId, "voteOptionId");
        this.postId = postId;
        this.voteId = voteId;
        this.voteOptionId = voteOptionId;
    }

    @NotNull
    public final String getPostId() {
        return this.postId;
    }

    @NotNull
    public final String getVoteId() {
        return this.voteId;
    }

    @NotNull
    public final String getVoteOptionId() {
        return this.voteOptionId;
    }
}
