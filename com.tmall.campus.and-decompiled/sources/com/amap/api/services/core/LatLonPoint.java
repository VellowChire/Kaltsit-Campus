package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class LatLonPoint implements Parcelable {
    public static final Parcelable.Creator<LatLonPoint> CREATOR = new Parcelable.Creator<LatLonPoint>() { // from class: com.amap.api.services.core.LatLonPoint.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LatLonPoint createFromParcel(Parcel parcel) {
            return m6997a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LatLonPoint[] newArray(int i) {
            return m6998a(i);
        }

        /* JADX INFO: renamed from: a */
        private static LatLonPoint m6997a(Parcel parcel) {
            return new LatLonPoint(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static LatLonPoint[] m6998a(int i) {
            return new LatLonPoint[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private double f9440a;

    /* JADX INFO: renamed from: b */
    private double f9441b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint(double d, double d2) {
        this.f9440a = d;
        this.f9441b = d2;
    }

    public double getLongitude() {
        return this.f9441b;
    }

    public void setLongitude(double d) {
        this.f9441b = d;
    }

    public double getLatitude() {
        return this.f9440a;
    }

    public void setLatitude(double d) {
        this.f9440a = d;
    }

    public LatLonPoint copy() {
        return new LatLonPoint(this.f9440a, this.f9441b);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f9440a);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f9441b);
        return (i * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LatLonPoint latLonPoint = (LatLonPoint) obj;
        return Double.doubleToLongBits(this.f9440a) == Double.doubleToLongBits(latLonPoint.f9440a) && Double.doubleToLongBits(this.f9441b) == Double.doubleToLongBits(latLonPoint.f9441b);
    }

    public String toString() {
        return this.f9440a + SymbolExpUtil.SYMBOL_COMMA + this.f9441b;
    }

    public LatLonPoint(Parcel parcel) {
        this.f9440a = parcel.readDouble();
        this.f9441b = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.f9440a);
        parcel.writeDouble(this.f9441b);
    }
}
