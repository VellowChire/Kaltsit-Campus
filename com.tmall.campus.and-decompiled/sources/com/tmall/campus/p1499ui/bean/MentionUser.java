package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MentionUser.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/MentionUser;", "Ljava/io/Serializable;", "havanaId", "", "startIndex", "", "length", "(Ljava/lang/String;II)V", "getHavanaId", "()Ljava/lang/String;", "getLength", "()I", "getStartIndex", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MentionUser implements Serializable {

    @Nullable
    private final String havanaId;
    private final int length;
    private final int startIndex;

    public static /* synthetic */ MentionUser copy$default(MentionUser mentionUser, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mentionUser.havanaId;
        }
        if ((i3 & 2) != 0) {
            i = mentionUser.startIndex;
        }
        if ((i3 & 4) != 0) {
            i2 = mentionUser.length;
        }
        return mentionUser.copy(str, i, i2);
    }

    @Nullable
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
    public final MentionUser copy(@Nullable String havanaId, int startIndex, int length) {
        return new MentionUser(havanaId, startIndex, length);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MentionUser)) {
            return false;
        }
        MentionUser mentionUser = (MentionUser) other;
        return Intrinsics.areEqual(this.havanaId, mentionUser.havanaId) && this.startIndex == mentionUser.startIndex && this.length == mentionUser.length;
    }

    public int hashCode() {
        String str = this.havanaId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.startIndex)) * 31) + Integer.hashCode(this.length);
    }

    @NotNull
    public String toString() {
        return "MentionUser(havanaId=" + this.havanaId + ", startIndex=" + this.startIndex + ", length=" + this.length + DinamicTokenizer.TokenRPR;
    }

    public MentionUser(@Nullable String str, int i, int i2) {
        this.havanaId = str;
        this.startIndex = i;
        this.length = i2;
    }

    public /* synthetic */ MentionUser(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }

    @Nullable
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
