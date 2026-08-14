package com.tmall.campus.baseschool.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J´\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014¨\u0006="}, m86443d2 = {"Lcom/tmall/campus/baseschool/bean/CampusInfo;", "Ljava/io/Serializable;", "id", "", "schoolId", "provinceName", "cityName", "districtName", "detailedAddress", "campusName", "campusType", "longitude", "latitude", "appEnv", "status", DMRequester.HEADER_FEATURE_KEY, "distance", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "getAppEnv", "()Ljava/lang/String;", "getCampusName", "getCampusType", "getCityName", "getDetailedAddress", "getDistance", "()Ljava/lang/Float;", "setDistance", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getDistrictName", "getFeature", "getId", "getLatitude", "getLongitude", "getProvinceName", "getSchoolId", "getStatus", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)Lcom/tmall/campus/baseschool/bean/CampusInfo;", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CampusInfo implements Serializable {

    @Nullable
    private final String appEnv;

    @Nullable
    private final String campusName;

    @Nullable
    private final String campusType;

    @Nullable
    private final String cityName;

    @Nullable
    private final String detailedAddress;

    @Nullable
    private Float distance;

    @Nullable
    private final String districtName;

    @Nullable
    private final String feature;

    @NotNull
    private final String id;

    @Nullable
    private final String latitude;

    @Nullable
    private final String longitude;

    @Nullable
    private final String provinceName;

    @Nullable
    private final String schoolId;

    @Nullable
    private final String status;

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLatitude() {
        return this.latitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAppEnv() {
        return this.appEnv;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFeature() {
        return this.feature;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Float getDistance() {
        return this.distance;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSchoolId() {
        return this.schoolId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProvinceName() {
        return this.provinceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCityName() {
        return this.cityName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDistrictName() {
        return this.districtName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDetailedAddress() {
        return this.detailedAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCampusName() {
        return this.campusName;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCampusType() {
        return this.campusType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final CampusInfo copy(@NotNull String id, @Nullable String schoolId, @Nullable String provinceName, @Nullable String cityName, @Nullable String districtName, @Nullable String detailedAddress, @Nullable String campusName, @Nullable String campusType, @Nullable String longitude, @Nullable String latitude, @Nullable String appEnv, @Nullable String status, @Nullable String feature, @Nullable Float distance) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new CampusInfo(id, schoolId, provinceName, cityName, districtName, detailedAddress, campusName, campusType, longitude, latitude, appEnv, status, feature, distance);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CampusInfo)) {
            return false;
        }
        CampusInfo campusInfo = (CampusInfo) other;
        return Intrinsics.areEqual(this.id, campusInfo.id) && Intrinsics.areEqual(this.schoolId, campusInfo.schoolId) && Intrinsics.areEqual(this.provinceName, campusInfo.provinceName) && Intrinsics.areEqual(this.cityName, campusInfo.cityName) && Intrinsics.areEqual(this.districtName, campusInfo.districtName) && Intrinsics.areEqual(this.detailedAddress, campusInfo.detailedAddress) && Intrinsics.areEqual(this.campusName, campusInfo.campusName) && Intrinsics.areEqual(this.campusType, campusInfo.campusType) && Intrinsics.areEqual(this.longitude, campusInfo.longitude) && Intrinsics.areEqual(this.latitude, campusInfo.latitude) && Intrinsics.areEqual(this.appEnv, campusInfo.appEnv) && Intrinsics.areEqual(this.status, campusInfo.status) && Intrinsics.areEqual(this.feature, campusInfo.feature) && Intrinsics.areEqual((Object) this.distance, (Object) campusInfo.distance);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.schoolId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.provinceName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cityName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.districtName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.detailedAddress;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.campusName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.campusType;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.longitude;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.latitude;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.appEnv;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.status;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.feature;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Float f = this.distance;
        return iHashCode13 + (f != null ? f.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CampusInfo(id=" + this.id + ", schoolId=" + this.schoolId + ", provinceName=" + this.provinceName + ", cityName=" + this.cityName + ", districtName=" + this.districtName + ", detailedAddress=" + this.detailedAddress + ", campusName=" + this.campusName + ", campusType=" + this.campusType + ", longitude=" + this.longitude + ", latitude=" + this.latitude + ", appEnv=" + this.appEnv + ", status=" + this.status + ", feature=" + this.feature + ", distance=" + this.distance + DinamicTokenizer.TokenRPR;
    }

    public CampusInfo(@NotNull String id, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable Float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.schoolId = str;
        this.provinceName = str2;
        this.cityName = str3;
        this.districtName = str4;
        this.detailedAddress = str5;
        this.campusName = str6;
        this.campusType = str7;
        this.longitude = str8;
        this.latitude = str9;
        this.appEnv = str10;
        this.status = str11;
        this.feature = str12;
        this.distance = f;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getSchoolId() {
        return this.schoolId;
    }

    @Nullable
    public final String getProvinceName() {
        return this.provinceName;
    }

    @Nullable
    public final String getCityName() {
        return this.cityName;
    }

    @Nullable
    public final String getDistrictName() {
        return this.districtName;
    }

    @Nullable
    public final String getDetailedAddress() {
        return this.detailedAddress;
    }

    @Nullable
    public final String getCampusName() {
        return this.campusName;
    }

    @Nullable
    public final String getCampusType() {
        return this.campusType;
    }

    @Nullable
    public final String getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final String getLatitude() {
        return this.latitude;
    }

    @Nullable
    public final String getAppEnv() {
        return this.appEnv;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getFeature() {
        return this.feature;
    }

    @Nullable
    public final Float getDistance() {
        return this.distance;
    }

    public final void setDistance(@Nullable Float f) {
        this.distance = f;
    }
}
