package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowerRankInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/FlowerRankInfoEvent;", "Ljava/io/Serializable;", "flowerRankInfo", "Lcom/tmall/campus/ui/bean/FlowerRankInfo;", "postId", "", "(Lcom/tmall/campus/ui/bean/FlowerRankInfo;Ljava/lang/String;)V", "getFlowerRankInfo", "()Lcom/tmall/campus/ui/bean/FlowerRankInfo;", "getPostId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class FlowerRankInfoEvent implements Serializable {

    @Nullable
    private final FlowerRankInfo flowerRankInfo;

    @Nullable
    private final String postId;

    public static /* synthetic */ FlowerRankInfoEvent copy$default(FlowerRankInfoEvent flowerRankInfoEvent, FlowerRankInfo flowerRankInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            flowerRankInfo = flowerRankInfoEvent.flowerRankInfo;
        }
        if ((i & 2) != 0) {
            str = flowerRankInfoEvent.postId;
        }
        return flowerRankInfoEvent.copy(flowerRankInfo, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FlowerRankInfo getFlowerRankInfo() {
        return this.flowerRankInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPostId() {
        return this.postId;
    }

    @NotNull
    public final FlowerRankInfoEvent copy(@Nullable FlowerRankInfo flowerRankInfo, @Nullable String postId) {
        return new FlowerRankInfoEvent(flowerRankInfo, postId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowerRankInfoEvent)) {
            return false;
        }
        FlowerRankInfoEvent flowerRankInfoEvent = (FlowerRankInfoEvent) other;
        return Intrinsics.areEqual(this.flowerRankInfo, flowerRankInfoEvent.flowerRankInfo) && Intrinsics.areEqual(this.postId, flowerRankInfoEvent.postId);
    }

    public int hashCode() {
        FlowerRankInfo flowerRankInfo = this.flowerRankInfo;
        int iHashCode = (flowerRankInfo == null ? 0 : flowerRankInfo.hashCode()) * 31;
        String str = this.postId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlowerRankInfoEvent(flowerRankInfo=" + this.flowerRankInfo + ", postId=" + this.postId + DinamicTokenizer.TokenRPR;
    }

    public FlowerRankInfoEvent(@Nullable FlowerRankInfo flowerRankInfo, @Nullable String str) {
        this.flowerRankInfo = flowerRankInfo;
        this.postId = str;
    }

    @Nullable
    public final FlowerRankInfo getFlowerRankInfo() {
        return this.flowerRankInfo;
    }

    @Nullable
    public final String getPostId() {
        return this.postId;
    }
}
