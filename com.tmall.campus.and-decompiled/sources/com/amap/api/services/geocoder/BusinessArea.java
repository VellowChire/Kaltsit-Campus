package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class BusinessArea implements Parcelable {
    public static final Parcelable.Creator<BusinessArea> CREATOR = new Parcelable.Creator<BusinessArea>() { // from class: com.amap.api.services.geocoder.BusinessArea.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusinessArea createFromParcel(Parcel parcel) {
            return m7013a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusinessArea[] newArray(int i) {
            return m7014a(i);
        }

        /* JADX INFO: renamed from: a */
        private static BusinessArea m7013a(Parcel parcel) {
            return new BusinessArea(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static BusinessArea[] m7014a(int i) {
            return new BusinessArea[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private LatLonPoint f9523a;

    /* JADX INFO: renamed from: b */
    private String f9524b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BusinessArea() {
    }

    public LatLonPoint getCenterPoint() {
        return this.f9523a;
    }

    public void setCenterPoint(LatLonPoint latLonPoint) {
        this.f9523a = latLonPoint;
    }

    public String getName() {
        return this.f9524b;
    }

    public void setName(String str) {
        this.f9524b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f9523a, i);
        parcel.writeString(this.f9524b);
    }

    public BusinessArea(Parcel parcel) {
        this.f9523a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f9524b = parcel.readString();
    }
}
