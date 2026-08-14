package com.tmall.campus.baseschool.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusListInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/baseschool/bean/CampusListInfo;", "", "list", "", "Lcom/tmall/campus/baseschool/bean/CampusListInfo$RemoteCampusInfo;", "fullDataTotalNum", "", "(Ljava/util/List;Ljava/lang/String;)V", "getFullDataTotalNum", "()Ljava/lang/String;", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "RemoteCampusInfo", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CampusListInfo {

    @Nullable
    private final String fullDataTotalNum;

    @Nullable
    private final List<RemoteCampusInfo> list;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CampusListInfo copy$default(CampusListInfo campusListInfo, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = campusListInfo.list;
        }
        if ((i & 2) != 0) {
            str = campusListInfo.fullDataTotalNum;
        }
        return campusListInfo.copy(list, str);
    }

    @Nullable
    public final List<RemoteCampusInfo> component1() {
        return this.list;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFullDataTotalNum() {
        return this.fullDataTotalNum;
    }

    @NotNull
    public final CampusListInfo copy(@Nullable List<RemoteCampusInfo> list, @Nullable String fullDataTotalNum) {
        return new CampusListInfo(list, fullDataTotalNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CampusListInfo)) {
            return false;
        }
        CampusListInfo campusListInfo = (CampusListInfo) other;
        return Intrinsics.areEqual(this.list, campusListInfo.list) && Intrinsics.areEqual(this.fullDataTotalNum, campusListInfo.fullDataTotalNum);
    }

    public int hashCode() {
        List<RemoteCampusInfo> list = this.list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.fullDataTotalNum;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CampusListInfo(list=" + this.list + ", fullDataTotalNum=" + this.fullDataTotalNum + DinamicTokenizer.TokenRPR;
    }

    public CampusListInfo(@Nullable List<RemoteCampusInfo> list, @Nullable String str) {
        this.list = list;
        this.fullDataTotalNum = str;
    }

    @Nullable
    public final List<RemoteCampusInfo> getList() {
        return this.list;
    }

    @Nullable
    public final String getFullDataTotalNum() {
        return this.fullDataTotalNum;
    }

    /* JADX INFO: compiled from: CampusListInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003Já\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017¨\u0006B"}, m86443d2 = {"Lcom/tmall/campus/baseschool/bean/CampusListInfo$RemoteCampusInfo;", "", "id", "", "schoolId", "provinceName", "cityName", "districtName", "provinceCode", "cityCode", "districtCode", "detailedAddress", "campusName", "campusType", "longitude", "latitude", "appEnv", "status", "population", "remark", "schoolName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppEnv", "()Ljava/lang/String;", "getCampusName", "getCampusType", "getCityCode", "getCityName", "getDetailedAddress", "getDistrictCode", "getDistrictName", "getId", "getLatitude", "getLongitude", "getPopulation", "getProvinceCode", "getProvinceName", "getRemark", "getSchoolId", "getSchoolName", "getStatus", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class RemoteCampusInfo {

        @Nullable
        private final String appEnv;

        @Nullable
        private final String campusName;

        @Nullable
        private final String campusType;

        @Nullable
        private final String cityCode;

        @Nullable
        private final String cityName;

        @Nullable
        private final String detailedAddress;

        @Nullable
        private final String districtCode;

        @Nullable
        private final String districtName;

        @Nullable
        private final String id;

        @Nullable
        private final String latitude;

        @Nullable
        private final String longitude;

        @Nullable
        private final String population;

        @Nullable
        private final String provinceCode;

        @Nullable
        private final String provinceName;

        @Nullable
        private final String remark;

        @Nullable
        private final String schoolId;

        @Nullable
        private final String schoolName;

        @Nullable
        private final String status;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCampusName() {
            return this.campusName;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getCampusType() {
            return this.campusType;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getLongitude() {
            return this.longitude;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getLatitude() {
            return this.latitude;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getAppEnv() {
            return this.appEnv;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getPopulation() {
            return this.population;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getRemark() {
            return this.remark;
        }

        @Nullable
        /* JADX INFO: renamed from: component18, reason: from getter */
        public final String getSchoolName() {
            return this.schoolName;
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
        public final String getProvinceCode() {
            return this.provinceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCityCode() {
            return this.cityCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDistrictCode() {
            return this.districtCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getDetailedAddress() {
            return this.detailedAddress;
        }

        @NotNull
        public final RemoteCampusInfo copy(@Nullable String id, @Nullable String schoolId, @Nullable String provinceName, @Nullable String cityName, @Nullable String districtName, @Nullable String provinceCode, @Nullable String cityCode, @Nullable String districtCode, @Nullable String detailedAddress, @Nullable String campusName, @Nullable String campusType, @Nullable String longitude, @Nullable String latitude, @Nullable String appEnv, @Nullable String status, @Nullable String population, @Nullable String remark, @Nullable String schoolName) {
            return new RemoteCampusInfo(id, schoolId, provinceName, cityName, districtName, provinceCode, cityCode, districtCode, detailedAddress, campusName, campusType, longitude, latitude, appEnv, status, population, remark, schoolName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemoteCampusInfo)) {
                return false;
            }
            RemoteCampusInfo remoteCampusInfo = (RemoteCampusInfo) other;
            return Intrinsics.areEqual(this.id, remoteCampusInfo.id) && Intrinsics.areEqual(this.schoolId, remoteCampusInfo.schoolId) && Intrinsics.areEqual(this.provinceName, remoteCampusInfo.provinceName) && Intrinsics.areEqual(this.cityName, remoteCampusInfo.cityName) && Intrinsics.areEqual(this.districtName, remoteCampusInfo.districtName) && Intrinsics.areEqual(this.provinceCode, remoteCampusInfo.provinceCode) && Intrinsics.areEqual(this.cityCode, remoteCampusInfo.cityCode) && Intrinsics.areEqual(this.districtCode, remoteCampusInfo.districtCode) && Intrinsics.areEqual(this.detailedAddress, remoteCampusInfo.detailedAddress) && Intrinsics.areEqual(this.campusName, remoteCampusInfo.campusName) && Intrinsics.areEqual(this.campusType, remoteCampusInfo.campusType) && Intrinsics.areEqual(this.longitude, remoteCampusInfo.longitude) && Intrinsics.areEqual(this.latitude, remoteCampusInfo.latitude) && Intrinsics.areEqual(this.appEnv, remoteCampusInfo.appEnv) && Intrinsics.areEqual(this.status, remoteCampusInfo.status) && Intrinsics.areEqual(this.population, remoteCampusInfo.population) && Intrinsics.areEqual(this.remark, remoteCampusInfo.remark) && Intrinsics.areEqual(this.schoolName, remoteCampusInfo.schoolName);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.schoolId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.provinceName;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.cityName;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.districtName;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.provinceCode;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.cityCode;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.districtCode;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.detailedAddress;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.campusName;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.campusType;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.longitude;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.latitude;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.appEnv;
            int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.status;
            int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
            String str16 = this.population;
            int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
            String str17 = this.remark;
            int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
            String str18 = this.schoolName;
            return iHashCode17 + (str18 != null ? str18.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RemoteCampusInfo(id=" + this.id + ", schoolId=" + this.schoolId + ", provinceName=" + this.provinceName + ", cityName=" + this.cityName + ", districtName=" + this.districtName + ", provinceCode=" + this.provinceCode + ", cityCode=" + this.cityCode + ", districtCode=" + this.districtCode + ", detailedAddress=" + this.detailedAddress + ", campusName=" + this.campusName + ", campusType=" + this.campusType + ", longitude=" + this.longitude + ", latitude=" + this.latitude + ", appEnv=" + this.appEnv + ", status=" + this.status + ", population=" + this.population + ", remark=" + this.remark + ", schoolName=" + this.schoolName + DinamicTokenizer.TokenRPR;
        }

        public RemoteCampusInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18) {
            this.id = str;
            this.schoolId = str2;
            this.provinceName = str3;
            this.cityName = str4;
            this.districtName = str5;
            this.provinceCode = str6;
            this.cityCode = str7;
            this.districtCode = str8;
            this.detailedAddress = str9;
            this.campusName = str10;
            this.campusType = str11;
            this.longitude = str12;
            this.latitude = str13;
            this.appEnv = str14;
            this.status = str15;
            this.population = str16;
            this.remark = str17;
            this.schoolName = str18;
        }

        @Nullable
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
        public final String getProvinceCode() {
            return this.provinceCode;
        }

        @Nullable
        public final String getCityCode() {
            return this.cityCode;
        }

        @Nullable
        public final String getDistrictCode() {
            return this.districtCode;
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
        public final String getPopulation() {
            return this.population;
        }

        @Nullable
        public final String getRemark() {
            return this.remark;
        }

        @Nullable
        public final String getSchoolName() {
            return this.schoolName;
        }
    }
}
