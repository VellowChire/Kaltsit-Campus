package com.tmall.campus.community.message.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentWrapperInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/community/message/bean/CommentMentionInfo;", "", "havanaId", "", "startIndex", "", "length", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getHavanaId", "()Ljava/lang/String;", "getLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartIndex", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tmall/campus/community/message/bean/CommentMentionInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CommentMentionInfo {

    @Nullable
    private final String havanaId;

    @Nullable
    private final Integer length;

    @Nullable
    private final Integer startIndex;

    public static /* synthetic */ CommentMentionInfo copy$default(CommentMentionInfo commentMentionInfo, String str, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = commentMentionInfo.havanaId;
        }
        if ((i & 2) != 0) {
            num = commentMentionInfo.startIndex;
        }
        if ((i & 4) != 0) {
            num2 = commentMentionInfo.length;
        }
        return commentMentionInfo.copy(str, num, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHavanaId() {
        return this.havanaId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStartIndex() {
        return this.startIndex;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getLength() {
        return this.length;
    }

    @NotNull
    public final CommentMentionInfo copy(@Nullable String havanaId, @Nullable Integer startIndex, @Nullable Integer length) {
        return new CommentMentionInfo(havanaId, startIndex, length);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentMentionInfo)) {
            return false;
        }
        CommentMentionInfo commentMentionInfo = (CommentMentionInfo) other;
        return Intrinsics.areEqual(this.havanaId, commentMentionInfo.havanaId) && Intrinsics.areEqual(this.startIndex, commentMentionInfo.startIndex) && Intrinsics.areEqual(this.length, commentMentionInfo.length);
    }

    public int hashCode() {
        String str = this.havanaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.startIndex;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.length;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommentMentionInfo(havanaId=" + this.havanaId + ", startIndex=" + this.startIndex + ", length=" + this.length + DinamicTokenizer.TokenRPR;
    }

    public CommentMentionInfo(@Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
        this.havanaId = str;
        this.startIndex = num;
        this.length = num2;
    }

    @Nullable
    public final String getHavanaId() {
        return this.havanaId;
    }

    @Nullable
    public final Integer getStartIndex() {
        return this.startIndex;
    }

    @Nullable
    public final Integer getLength() {
        return this.length;
    }
}
