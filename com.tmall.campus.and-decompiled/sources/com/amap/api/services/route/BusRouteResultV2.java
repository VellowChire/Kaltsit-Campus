package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearchV2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusRouteResultV2 extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<BusRouteResultV2> CREATOR = new Parcelable.Creator<BusRouteResultV2>() { // from class: com.amap.api.services.route.BusRouteResultV2.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusRouteResultV2 createFromParcel(Parcel parcel) {
            return m7050a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusRouteResultV2[] newArray(int i) {
            return m7051a(i);
        }

        /* JADX INFO: renamed from: a */
        private static BusRouteResultV2 m7050a(Parcel parcel) {
            return new BusRouteResultV2(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static BusRouteResultV2[] m7051a(int i) {
            return new BusRouteResultV2[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private float f9731a;

    /* JADX INFO: renamed from: b */
    private List<BusPathV2> f9732b;

    /* JADX INFO: renamed from: c */
    private RouteSearchV2.BusRouteQuery f9733c;

    /* JADX INFO: renamed from: d */
    private float f9734d;

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getTaxiCost() {
        return this.f9731a;
    }

    public void setTaxiCost(float f) {
        this.f9731a = f;
    }

    public List<BusPathV2> getPaths() {
        return this.f9732b;
    }

    public void setPaths(List<BusPathV2> list) {
        this.f9732b = list;
    }

    public RouteSearchV2.BusRouteQuery getBusQuery() {
        return this.f9733c;
    }

    public void setBusQuery(RouteSearchV2.BusRouteQuery busRouteQuery) {
        this.f9733c = busRouteQuery;
    }

    public float getDistance() {
        return this.f9734d;
    }

    public void setDistance(float f) {
        this.f9734d = f;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f9731a);
        parcel.writeTypedList(this.f9732b);
        parcel.writeParcelable(this.f9733c, i);
        parcel.writeFloat(this.f9734d);
    }

    public BusRouteResultV2(Parcel parcel) {
        super(parcel);
        this.f9732b = new ArrayList();
        this.f9731a = parcel.readFloat();
        this.f9732b = parcel.createTypedArrayList(BusPathV2.CREATOR);
        this.f9733c = (RouteSearchV2.BusRouteQuery) parcel.readParcelable(RouteSearchV2.BusRouteQuery.class.getClassLoader());
        this.f9734d = parcel.readFloat();
    }

    public BusRouteResultV2() {
        this.f9732b = new ArrayList();
    }
}
