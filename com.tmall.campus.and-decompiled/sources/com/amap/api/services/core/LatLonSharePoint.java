package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class LatLonSharePoint extends LatLonPoint implements Parcelable {
    public static final Parcelable.Creator<LatLonSharePoint> CREATOR = new Parcelable.Creator<LatLonSharePoint>() { // from class: com.amap.api.services.core.LatLonSharePoint.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LatLonSharePoint createFromParcel(Parcel parcel) {
            return m6999a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LatLonSharePoint[] newArray(int i) {
            return m7000a(i);
        }

        /* JADX INFO: renamed from: a */
        private static LatLonSharePoint m6999a(Parcel parcel) {
            return new LatLonSharePoint(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static LatLonSharePoint[] m7000a(int i) {
            return new LatLonSharePoint[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9442a;

    @Override // com.amap.api.services.core.LatLonPoint, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonSharePoint(double d, double d2, String str) {
        super(d, d2);
        this.f9442a = str;
    }

    public String getSharePointName() {
        return this.f9442a;
    }

    public void setSharePointName(String str) {
        this.f9442a = str;
    }

    public LatLonSharePoint(Parcel parcel) {
        super(parcel);
        this.f9442a = parcel.readString();
    }

    @Override // com.amap.api.services.core.LatLonPoint, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f9442a);
    }

    @Override // com.amap.api.services.core.LatLonPoint
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f9442a;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // com.amap.api.services.core.LatLonPoint
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        LatLonSharePoint latLonSharePoint = (LatLonSharePoint) obj;
        String str = this.f9442a;
        if (str == null) {
            if (latLonSharePoint.f9442a != null) {
                return false;
            }
        } else if (!str.equals(latLonSharePoint.f9442a)) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.services.core.LatLonPoint
    public String toString() {
        return super.toString() + SymbolExpUtil.SYMBOL_COMMA + this.f9442a;
    }
}
