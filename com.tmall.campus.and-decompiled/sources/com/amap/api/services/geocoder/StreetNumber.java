package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public final class StreetNumber implements Parcelable {
    public static final Parcelable.Creator<StreetNumber> CREATOR = new Parcelable.Creator<StreetNumber>() { // from class: com.amap.api.services.geocoder.StreetNumber.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ StreetNumber[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StreetNumber createFromParcel(Parcel parcel) {
            return m7018a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static StreetNumber m7018a(Parcel parcel) {
            return new StreetNumber(parcel, (byte) 0);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9574a;

    /* JADX INFO: renamed from: b */
    private String f9575b;

    /* JADX INFO: renamed from: c */
    private LatLonPoint f9576c;

    /* JADX INFO: renamed from: d */
    private String f9577d;

    /* JADX INFO: renamed from: e */
    private float f9578e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public /* synthetic */ StreetNumber(Parcel parcel, byte b) {
        this(parcel);
    }

    public StreetNumber() {
    }

    public final String getStreet() {
        return this.f9574a;
    }

    public final void setStreet(String str) {
        this.f9574a = str;
    }

    public final String getNumber() {
        return this.f9575b;
    }

    public final void setNumber(String str) {
        this.f9575b = str;
    }

    public final LatLonPoint getLatLonPoint() {
        return this.f9576c;
    }

    public final void setLatLonPoint(LatLonPoint latLonPoint) {
        this.f9576c = latLonPoint;
    }

    public final String getDirection() {
        return this.f9577d;
    }

    public final void setDirection(String str) {
        this.f9577d = str;
    }

    public final float getDistance() {
        return this.f9578e;
    }

    public final void setDistance(float f) {
        this.f9578e = f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9574a);
        parcel.writeString(this.f9575b);
        parcel.writeValue(this.f9576c);
        parcel.writeString(this.f9577d);
        parcel.writeFloat(this.f9578e);
    }

    private StreetNumber(Parcel parcel) {
        this.f9574a = parcel.readString();
        this.f9575b = parcel.readString();
        this.f9576c = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9577d = parcel.readString();
        this.f9578e = parcel.readFloat();
    }
}
