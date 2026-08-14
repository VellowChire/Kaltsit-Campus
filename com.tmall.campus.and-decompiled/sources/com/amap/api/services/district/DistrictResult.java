package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class DistrictResult implements Parcelable {
    public Parcelable.Creator<DistrictResult> CREATOR;

    /* JADX INFO: renamed from: a */
    private DistrictSearchQuery f9504a;

    /* JADX INFO: renamed from: b */
    private ArrayList<DistrictItem> f9505b;

    /* JADX INFO: renamed from: c */
    private int f9506c;

    /* JADX INFO: renamed from: d */
    private AMapException f9507d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public DistrictResult(DistrictSearchQuery districtSearchQuery, ArrayList<DistrictItem> arrayList) {
        this.f9505b = new ArrayList<>();
        this.CREATOR = new Parcelable.Creator<DistrictResult>() { // from class: com.amap.api.services.district.DistrictResult.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DistrictResult createFromParcel(Parcel parcel) {
                return m7007a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DistrictResult[] newArray(int i) {
                return m7008a(i);
            }

            /* JADX INFO: renamed from: a */
            private static DistrictResult m7007a(Parcel parcel) {
                return new DistrictResult(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static DistrictResult[] m7008a(int i) {
                return new DistrictResult[i];
            }
        };
        this.f9504a = districtSearchQuery;
        this.f9505b = arrayList;
    }

    public DistrictResult() {
        this.f9505b = new ArrayList<>();
        this.CREATOR = new Parcelable.Creator<DistrictResult>() { // from class: com.amap.api.services.district.DistrictResult.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DistrictResult createFromParcel(Parcel parcel) {
                return m7007a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DistrictResult[] newArray(int i) {
                return m7008a(i);
            }

            /* JADX INFO: renamed from: a */
            private static DistrictResult m7007a(Parcel parcel) {
                return new DistrictResult(parcel);
            }

            /* JADX INFO: renamed from: a */
            private static DistrictResult[] m7008a(int i) {
                return new DistrictResult[i];
            }
        };
    }

    public final ArrayList<DistrictItem> getDistrict() {
        return this.f9505b;
    }

    public final void setDistrict(ArrayList<DistrictItem> arrayList) {
        this.f9505b = arrayList;
    }

    public final DistrictSearchQuery getQuery() {
        return this.f9504a;
    }

    public final void setQuery(DistrictSearchQuery districtSearchQuery) {
        this.f9504a = districtSearchQuery;
    }

    public final int getPageCount() {
        return this.f9506c;
    }

    public final void setPageCount(int i) {
        this.f9506c = i;
    }

    public final AMapException getAMapException() {
        return this.f9507d;
    }

    public final void setAMapException(AMapException aMapException) {
        this.f9507d = aMapException;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f9504a, i);
        parcel.writeTypedList(this.f9505b);
    }

    public DistrictResult(Parcel parcel) {
        this.f9505b = new ArrayList<>();
        this.CREATOR = new Parcelable.Creator<DistrictResult>() { // from class: com.amap.api.services.district.DistrictResult.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DistrictResult createFromParcel(Parcel parcel2) {
                return m7007a(parcel2);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DistrictResult[] newArray(int i) {
                return m7008a(i);
            }

            /* JADX INFO: renamed from: a */
            private static DistrictResult m7007a(Parcel parcel2) {
                return new DistrictResult(parcel2);
            }

            /* JADX INFO: renamed from: a */
            private static DistrictResult[] m7008a(int i) {
                return new DistrictResult[i];
            }
        };
        this.f9504a = (DistrictSearchQuery) parcel.readParcelable(DistrictSearchQuery.class.getClassLoader());
        this.f9505b = parcel.createTypedArrayList(DistrictItem.CREATOR);
    }

    public final int hashCode() {
        DistrictSearchQuery districtSearchQuery = this.f9504a;
        int iHashCode = ((districtSearchQuery == null ? 0 : districtSearchQuery.hashCode()) + 31) * 31;
        ArrayList<DistrictItem> arrayList = this.f9505b;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DistrictResult.class != obj.getClass()) {
            return false;
        }
        DistrictResult districtResult = (DistrictResult) obj;
        DistrictSearchQuery districtSearchQuery = this.f9504a;
        if (districtSearchQuery == null) {
            if (districtResult.f9504a != null) {
                return false;
            }
        } else if (!districtSearchQuery.equals(districtResult.f9504a)) {
            return false;
        }
        ArrayList<DistrictItem> arrayList = this.f9505b;
        if (arrayList == null) {
            if (districtResult.f9505b != null) {
                return false;
            }
        } else if (!arrayList.equals(districtResult.f9505b)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return "DistrictResult [mDisQuery=" + this.f9504a + ", mDistricts=" + this.f9505b + "]";
    }
}
