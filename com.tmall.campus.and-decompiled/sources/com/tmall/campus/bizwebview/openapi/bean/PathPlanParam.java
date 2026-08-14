package com.tmall.campus.bizwebview.openapi.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PathPlanParam.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/openapi/bean/PathPlanParam;", "", "dlat", "", "dlon", "dname", "rideType", "slat", "slon", "sname", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDlat", "()Ljava/lang/String;", "getDlon", "getDname", "getRideType", "getSlat", "getSlon", "getSname", "getT", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PathPlanParam {

    @Nullable
    private final String dlat;

    @Nullable
    private final String dlon;

    @Nullable
    private final String dname;

    @Nullable
    private final String rideType;

    @Nullable
    private final String slat;

    @Nullable
    private final String slon;

    @Nullable
    private final String sname;

    @Nullable
    private final String t;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDlat() {
        return this.dlat;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDlon() {
        return this.dlon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDname() {
        return this.dname;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRideType() {
        return this.rideType;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSlat() {
        return this.slat;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSlon() {
        return this.slon;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSname() {
        return this.sname;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getT() {
        return this.t;
    }

    @NotNull
    public final PathPlanParam copy(@Nullable String dlat, @Nullable String dlon, @Nullable String dname, @Nullable String rideType, @Nullable String slat, @Nullable String slon, @Nullable String sname, @Nullable String t) {
        return new PathPlanParam(dlat, dlon, dname, rideType, slat, slon, sname, t);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PathPlanParam)) {
            return false;
        }
        PathPlanParam pathPlanParam = (PathPlanParam) other;
        return Intrinsics.areEqual(this.dlat, pathPlanParam.dlat) && Intrinsics.areEqual(this.dlon, pathPlanParam.dlon) && Intrinsics.areEqual(this.dname, pathPlanParam.dname) && Intrinsics.areEqual(this.rideType, pathPlanParam.rideType) && Intrinsics.areEqual(this.slat, pathPlanParam.slat) && Intrinsics.areEqual(this.slon, pathPlanParam.slon) && Intrinsics.areEqual(this.sname, pathPlanParam.sname) && Intrinsics.areEqual(this.t, pathPlanParam.t);
    }

    public int hashCode() {
        String str = this.dlat;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dlon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dname;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rideType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.slat;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.slon;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sname;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.t;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PathPlanParam(dlat=" + this.dlat + ", dlon=" + this.dlon + ", dname=" + this.dname + ", rideType=" + this.rideType + ", slat=" + this.slat + ", slon=" + this.slon + ", sname=" + this.sname + ", t=" + this.t + DinamicTokenizer.TokenRPR;
    }

    public PathPlanParam(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.dlat = str;
        this.dlon = str2;
        this.dname = str3;
        this.rideType = str4;
        this.slat = str5;
        this.slon = str6;
        this.sname = str7;
        this.t = str8;
    }

    @Nullable
    public final String getDlat() {
        return this.dlat;
    }

    @Nullable
    public final String getDlon() {
        return this.dlon;
    }

    @Nullable
    public final String getDname() {
        return this.dname;
    }

    @Nullable
    public final String getRideType() {
        return this.rideType;
    }

    @Nullable
    public final String getSlat() {
        return this.slat;
    }

    @Nullable
    public final String getSlon() {
        return this.slon;
    }

    @Nullable
    public final String getSname() {
        return this.sname;
    }

    @Nullable
    public final String getT() {
        return this.t;
    }
}
