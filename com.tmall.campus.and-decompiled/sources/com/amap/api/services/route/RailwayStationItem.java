package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class RailwayStationItem implements Parcelable {
    public static final Parcelable.Creator<RailwayStationItem> CREATOR = new Parcelable.Creator<RailwayStationItem>() { // from class: com.amap.api.services.route.RailwayStationItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RailwayStationItem createFromParcel(Parcel parcel) {
            return m7079a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RailwayStationItem[] newArray(int i) {
            return m7080a(i);
        }

        /* JADX INFO: renamed from: a */
        private static RailwayStationItem m7079a(Parcel parcel) {
            return new RailwayStationItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RailwayStationItem[] m7080a(int i) {
            return new RailwayStationItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9847a;

    /* JADX INFO: renamed from: b */
    private String f9848b;

    /* JADX INFO: renamed from: c */
    private LatLonPoint f9849c;

    /* JADX INFO: renamed from: d */
    private String f9850d;

    /* JADX INFO: renamed from: e */
    private String f9851e;

    /* JADX INFO: renamed from: f */
    private boolean f9852f;

    /* JADX INFO: renamed from: g */
    private boolean f9853g;

    /* JADX INFO: renamed from: h */
    private float f9854h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RailwayStationItem() {
        this.f9852f = false;
        this.f9853g = false;
    }

    public String getID() {
        return this.f9847a;
    }

    public String getName() {
        return this.f9848b;
    }

    public LatLonPoint getLocation() {
        return this.f9849c;
    }

    public String getAdcode() {
        return this.f9850d;
    }

    public String getTime() {
        return this.f9851e;
    }

    public boolean isStart() {
        return this.f9852f;
    }

    public boolean isEnd() {
        return this.f9853g;
    }

    public float getWait() {
        return this.f9854h;
    }

    public void setID(String str) {
        this.f9847a = str;
    }

    public void setName(String str) {
        this.f9848b = str;
    }

    public void setLocation(LatLonPoint latLonPoint) {
        this.f9849c = latLonPoint;
    }

    public void setAdcode(String str) {
        this.f9850d = str;
    }

    public void setTime(String str) {
        this.f9851e = str;
    }

    public void setisStart(boolean z) {
        this.f9852f = z;
    }

    public void setisEnd(boolean z) {
        this.f9853g = z;
    }

    public void setWait(float f) {
        this.f9854h = f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9847a);
        parcel.writeString(this.f9848b);
        parcel.writeParcelable(this.f9849c, i);
        parcel.writeString(this.f9850d);
        parcel.writeString(this.f9851e);
        parcel.writeBooleanArray(new boolean[]{this.f9852f, this.f9853g});
        parcel.writeFloat(this.f9854h);
    }

    public RailwayStationItem(Parcel parcel) {
        this.f9852f = false;
        this.f9853g = false;
        this.f9847a = parcel.readString();
        this.f9848b = parcel.readString();
        this.f9849c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f9850d = parcel.readString();
        this.f9851e = parcel.readString();
        boolean[] zArr = new boolean[2];
        parcel.readBooleanArray(zArr);
        this.f9852f = zArr[0];
        this.f9853g = zArr[1];
        this.f9854h = parcel.readFloat();
    }
}
