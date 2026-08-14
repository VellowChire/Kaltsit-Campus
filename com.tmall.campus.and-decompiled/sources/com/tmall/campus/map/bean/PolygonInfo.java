package com.tmall.campus.map.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PolygonInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003JV\u0010\u001a\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/map/bean/PolygonInfo;", "", "points", "", "Lcom/tmall/campus/map/bean/MarkerInfo;", "strokeWidth", "", "strokeColor", "", "fillColor", "dataArray", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDataArray", "()Ljava/util/List;", "getFillColor", "()Ljava/lang/String;", "getPoints", "getStrokeColor", "getStrokeWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/tmall/campus/map/bean/PolygonInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PolygonInfo {

    @Nullable
    private final List<Integer> dataArray;

    @Nullable
    private final String fillColor;

    @Nullable
    private final List<MarkerInfo> points;

    @Nullable
    private final String strokeColor;

    @Nullable
    private final Integer strokeWidth;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PolygonInfo copy$default(PolygonInfo polygonInfo, List list, Integer num, String str, String str2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = polygonInfo.points;
        }
        if ((i & 2) != 0) {
            num = polygonInfo.strokeWidth;
        }
        Integer num2 = num;
        if ((i & 4) != 0) {
            str = polygonInfo.strokeColor;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = polygonInfo.fillColor;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            list2 = polygonInfo.dataArray;
        }
        return polygonInfo.copy(list, num2, str3, str4, list2);
    }

    @Nullable
    public final List<MarkerInfo> component1() {
        return this.points;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStrokeWidth() {
        return this.strokeWidth;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStrokeColor() {
        return this.strokeColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFillColor() {
        return this.fillColor;
    }

    @Nullable
    public final List<Integer> component5() {
        return this.dataArray;
    }

    @NotNull
    public final PolygonInfo copy(@Nullable List<MarkerInfo> points, @Nullable Integer strokeWidth, @Nullable String strokeColor, @Nullable String fillColor, @Nullable List<Integer> dataArray) {
        return new PolygonInfo(points, strokeWidth, strokeColor, fillColor, dataArray);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolygonInfo)) {
            return false;
        }
        PolygonInfo polygonInfo = (PolygonInfo) other;
        return Intrinsics.areEqual(this.points, polygonInfo.points) && Intrinsics.areEqual(this.strokeWidth, polygonInfo.strokeWidth) && Intrinsics.areEqual(this.strokeColor, polygonInfo.strokeColor) && Intrinsics.areEqual(this.fillColor, polygonInfo.fillColor) && Intrinsics.areEqual(this.dataArray, polygonInfo.dataArray);
    }

    public int hashCode() {
        List<MarkerInfo> list = this.points;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.strokeWidth;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.strokeColor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fillColor;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Integer> list2 = this.dataArray;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PolygonInfo(points=" + this.points + ", strokeWidth=" + this.strokeWidth + ", strokeColor=" + this.strokeColor + ", fillColor=" + this.fillColor + ", dataArray=" + this.dataArray + DinamicTokenizer.TokenRPR;
    }

    public PolygonInfo(@Nullable List<MarkerInfo> list, @Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable List<Integer> list2) {
        this.points = list;
        this.strokeWidth = num;
        this.strokeColor = str;
        this.fillColor = str2;
        this.dataArray = list2;
    }

    @Nullable
    public final List<MarkerInfo> getPoints() {
        return this.points;
    }

    @Nullable
    public final Integer getStrokeWidth() {
        return this.strokeWidth;
    }

    @Nullable
    public final String getStrokeColor() {
        return this.strokeColor;
    }

    @Nullable
    public final String getFillColor() {
        return this.fillColor;
    }

    @Nullable
    public final List<Integer> getDataArray() {
        return this.dataArray;
    }
}
