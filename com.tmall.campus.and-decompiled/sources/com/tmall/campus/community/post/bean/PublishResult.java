package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.PostInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PublishResult;", "", TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST, "Lcom/tmall/campus/ui/bean/PostInfo;", "success", "", "postId", "title", "message", "(Lcom/tmall/campus/ui/bean/PostInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getPost", "()Lcom/tmall/campus/ui/bean/PostInfo;", "getPostId", "getSuccess", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PublishResult {

    @Nullable
    private String message;

    @Nullable
    private final PostInfo post;

    @Nullable
    private final String postId;

    @Nullable
    private final String success;

    @Nullable
    private final String title;

    public static /* synthetic */ PublishResult copy$default(PublishResult publishResult, PostInfo postInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            postInfo = publishResult.post;
        }
        if ((i & 2) != 0) {
            str = publishResult.success;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = publishResult.postId;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = publishResult.title;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = publishResult.message;
        }
        return publishResult.copy(postInfo, str5, str6, str7, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PostInfo getPost() {
        return this.post;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSuccess() {
        return this.success;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPostId() {
        return this.postId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final PublishResult copy(@Nullable PostInfo post, @Nullable String success, @Nullable String postId, @Nullable String title, @Nullable String message) {
        return new PublishResult(post, success, postId, title, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublishResult)) {
            return false;
        }
        PublishResult publishResult = (PublishResult) other;
        return Intrinsics.areEqual(this.post, publishResult.post) && Intrinsics.areEqual(this.success, publishResult.success) && Intrinsics.areEqual(this.postId, publishResult.postId) && Intrinsics.areEqual(this.title, publishResult.title) && Intrinsics.areEqual(this.message, publishResult.message);
    }

    public int hashCode() {
        PostInfo postInfo = this.post;
        int iHashCode = (postInfo == null ? 0 : postInfo.hashCode()) * 31;
        String str = this.success;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.postId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.message;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PublishResult(post=" + this.post + ", success=" + this.success + ", postId=" + this.postId + ", title=" + this.title + ", message=" + this.message + DinamicTokenizer.TokenRPR;
    }

    public PublishResult(@Nullable PostInfo postInfo, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.post = postInfo;
        this.success = str;
        this.postId = str2;
        this.title = str3;
        this.message = str4;
    }

    @Nullable
    public final PostInfo getPost() {
        return this.post;
    }

    @Nullable
    public final String getSuccess() {
        return this.success;
    }

    @Nullable
    public final String getPostId() {
        return this.postId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(@Nullable String str) {
        this.message = str;
    }
}
