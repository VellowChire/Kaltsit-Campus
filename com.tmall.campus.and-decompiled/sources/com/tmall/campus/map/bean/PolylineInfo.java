package com.tmall.campus.map.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PolylineInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000fJ8\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/map/bean/PolylineInfo;", "", "points", "", "Lcom/tmall/campus/map/bean/MarkerInfo;", "color", "", "width", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "getColor", "()Ljava/lang/String;", "getPoints", "()Ljava/util/List;", "getWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/map/bean/PolylineInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PolylineInfo {

    @Nullable
    private final String color;

    @Nullable
    private final List<MarkerInfo> points;

    @Nullable
    private final Integer width;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PolylineInfo copy$default(PolylineInfo polylineInfo, List list, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            list = polylineInfo.points;
        }
        if ((i & 2) != 0) {
            str = polylineInfo.color;
        }
        if ((i & 4) != 0) {
            num = polylineInfo.width;
        }
        return polylineInfo.copy(list, str, num);
    }

    @Nullable
    public final List<MarkerInfo> component1() {
        return this.points;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    @NotNull
    public final PolylineInfo copy(@Nullable List<MarkerInfo> points, @Nullable String color, @Nullable Integer width) {
        return new PolylineInfo(points, color, width);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolylineInfo)) {
            return false;
        }
        PolylineInfo polylineInfo = (PolylineInfo) other;
        return Intrinsics.areEqual(this.points, polylineInfo.points) && Intrinsics.areEqual(this.color, polylineInfo.color) && Intrinsics.areEqual(this.width, polylineInfo.width);
    }

    public int hashCode() {
        List<MarkerInfo> list = this.points;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.color;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.width;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PolylineInfo(points=" + this.points + ", color=" + this.color + ", width=" + this.width + DinamicTokenizer.TokenRPR;
    }

    public PolylineInfo(@Nullable List<MarkerInfo> list, @Nullable String str, @Nullable Integer num) {
        this.points = list;
        this.color = str;
        this.width = num;
    }

    @Nullable
    public final List<MarkerInfo> getPoints() {
        return this.points;
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }
}
