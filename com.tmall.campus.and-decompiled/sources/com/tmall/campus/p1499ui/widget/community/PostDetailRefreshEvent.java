package com.tmall.campus.p1499ui.widget.community;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.PostInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostDetailRefreshEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/PostDetailRefreshEvent;", "", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "(Lcom/tmall/campus/ui/bean/PostInfo;)V", "getPostInfo", "()Lcom/tmall/campus/ui/bean/PostInfo;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostDetailRefreshEvent {

    @NotNull
    private final PostInfo postInfo;

    public static /* synthetic */ PostDetailRefreshEvent copy$default(PostDetailRefreshEvent postDetailRefreshEvent, PostInfo postInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            postInfo = postDetailRefreshEvent.postInfo;
        }
        return postDetailRefreshEvent.copy(postInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PostInfo getPostInfo() {
        return this.postInfo;
    }

    @NotNull
    public final PostDetailRefreshEvent copy(@NotNull PostInfo postInfo) {
        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
        return new PostDetailRefreshEvent(postInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PostDetailRefreshEvent) && Intrinsics.areEqual(this.postInfo, ((PostDetailRefreshEvent) other).postInfo);
    }

    public int hashCode() {
        return this.postInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "PostDetailRefreshEvent(postInfo=" + this.postInfo + DinamicTokenizer.TokenRPR;
    }

    public PostDetailRefreshEvent(@NotNull PostInfo postInfo) {
        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
        this.postInfo = postInfo;
    }

    @NotNull
    public final PostInfo getPostInfo() {
        return this.postInfo;
    }
}
