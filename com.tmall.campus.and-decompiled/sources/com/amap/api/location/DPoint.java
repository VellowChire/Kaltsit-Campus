package com.amap.api.location;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class DPoint implements Parcelable {
    public static final Parcelable.Creator<DPoint> CREATOR = new Parcelable.Creator<DPoint>() { // from class: com.amap.api.location.DPoint.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DPoint createFromParcel(Parcel parcel) {
            return m6816a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DPoint[] newArray(int i) {
            return m6817a(i);
        }

        /* JADX INFO: renamed from: a */
        private static DPoint m6816a(Parcel parcel) {
            return new DPoint(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DPoint[] m6817a(int i) {
            return new DPoint[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private double f9165a;

    /* JADX INFO: renamed from: b */
    private double f9166b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DPoint() {
        this.f9165a = 0.0d;
        this.f9166b = 0.0d;
    }

    public DPoint(double d, double d2) {
        this.f9165a = 0.0d;
        this.f9166b = 0.0d;
        d2 = d2 > 180.0d ? 180.0d : d2;
        d2 = d2 < -180.0d ? -180.0d : d2;
        d = d > 90.0d ? 90.0d : d;
        d = d < -90.0d ? -90.0d : d;
        this.f9165a = d2;
        this.f9166b = d;
    }

    public double getLongitude() {
        return this.f9165a;
    }

    public void setLongitude(double d) {
        if (d > 180.0d) {
            d = 180.0d;
        }
        if (d < -180.0d) {
            d = -180.0d;
        }
        this.f9165a = d;
    }

    public double getLatitude() {
        return this.f9166b;
    }

    public void setLatitude(double d) {
        if (d > 90.0d) {
            d = 90.0d;
        }
        if (d < -90.0d) {
            d = -90.0d;
        }
        this.f9166b = d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DPoint)) {
            return false;
        }
        DPoint dPoint = (DPoint) obj;
        return this.f9166b == dPoint.f9166b && this.f9165a == dPoint.f9165a;
    }

    public int hashCode() {
        return Double.valueOf((this.f9166b + this.f9165a) * 1000000.0d).intValue();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.f9165a);
        parcel.writeDouble(this.f9166b);
    }

    public DPoint(Parcel parcel) {
        this.f9165a = 0.0d;
        this.f9166b = 0.0d;
        this.f9165a = parcel.readDouble();
        this.f9166b = parcel.readDouble();
    }
}
