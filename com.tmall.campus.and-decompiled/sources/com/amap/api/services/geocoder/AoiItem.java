package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class AoiItem implements Parcelable {
    public static final Parcelable.Creator<AoiItem> CREATOR = new Parcelable.Creator<AoiItem>() { // from class: com.amap.api.services.geocoder.AoiItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AoiItem createFromParcel(Parcel parcel) {
            return m7011a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AoiItem[] newArray(int i) {
            return m7012a(i);
        }

        /* JADX INFO: renamed from: a */
        private static AoiItem m7011a(Parcel parcel) {
            return new AoiItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static AoiItem[] m7012a(int i) {
            return new AoiItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9518a;

    /* JADX INFO: renamed from: b */
    private String f9519b;

    /* JADX INFO: renamed from: c */
    private String f9520c;

    /* JADX INFO: renamed from: d */
    private LatLonPoint f9521d;

    /* JADX INFO: renamed from: e */
    private Float f9522e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AoiItem() {
    }

    public String getAoiId() {
        return this.f9518a;
    }

    public String getAoiName() {
        return this.f9519b;
    }

    public String getAdCode() {
        return this.f9520c;
    }

    public LatLonPoint getAoiCenterPoint() {
        return this.f9521d;
    }

    public Float getAoiArea() {
        return this.f9522e;
    }

    public void setId(String str) {
        this.f9518a = str;
    }

    public void setName(String str) {
        this.f9519b = str;
    }

    public void setAdcode(String str) {
        this.f9520c = str;
    }

    public void setLocation(LatLonPoint latLonPoint) {
        this.f9521d = latLonPoint;
    }

    public void setArea(Float f) {
        this.f9522e = f;
    }

    public AoiItem(Parcel parcel) {
        this.f9518a = parcel.readString();
        this.f9519b = parcel.readString();
        this.f9520c = parcel.readString();
        this.f9521d = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f9522e = Float.valueOf(parcel.readFloat());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9518a);
        parcel.writeString(this.f9519b);
        parcel.writeString(this.f9520c);
        parcel.writeParcelable(this.f9521d, i);
        parcel.writeFloat(this.f9522e.floatValue());
    }
}
