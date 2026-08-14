package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class TaxiItem implements Parcelable {
    public static final Parcelable.Creator<TaxiItem> CREATOR = new Parcelable.Creator<TaxiItem>() { // from class: com.amap.api.services.route.TaxiItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TaxiItem createFromParcel(Parcel parcel) {
            return m7124a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TaxiItem[] newArray(int i) {
            return m7125a(i);
        }

        /* JADX INFO: renamed from: a */
        private static TaxiItem m7124a(Parcel parcel) {
            return new TaxiItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static TaxiItem[] m7125a(int i) {
            return new TaxiItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private LatLonPoint f10012a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f10013b;

    /* JADX INFO: renamed from: c */
    private float f10014c;

    /* JADX INFO: renamed from: d */
    private float f10015d;

    /* JADX INFO: renamed from: e */
    private String f10016e;

    /* JADX INFO: renamed from: f */
    private String f10017f;

    public TaxiItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint getOrigin() {
        return this.f10012a;
    }

    public LatLonPoint getDestination() {
        return this.f10013b;
    }

    public float getDistance() {
        return this.f10014c;
    }

    public float getDuration() {
        return this.f10015d;
    }

    public String getmSname() {
        return this.f10016e;
    }

    public String getmTname() {
        return this.f10017f;
    }

    public void setOrigin(LatLonPoint latLonPoint) {
        this.f10012a = latLonPoint;
    }

    public void setDestination(LatLonPoint latLonPoint) {
        this.f10013b = latLonPoint;
    }

    public void setDistance(float f) {
        this.f10014c = f;
    }

    public void setDuration(float f) {
        this.f10015d = f;
    }

    public void setSname(String str) {
        this.f10016e = str;
    }

    public void setTname(String str) {
        this.f10017f = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f10012a, i);
        parcel.writeParcelable(this.f10013b, i);
        parcel.writeFloat(this.f10014c);
        parcel.writeFloat(this.f10015d);
        parcel.writeString(this.f10016e);
        parcel.writeString(this.f10017f);
    }

    public TaxiItem(Parcel parcel) {
        this.f10012a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f10013b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f10014c = parcel.readFloat();
        this.f10015d = parcel.readFloat();
        this.f10016e = parcel.readString();
        this.f10017f = parcel.readString();
    }
}
