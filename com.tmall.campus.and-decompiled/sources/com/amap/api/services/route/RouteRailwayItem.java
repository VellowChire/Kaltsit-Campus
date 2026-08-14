package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RouteRailwayItem extends Railway implements Parcelable {
    public static final Parcelable.Creator<RouteRailwayItem> CREATOR = new Parcelable.Creator<RouteRailwayItem>() { // from class: com.amap.api.services.route.RouteRailwayItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteRailwayItem createFromParcel(Parcel parcel) {
            return m7092a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteRailwayItem[] newArray(int i) {
            return m7093a(i);
        }

        /* JADX INFO: renamed from: a */
        private static RouteRailwayItem m7092a(Parcel parcel) {
            return new RouteRailwayItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RouteRailwayItem[] m7093a(int i) {
            return new RouteRailwayItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9879a;

    /* JADX INFO: renamed from: b */
    private String f9880b;

    /* JADX INFO: renamed from: c */
    private float f9881c;

    /* JADX INFO: renamed from: d */
    private String f9882d;

    /* JADX INFO: renamed from: e */
    private RailwayStationItem f9883e;

    /* JADX INFO: renamed from: f */
    private RailwayStationItem f9884f;

    /* JADX INFO: renamed from: g */
    private List<RailwayStationItem> f9885g;

    /* JADX INFO: renamed from: h */
    private List<Railway> f9886h;

    /* JADX INFO: renamed from: i */
    private List<RailwaySpace> f9887i;

    @Override // com.amap.api.services.route.Railway, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteRailwayItem() {
        this.f9885g = new ArrayList();
        this.f9886h = new ArrayList();
        this.f9887i = new ArrayList();
    }

    public String getTime() {
        return this.f9879a;
    }

    public String getTrip() {
        return this.f9880b;
    }

    public float getDistance() {
        return this.f9881c;
    }

    public String getType() {
        return this.f9882d;
    }

    public RailwayStationItem getDeparturestop() {
        return this.f9883e;
    }

    public RailwayStationItem getArrivalstop() {
        return this.f9884f;
    }

    public List<RailwayStationItem> getViastops() {
        return this.f9885g;
    }

    public List<Railway> getAlters() {
        return this.f9886h;
    }

    public List<RailwaySpace> getSpaces() {
        return this.f9887i;
    }

    public void setTime(String str) {
        this.f9879a = str;
    }

    public void setTrip(String str) {
        this.f9880b = str;
    }

    public void setDistance(float f) {
        this.f9881c = f;
    }

    public void setType(String str) {
        this.f9882d = str;
    }

    public void setDeparturestop(RailwayStationItem railwayStationItem) {
        this.f9883e = railwayStationItem;
    }

    public void setArrivalstop(RailwayStationItem railwayStationItem) {
        this.f9884f = railwayStationItem;
    }

    public void setViastops(List<RailwayStationItem> list) {
        this.f9885g = list;
    }

    public void setAlters(List<Railway> list) {
        this.f9886h = list;
    }

    public void setSpaces(List<RailwaySpace> list) {
        this.f9887i = list;
    }

    public RouteRailwayItem(Parcel parcel) {
        super(parcel);
        this.f9885g = new ArrayList();
        this.f9886h = new ArrayList();
        this.f9887i = new ArrayList();
        this.f9879a = parcel.readString();
        this.f9880b = parcel.readString();
        this.f9881c = parcel.readFloat();
        this.f9882d = parcel.readString();
        this.f9883e = (RailwayStationItem) parcel.readParcelable(RailwayStationItem.class.getClassLoader());
        this.f9884f = (RailwayStationItem) parcel.readParcelable(RailwayStationItem.class.getClassLoader());
        this.f9885g = parcel.createTypedArrayList(RailwayStationItem.CREATOR);
        this.f9886h = parcel.createTypedArrayList(Railway.CREATOR);
        this.f9887i = parcel.createTypedArrayList(RailwaySpace.CREATOR);
    }

    @Override // com.amap.api.services.route.Railway, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f9879a);
        parcel.writeString(this.f9880b);
        parcel.writeFloat(this.f9881c);
        parcel.writeString(this.f9882d);
        parcel.writeParcelable(this.f9883e, i);
        parcel.writeParcelable(this.f9884f, i);
        parcel.writeTypedList(this.f9885g);
        parcel.writeTypedList(this.f9886h);
        parcel.writeTypedList(this.f9887i);
    }
}
