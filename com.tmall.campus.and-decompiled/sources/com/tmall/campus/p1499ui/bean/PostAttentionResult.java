package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostAttentionResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostAttentionResult;", "", "type", "", "status", "havanaId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHavanaId", "()Ljava/lang/String;", "getStatus", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostAttentionResult {

    @NotNull
    private final String havanaId;

    @NotNull
    private final String status;

    @NotNull
    private final String type;

    public static /* synthetic */ PostAttentionResult copy$default(PostAttentionResult postAttentionResult, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postAttentionResult.type;
        }
        if ((i & 2) != 0) {
            str2 = postAttentionResult.status;
        }
        if ((i & 4) != 0) {
            str3 = postAttentionResult.havanaId;
        }
        return postAttentionResult.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHavanaId() {
        return this.havanaId;
    }

    @NotNull
    public final PostAttentionResult copy(@NotNull String type, @NotNull String status, @NotNull String havanaId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        return new PostAttentionResult(type, status, havanaId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostAttentionResult)) {
            return false;
        }
        PostAttentionResult postAttentionResult = (PostAttentionResult) other;
        return Intrinsics.areEqual(this.type, postAttentionResult.type) && Intrinsics.areEqual(this.status, postAttentionResult.status) && Intrinsics.areEqual(this.havanaId, postAttentionResult.havanaId);
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.status.hashCode()) * 31) + this.havanaId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PostAttentionResult(type=" + this.type + ", status=" + this.status + ", havanaId=" + this.havanaId + DinamicTokenizer.TokenRPR;
    }

    public PostAttentionResult(@NotNull String type, @NotNull String status, @NotNull String havanaId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        this.type = type;
        this.status = status;
        this.havanaId = havanaId;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getHavanaId() {
        return this.havanaId;
    }
}
