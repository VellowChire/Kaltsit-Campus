package com.tmall.campus.p1499ui.widget.community;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LikePostEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/LikePostEvent;", "", "id", "", "isPraise", "", "praiseCount", "source", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "()Z", "getPraiseCount", "getSource", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class LikePostEvent {

    @NotNull
    private final String id;
    private final boolean isPraise;

    @NotNull
    private final String praiseCount;

    @NotNull
    private final String source;

    public static /* synthetic */ LikePostEvent copy$default(LikePostEvent likePostEvent, String str, boolean z, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = likePostEvent.id;
        }
        if ((i & 2) != 0) {
            z = likePostEvent.isPraise;
        }
        if ((i & 4) != 0) {
            str2 = likePostEvent.praiseCount;
        }
        if ((i & 8) != 0) {
            str3 = likePostEvent.source;
        }
        return likePostEvent.copy(str, z, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPraise() {
        return this.isPraise;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPraiseCount() {
        return this.praiseCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final LikePostEvent copy(@NotNull String id, boolean isPraise, @NotNull String praiseCount, @NotNull String source) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(praiseCount, "praiseCount");
        Intrinsics.checkNotNullParameter(source, "source");
        return new LikePostEvent(id, isPraise, praiseCount, source);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LikePostEvent)) {
            return false;
        }
        LikePostEvent likePostEvent = (LikePostEvent) other;
        return Intrinsics.areEqual(this.id, likePostEvent.id) && this.isPraise == likePostEvent.isPraise && Intrinsics.areEqual(this.praiseCount, likePostEvent.praiseCount) && Intrinsics.areEqual(this.source, likePostEvent.source);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + Boolean.hashCode(this.isPraise)) * 31) + this.praiseCount.hashCode()) * 31) + this.source.hashCode();
    }

    @NotNull
    public String toString() {
        return "LikePostEvent(id=" + this.id + ", isPraise=" + this.isPraise + ", praiseCount=" + this.praiseCount + ", source=" + this.source + DinamicTokenizer.TokenRPR;
    }

    public LikePostEvent(@NotNull String id, boolean z, @NotNull String praiseCount, @NotNull String source) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(praiseCount, "praiseCount");
        Intrinsics.checkNotNullParameter(source, "source");
        this.id = id;
        this.isPraise = z;
        this.praiseCount = praiseCount;
        this.source = source;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getPraiseCount() {
        return this.praiseCount;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    public final boolean isPraise() {
        return this.isPraise;
    }
}
