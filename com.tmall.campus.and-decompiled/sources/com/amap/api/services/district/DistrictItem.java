package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class DistrictItem implements Parcelable {
    public static final Parcelable.Creator<DistrictItem> CREATOR = new Parcelable.Creator<DistrictItem>() { // from class: com.amap.api.services.district.DistrictItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictItem createFromParcel(Parcel parcel) {
            return m7005a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictItem[] newArray(int i) {
            return m7006a(i);
        }

        /* JADX INFO: renamed from: a */
        private static DistrictItem m7005a(Parcel parcel) {
            return new DistrictItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DistrictItem[] m7006a(int i) {
            return new DistrictItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9497a;

    /* JADX INFO: renamed from: b */
    private String f9498b;

    /* JADX INFO: renamed from: c */
    private String f9499c;

    /* JADX INFO: renamed from: d */
    private LatLonPoint f9500d;

    /* JADX INFO: renamed from: e */
    private String f9501e;

    /* JADX INFO: renamed from: f */
    private List<DistrictItem> f9502f;

    /* JADX INFO: renamed from: g */
    private String[] f9503g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9497a);
        parcel.writeString(this.f9498b);
        parcel.writeString(this.f9499c);
        parcel.writeParcelable(this.f9500d, i);
        parcel.writeString(this.f9501e);
        parcel.writeTypedList(this.f9502f);
        parcel.writeInt(this.f9503g.length);
        parcel.writeStringArray(this.f9503g);
    }

    public final void setDistrictBoundary(String[] strArr) {
        this.f9503g = strArr;
    }

    public final String[] districtBoundary() {
        return this.f9503g;
    }

    public DistrictItem() {
        this.f9502f = new ArrayList();
        this.f9503g = new String[0];
    }

    public DistrictItem(String str, String str2, String str3, LatLonPoint latLonPoint, String str4) {
        this.f9502f = new ArrayList();
        this.f9503g = new String[0];
        this.f9499c = str;
        this.f9497a = str2;
        this.f9498b = str3;
        this.f9500d = latLonPoint;
        this.f9501e = str4;
    }

    public final String getCitycode() {
        return this.f9497a;
    }

    public final void setCitycode(String str) {
        this.f9497a = str;
    }

    public final String getAdcode() {
        return this.f9498b;
    }

    public final void setAdcode(String str) {
        this.f9498b = str;
    }

    public final String getName() {
        return this.f9499c;
    }

    public final void setName(String str) {
        this.f9499c = str;
    }

    public final LatLonPoint getCenter() {
        return this.f9500d;
    }

    public final void setCenter(LatLonPoint latLonPoint) {
        this.f9500d = latLonPoint;
    }

    public final String getLevel() {
        return this.f9501e;
    }

    public final void setLevel(String str) {
        this.f9501e = str;
    }

    public final List<DistrictItem> getSubDistrict() {
        return this.f9502f;
    }

    public final void setSubDistrict(ArrayList<DistrictItem> arrayList) {
        this.f9502f = arrayList;
    }

    public DistrictItem(Parcel parcel) {
        this.f9502f = new ArrayList();
        this.f9503g = new String[0];
        this.f9497a = parcel.readString();
        this.f9498b = parcel.readString();
        this.f9499c = parcel.readString();
        this.f9500d = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f9501e = parcel.readString();
        this.f9502f = parcel.createTypedArrayList(CREATOR);
        String[] strArr = new String[parcel.readInt()];
        this.f9503g = strArr;
        parcel.readStringArray(strArr);
    }

    public final int hashCode() {
        String str = this.f9498b;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        LatLonPoint latLonPoint = this.f9500d;
        int iHashCode2 = (iHashCode + (latLonPoint == null ? 0 : latLonPoint.hashCode())) * 31;
        String str2 = this.f9497a;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Arrays.hashCode(this.f9503g)) * 31;
        List<DistrictItem> list = this.f9502f;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.f9501e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f9499c;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DistrictItem.class != obj.getClass()) {
            return false;
        }
        DistrictItem districtItem = (DistrictItem) obj;
        String str = this.f9498b;
        if (str == null) {
            if (districtItem.f9498b != null) {
                return false;
            }
        } else if (!str.equals(districtItem.f9498b)) {
            return false;
        }
        LatLonPoint latLonPoint = this.f9500d;
        if (latLonPoint == null) {
            if (districtItem.f9500d != null) {
                return false;
            }
        } else if (!latLonPoint.equals(districtItem.f9500d)) {
            return false;
        }
        String str2 = this.f9497a;
        if (str2 == null) {
            if (districtItem.f9497a != null) {
                return false;
            }
        } else if (!str2.equals(districtItem.f9497a)) {
            return false;
        }
        if (!Arrays.equals(this.f9503g, districtItem.f9503g)) {
            return false;
        }
        List<DistrictItem> list = this.f9502f;
        if (list == null) {
            if (districtItem.f9502f != null) {
                return false;
            }
        } else if (!list.equals(districtItem.f9502f)) {
            return false;
        }
        String str3 = this.f9501e;
        if (str3 == null) {
            if (districtItem.f9501e != null) {
                return false;
            }
        } else if (!str3.equals(districtItem.f9501e)) {
            return false;
        }
        String str4 = this.f9499c;
        if (str4 == null) {
            if (districtItem.f9499c != null) {
                return false;
            }
        } else if (!str4.equals(districtItem.f9499c)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return "DistrictItem [mCitycode=" + this.f9497a + ", mAdcode=" + this.f9498b + ", mName=" + this.f9499c + ", mCenter=" + this.f9500d + ", mLevel=" + this.f9501e + ", mDistricts=" + this.f9502f + "]";
    }
}
