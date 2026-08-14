package com.amap.api.services.road;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class Road implements Parcelable {
    public static final Parcelable.Creator<Road> CREATOR = new Parcelable.Creator<Road>() { // from class: com.amap.api.services.road.Road.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Road[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Road createFromParcel(Parcel parcel) {
            return m7045a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static Road m7045a(Parcel parcel) {
            return new Road(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9712a;

    /* JADX INFO: renamed from: b */
    private String f9713b;

    /* JADX INFO: renamed from: c */
    private String f9714c;

    /* JADX INFO: renamed from: d */
    private float f9715d;

    /* JADX INFO: renamed from: e */
    private String f9716e;

    /* JADX INFO: renamed from: f */
    private LatLonPoint f9717f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Road() {
    }

    public Road(String str, String str2) {
        this.f9712a = str;
        this.f9713b = str2;
    }

    public void setId(String str) {
        this.f9712a = str;
    }

    public void setName(String str) {
        this.f9713b = str;
    }

    public String getCityCode() {
        return this.f9714c;
    }

    public void setCityCode(String str) {
        this.f9714c = str;
    }

    public float getRoadWidth() {
        return this.f9715d;
    }

    public void setRoadWidth(float f) {
        this.f9715d = f;
    }

    public String getType() {
        return this.f9716e;
    }

    public void setType(String str) {
        this.f9716e = str;
    }

    public LatLonPoint getCenterPoint() {
        return this.f9717f;
    }

    public void setCenterPoint(LatLonPoint latLonPoint) {
        this.f9717f = latLonPoint;
    }

    public String getId() {
        return this.f9712a;
    }

    public String getName() {
        return this.f9713b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9712a);
        parcel.writeString(this.f9713b);
        parcel.writeString(this.f9714c);
        parcel.writeFloat(this.f9715d);
        parcel.writeString(this.f9716e);
        parcel.writeValue(this.f9717f);
    }

    public Road(Parcel parcel) {
        this.f9712a = parcel.readString();
        this.f9713b = parcel.readString();
        this.f9714c = parcel.readString();
        this.f9715d = parcel.readFloat();
        this.f9716e = parcel.readString();
        this.f9717f = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
    }
}
