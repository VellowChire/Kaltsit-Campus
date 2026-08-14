package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChunkInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ0\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\r¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/AIChunkInfo;", "", "isSuccess", "", "content", "", "done", "(ZLjava/lang/String;Ljava/lang/Boolean;)V", "getContent", "()Ljava/lang/String;", "getDone", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "()Z", "component1", "component2", "component3", "copy", "(ZLjava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/community/post/bean/AIChunkInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIChunkInfo {

    @Nullable
    private final String content;

    @Nullable
    private final Boolean done;
    private final boolean isSuccess;

    public static /* synthetic */ AIChunkInfo copy$default(AIChunkInfo aIChunkInfo, boolean z, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = aIChunkInfo.isSuccess;
        }
        if ((i & 2) != 0) {
            str = aIChunkInfo.content;
        }
        if ((i & 4) != 0) {
            bool = aIChunkInfo.done;
        }
        return aIChunkInfo.copy(z, str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getDone() {
        return this.done;
    }

    @NotNull
    public final AIChunkInfo copy(boolean isSuccess, @Nullable String content, @Nullable Boolean done) {
        return new AIChunkInfo(isSuccess, content, done);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIChunkInfo)) {
            return false;
        }
        AIChunkInfo aIChunkInfo = (AIChunkInfo) other;
        return this.isSuccess == aIChunkInfo.isSuccess && Intrinsics.areEqual(this.content, aIChunkInfo.content) && Intrinsics.areEqual(this.done, aIChunkInfo.done);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSuccess) * 31;
        String str = this.content;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.done;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIChunkInfo(isSuccess=" + this.isSuccess + ", content=" + this.content + ", done=" + this.done + DinamicTokenizer.TokenRPR;
    }

    public AIChunkInfo(boolean z, @Nullable String str, @Nullable Boolean bool) {
        this.isSuccess = z;
        this.content = str;
        this.done = bool;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final Boolean getDone() {
        return this.done;
    }
}
