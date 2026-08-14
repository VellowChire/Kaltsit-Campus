package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopicRequest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/TopicRequest;", "", "topicId", "", "startIndex", "", "length", "topicName", "(Ljava/lang/String;IILjava/lang/String;)V", "getLength", "()I", "setLength", "(I)V", "getStartIndex", "setStartIndex", "getTopicId", "()Ljava/lang/String;", "setTopicId", "(Ljava/lang/String;)V", "getTopicName", "setTopicName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class TopicRequest {
    private int length;
    private int startIndex;

    @NotNull
    private String topicId;

    @NotNull
    private String topicName;

    public static /* synthetic */ TopicRequest copy$default(TopicRequest topicRequest, String str, int i, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = topicRequest.topicId;
        }
        if ((i3 & 2) != 0) {
            i = topicRequest.startIndex;
        }
        if ((i3 & 4) != 0) {
            i2 = topicRequest.length;
        }
        if ((i3 & 8) != 0) {
            str2 = topicRequest.topicName;
        }
        return topicRequest.copy(str, i, i2, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopicId() {
        return this.topicId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLength() {
        return this.length;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTopicName() {
        return this.topicName;
    }

    @NotNull
    public final TopicRequest copy(@NotNull String topicId, int startIndex, int length, @NotNull String topicName) {
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        Intrinsics.checkNotNullParameter(topicName, "topicName");
        return new TopicRequest(topicId, startIndex, length, topicName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TopicRequest)) {
            return false;
        }
        TopicRequest topicRequest = (TopicRequest) other;
        return Intrinsics.areEqual(this.topicId, topicRequest.topicId) && this.startIndex == topicRequest.startIndex && this.length == topicRequest.length && Intrinsics.areEqual(this.topicName, topicRequest.topicName);
    }

    public int hashCode() {
        return (((((this.topicId.hashCode() * 31) + Integer.hashCode(this.startIndex)) * 31) + Integer.hashCode(this.length)) * 31) + this.topicName.hashCode();
    }

    @NotNull
    public String toString() {
        return "TopicRequest(topicId=" + this.topicId + ", startIndex=" + this.startIndex + ", length=" + this.length + ", topicName=" + this.topicName + DinamicTokenizer.TokenRPR;
    }

    public TopicRequest(@NotNull String topicId, int i, int i2, @NotNull String topicName) {
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        Intrinsics.checkNotNullParameter(topicName, "topicName");
        this.topicId = topicId;
        this.startIndex = i;
        this.length = i2;
        this.topicName = topicName;
    }

    @NotNull
    public final String getTopicId() {
        return this.topicId;
    }

    public final void setTopicId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.topicId = str;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final void setStartIndex(int i) {
        this.startIndex = i;
    }

    public final int getLength() {
        return this.length;
    }

    public final void setLength(int i) {
        this.length = i;
    }

    @NotNull
    public final String getTopicName() {
        return this.topicName;
    }

    public final void setTopicName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.topicName = str;
    }
}
