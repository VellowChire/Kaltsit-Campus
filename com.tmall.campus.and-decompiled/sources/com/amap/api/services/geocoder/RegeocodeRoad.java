package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public final class RegeocodeRoad implements Parcelable {
    public static final Parcelable.Creator<RegeocodeRoad> CREATOR = new Parcelable.Creator<RegeocodeRoad>() { // from class: com.amap.api.services.geocoder.RegeocodeRoad.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RegeocodeRoad[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RegeocodeRoad createFromParcel(Parcel parcel) {
            return m7017a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RegeocodeRoad m7017a(Parcel parcel) {
            return new RegeocodeRoad(parcel, (byte) 0);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9569a;

    /* JADX INFO: renamed from: b */
    private String f9570b;

    /* JADX INFO: renamed from: c */
    private float f9571c;

    /* JADX INFO: renamed from: d */
    private String f9572d;

    /* JADX INFO: renamed from: e */
    private LatLonPoint f9573e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public /* synthetic */ RegeocodeRoad(Parcel parcel, byte b) {
        this(parcel);
    }

    public RegeocodeRoad() {
    }

    public final String getId() {
        return this.f9569a;
    }

    public final void setId(String str) {
        this.f9569a = str;
    }

    public final String getName() {
        return this.f9570b;
    }

    public final void setName(String str) {
        this.f9570b = str;
    }

    public final float getDistance() {
        return this.f9571c;
    }

    public final void setDistance(float f) {
        this.f9571c = f;
    }

    public final String getDirection() {
        return this.f9572d;
    }

    public final void setDirection(String str) {
        this.f9572d = str;
    }

    public final LatLonPoint getLatLngPoint() {
        return this.f9573e;
    }

    public final void setLatLngPoint(LatLonPoint latLonPoint) {
        this.f9573e = latLonPoint;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9569a);
        parcel.writeString(this.f9570b);
        parcel.writeFloat(this.f9571c);
        parcel.writeString(this.f9572d);
        parcel.writeValue(this.f9573e);
    }

    private RegeocodeRoad(Parcel parcel) {
        this.f9569a = parcel.readString();
        this.f9570b = parcel.readString();
        this.f9571c = parcel.readFloat();
        this.f9572d = parcel.readString();
        this.f9573e = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
    }
}
