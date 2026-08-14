package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public final class GeocodeAddress implements Parcelable {
    public static final Parcelable.Creator<GeocodeAddress> CREATOR = new Parcelable.Creator<GeocodeAddress>() { // from class: com.amap.api.services.geocoder.GeocodeAddress.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ GeocodeAddress[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ GeocodeAddress createFromParcel(Parcel parcel) {
            return m7015a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static GeocodeAddress m7015a(Parcel parcel) {
            return new GeocodeAddress(parcel, (byte) 0);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9525a;

    /* JADX INFO: renamed from: b */
    private String f9526b;

    /* JADX INFO: renamed from: c */
    private String f9527c;

    /* JADX INFO: renamed from: d */
    private String f9528d;

    /* JADX INFO: renamed from: e */
    private String f9529e;

    /* JADX INFO: renamed from: f */
    private String f9530f;

    /* JADX INFO: renamed from: g */
    private String f9531g;

    /* JADX INFO: renamed from: h */
    private String f9532h;

    /* JADX INFO: renamed from: i */
    private LatLonPoint f9533i;

    /* JADX INFO: renamed from: j */
    private String f9534j;

    /* JADX INFO: renamed from: k */
    private String f9535k;

    /* JADX INFO: renamed from: l */
    private String f9536l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public /* synthetic */ GeocodeAddress(Parcel parcel, byte b) {
        this(parcel);
    }

    public GeocodeAddress() {
    }

    public final String getFormatAddress() {
        return this.f9525a;
    }

    public final void setFormatAddress(String str) {
        this.f9525a = str;
    }

    public final String getProvince() {
        return this.f9526b;
    }

    public final void setProvince(String str) {
        this.f9526b = str;
    }

    public final String getCity() {
        return this.f9527c;
    }

    public final void setCity(String str) {
        this.f9527c = str;
    }

    public final String getDistrict() {
        return this.f9528d;
    }

    public final void setDistrict(String str) {
        this.f9528d = str;
    }

    public final String getTownship() {
        return this.f9529e;
    }

    public final void setTownship(String str) {
        this.f9529e = str;
    }

    public final String getNeighborhood() {
        return this.f9530f;
    }

    public final void setNeighborhood(String str) {
        this.f9530f = str;
    }

    public final String getBuilding() {
        return this.f9531g;
    }

    public final void setBuilding(String str) {
        this.f9531g = str;
    }

    public final String getAdcode() {
        return this.f9532h;
    }

    public final void setAdcode(String str) {
        this.f9532h = str;
    }

    public final LatLonPoint getLatLonPoint() {
        return this.f9533i;
    }

    public final void setLatLonPoint(LatLonPoint latLonPoint) {
        this.f9533i = latLonPoint;
    }

    public final String getLevel() {
        return this.f9534j;
    }

    public final void setLevel(String str) {
        this.f9534j = str;
    }

    public final String getCountry() {
        return this.f9535k;
    }

    public final void setCountry(String str) {
        this.f9535k = str;
    }

    public final String getPostcode() {
        return this.f9536l;
    }

    public final void setPostcode(String str) {
        this.f9536l = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9525a);
        parcel.writeString(this.f9526b);
        parcel.writeString(this.f9527c);
        parcel.writeString(this.f9528d);
        parcel.writeString(this.f9529e);
        parcel.writeString(this.f9530f);
        parcel.writeString(this.f9531g);
        parcel.writeString(this.f9532h);
        parcel.writeValue(this.f9533i);
        parcel.writeString(this.f9534j);
        parcel.writeString(this.f9535k);
        parcel.writeString(this.f9536l);
    }

    private GeocodeAddress(Parcel parcel) {
        this.f9525a = parcel.readString();
        this.f9526b = parcel.readString();
        this.f9527c = parcel.readString();
        this.f9528d = parcel.readString();
        this.f9529e = parcel.readString();
        this.f9530f = parcel.readString();
        this.f9531g = parcel.readString();
        this.f9532h = parcel.readString();
        this.f9533i = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9534j = parcel.readString();
        this.f9535k = parcel.readString();
        this.f9536l = parcel.readString();
    }
}
