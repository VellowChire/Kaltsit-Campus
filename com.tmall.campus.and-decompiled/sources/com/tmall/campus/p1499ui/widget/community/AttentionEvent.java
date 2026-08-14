package com.tmall.campus.p1499ui.widget.community;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AttentionEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/AttentionEvent;", "", "havanaId", "", "followStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "getFollowStatus", "()Ljava/lang/String;", "getHavanaId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AttentionEvent {

    @NotNull
    private final String followStatus;

    @NotNull
    private final String havanaId;

    public static /* synthetic */ AttentionEvent copy$default(AttentionEvent attentionEvent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attentionEvent.havanaId;
        }
        if ((i & 2) != 0) {
            str2 = attentionEvent.followStatus;
        }
        return attentionEvent.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHavanaId() {
        return this.havanaId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFollowStatus() {
        return this.followStatus;
    }

    @NotNull
    public final AttentionEvent copy(@NotNull String havanaId, @NotNull String followStatus) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        return new AttentionEvent(havanaId, followStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttentionEvent)) {
            return false;
        }
        AttentionEvent attentionEvent = (AttentionEvent) other;
        return Intrinsics.areEqual(this.havanaId, attentionEvent.havanaId) && Intrinsics.areEqual(this.followStatus, attentionEvent.followStatus);
    }

    public int hashCode() {
        return (this.havanaId.hashCode() * 31) + this.followStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "AttentionEvent(havanaId=" + this.havanaId + ", followStatus=" + this.followStatus + DinamicTokenizer.TokenRPR;
    }

    public AttentionEvent(@NotNull String havanaId, @NotNull String followStatus) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        this.havanaId = havanaId;
        this.followStatus = followStatus;
    }

    @NotNull
    public final String getFollowStatus() {
        return this.followStatus;
    }

    @NotNull
    public final String getHavanaId() {
        return this.havanaId;
    }
}
