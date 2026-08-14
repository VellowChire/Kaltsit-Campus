package com.tmall.common.community.mention;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MentionItemParam.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/common/community/mention/MentionItemParam;", "", "havanaId", "", "startIndex", "", "length", "(Ljava/lang/String;II)V", "getHavanaId", "()Ljava/lang/String;", "getLength", "()I", "getStartIndex", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MentionItemParam {

    @NotNull
    private final String havanaId;
    private final int length;
    private final int startIndex;

    public static /* synthetic */ MentionItemParam copy$default(MentionItemParam mentionItemParam, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mentionItemParam.havanaId;
        }
        if ((i3 & 2) != 0) {
            i = mentionItemParam.startIndex;
        }
        if ((i3 & 4) != 0) {
            i2 = mentionItemParam.length;
        }
        return mentionItemParam.copy(str, i, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHavanaId() {
        return this.havanaId;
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
    public final MentionItemParam copy(@NotNull String havanaId, int startIndex, int length) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        return new MentionItemParam(havanaId, startIndex, length);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MentionItemParam)) {
            return false;
        }
        MentionItemParam mentionItemParam = (MentionItemParam) other;
        return Intrinsics.areEqual(this.havanaId, mentionItemParam.havanaId) && this.startIndex == mentionItemParam.startIndex && this.length == mentionItemParam.length;
    }

    public int hashCode() {
        return (((this.havanaId.hashCode() * 31) + Integer.hashCode(this.startIndex)) * 31) + Integer.hashCode(this.length);
    }

    @NotNull
    public String toString() {
        return "MentionItemParam(havanaId=" + this.havanaId + ", startIndex=" + this.startIndex + ", length=" + this.length + DinamicTokenizer.TokenRPR;
    }

    public MentionItemParam(@NotNull String havanaId, int i, int i2) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        this.havanaId = havanaId;
        this.startIndex = i;
        this.length = i2;
    }

    @NotNull
    public final String getHavanaId() {
        return this.havanaId;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final int getLength() {
        return this.length;
    }
}
