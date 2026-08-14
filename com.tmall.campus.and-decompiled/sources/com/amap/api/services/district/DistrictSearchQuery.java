package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.p094s.C4249j;

/* JADX INFO: loaded from: classes2.dex */
public class DistrictSearchQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator<DistrictSearchQuery> CREATOR = new Parcelable.Creator<DistrictSearchQuery>() { // from class: com.amap.api.services.district.DistrictSearchQuery.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictSearchQuery createFromParcel(Parcel parcel) {
            return m7009a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictSearchQuery[] newArray(int i) {
            return m7010a(i);
        }

        /* JADX INFO: renamed from: a */
        private static DistrictSearchQuery m7009a(Parcel parcel) {
            DistrictSearchQuery districtSearchQuery = new DistrictSearchQuery();
            districtSearchQuery.setKeywords(parcel.readString());
            districtSearchQuery.setKeywordsLevel(parcel.readString());
            districtSearchQuery.setPageNum(parcel.readInt());
            districtSearchQuery.setPageSize(parcel.readInt());
            districtSearchQuery.setShowChild(parcel.readByte() == 1);
            districtSearchQuery.setShowBoundary(parcel.readByte() == 1);
            districtSearchQuery.setShowBusinessArea(parcel.readByte() == 1);
            districtSearchQuery.setSubDistrict(parcel.readInt());
            return districtSearchQuery;
        }

        /* JADX INFO: renamed from: a */
        private static DistrictSearchQuery[] m7010a(int i) {
            return new DistrictSearchQuery[i];
        }
    };
    public static final String KEYWORDS_BUSINESS = "biz_area";
    public static final String KEYWORDS_CITY = "city";
    public static final String KEYWORDS_COUNTRY = "country";
    public static final String KEYWORDS_DISTRICT = "district";
    public static final String KEYWORDS_PROVINCE = "province";

    /* JADX INFO: renamed from: a */
    private int f9510a;

    /* JADX INFO: renamed from: b */
    private int f9511b;

    /* JADX INFO: renamed from: c */
    private String f9512c;

    /* JADX INFO: renamed from: d */
    private String f9513d;

    /* JADX INFO: renamed from: e */
    private boolean f9514e;

    /* JADX INFO: renamed from: f */
    private boolean f9515f;

    /* JADX INFO: renamed from: g */
    private boolean f9516g;

    /* JADX INFO: renamed from: h */
    private int f9517h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setShowBoundary(boolean z) {
        this.f9516g = z;
    }

    public boolean isShowBoundary() {
        return this.f9516g;
    }

    public DistrictSearchQuery() {
        this.f9510a = 1;
        this.f9511b = 20;
        this.f9514e = true;
        this.f9515f = false;
        this.f9516g = false;
        this.f9517h = 1;
    }

    public DistrictSearchQuery(String str, String str2, int i) {
        this.f9511b = 20;
        this.f9514e = true;
        this.f9515f = false;
        this.f9516g = false;
        this.f9517h = 1;
        this.f9512c = str;
        this.f9513d = str2;
        this.f9510a = i;
    }

    public DistrictSearchQuery(String str, String str2, int i, boolean z, int i2) {
        this(str, str2, i);
        this.f9514e = z;
        this.f9511b = i2;
    }

    public int getPageNum() {
        int i = this.f9510a;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    public void setPageNum(int i) {
        this.f9510a = i;
    }

    public int getPageSize() {
        return this.f9511b;
    }

    public void setPageSize(int i) {
        this.f9511b = i;
    }

    public String getKeywords() {
        return this.f9512c;
    }

    public void setKeywords(String str) {
        this.f9512c = str;
    }

    public String getKeywordsLevel() {
        return this.f9513d;
    }

    public void setKeywordsLevel(String str) {
        this.f9513d = str;
    }

    public boolean isShowChild() {
        return this.f9514e;
    }

    public void setShowChild(boolean z) {
        this.f9514e = z;
    }

    public int getSubDistrict() {
        return this.f9517h;
    }

    public void setSubDistrict(int i) {
        this.f9517h = i;
    }

    public boolean isShowBusinessArea() {
        return this.f9515f;
    }

    public void setShowBusinessArea(boolean z) {
        this.f9515f = z;
    }

    public boolean checkLevels() {
        String str = this.f9513d;
        if (str == null) {
            return false;
        }
        return str.trim().equals(KEYWORDS_COUNTRY) || this.f9513d.trim().equals(KEYWORDS_PROVINCE) || this.f9513d.trim().equals(KEYWORDS_CITY) || this.f9513d.trim().equals(KEYWORDS_DISTRICT) || this.f9513d.trim().equals(KEYWORDS_BUSINESS);
    }

    public boolean checkKeyWords() {
        String str = this.f9512c;
        return (str == null || str.trim().equalsIgnoreCase("")) ? false : true;
    }

    public int hashCode() {
        int i = ((this.f9516g ? 1231 : 1237) + 31) * 31;
        String str = this.f9512c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9513d;
        return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f9510a) * 31) + this.f9511b) * 31) + (this.f9514e ? 1231 : 1237)) * 31) + this.f9517h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DistrictSearchQuery districtSearchQuery = (DistrictSearchQuery) obj;
        if (this.f9516g != districtSearchQuery.f9516g) {
            return false;
        }
        String str = this.f9512c;
        if (str == null) {
            if (districtSearchQuery.f9512c != null) {
                return false;
            }
        } else if (!str.equals(districtSearchQuery.f9512c)) {
            return false;
        }
        return this.f9510a == districtSearchQuery.f9510a && this.f9511b == districtSearchQuery.f9511b && this.f9514e == districtSearchQuery.f9514e && this.f9517h == districtSearchQuery.f9517h;
    }

    public boolean weakEquals(DistrictSearchQuery districtSearchQuery) {
        if (this == districtSearchQuery) {
            return true;
        }
        if (districtSearchQuery == null) {
            return false;
        }
        String str = this.f9512c;
        if (str == null) {
            if (districtSearchQuery.f9512c != null) {
                return false;
            }
        } else if (!str.equals(districtSearchQuery.f9512c)) {
            return false;
        }
        return this.f9511b == districtSearchQuery.f9511b && this.f9514e == districtSearchQuery.f9514e && this.f9516g == districtSearchQuery.f9516g && this.f9517h == districtSearchQuery.f9517h;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public DistrictSearchQuery m86956clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            C4249j.m6618a(e, "DistrictSearchQuery", "clone");
        }
        DistrictSearchQuery districtSearchQuery = new DistrictSearchQuery();
        districtSearchQuery.setKeywords(this.f9512c);
        districtSearchQuery.setKeywordsLevel(this.f9513d);
        districtSearchQuery.setPageNum(this.f9510a);
        districtSearchQuery.setPageSize(this.f9511b);
        districtSearchQuery.setShowChild(this.f9514e);
        districtSearchQuery.setSubDistrict(this.f9517h);
        districtSearchQuery.setShowBoundary(this.f9516g);
        districtSearchQuery.setShowBusinessArea(this.f9515f);
        return districtSearchQuery;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9512c);
        parcel.writeString(this.f9513d);
        parcel.writeInt(this.f9510a);
        parcel.writeInt(this.f9511b);
        parcel.writeByte(this.f9514e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9516g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9515f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f9517h);
    }
}
