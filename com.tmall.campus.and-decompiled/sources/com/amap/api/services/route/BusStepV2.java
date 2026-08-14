package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusStepV2 implements Parcelable {
    public static final Parcelable.Creator<BusStepV2> CREATOR = new Parcelable.Creator<BusStepV2>() { // from class: com.amap.api.services.route.BusStepV2.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusStepV2[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusStepV2 createFromParcel(Parcel parcel) {
            return m7053a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static BusStepV2 m7053a(Parcel parcel) {
            return new BusStepV2(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private RouteBusWalkItem f9741a;

    /* JADX INFO: renamed from: b */
    private List<RouteBusLineItem> f9742b;

    /* JADX INFO: renamed from: c */
    private Doorway f9743c;

    /* JADX INFO: renamed from: d */
    private Doorway f9744d;

    /* JADX INFO: renamed from: e */
    private RouteRailwayItem f9745e;

    /* JADX INFO: renamed from: f */
    private TaxiItemV2 f9746f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteBusWalkItem getWalk() {
        return this.f9741a;
    }

    public void setWalk(RouteBusWalkItem routeBusWalkItem) {
        this.f9741a = routeBusWalkItem;
    }

    @Deprecated
    public RouteBusLineItem getBusLine() {
        List<RouteBusLineItem> list = this.f9742b;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.f9742b.get(0);
    }

    public List<RouteBusLineItem> getBusLines() {
        return this.f9742b;
    }

    @Deprecated
    public void setBusLine(RouteBusLineItem routeBusLineItem) {
        List<RouteBusLineItem> list = this.f9742b;
        if (list == null) {
            return;
        }
        if (list.size() == 0) {
            this.f9742b.add(routeBusLineItem);
        }
        this.f9742b.set(0, routeBusLineItem);
    }

    public void setBusLines(List<RouteBusLineItem> list) {
        this.f9742b = list;
    }

    public Doorway getEntrance() {
        return this.f9743c;
    }

    public void setEntrance(Doorway doorway) {
        this.f9743c = doorway;
    }

    public Doorway getExit() {
        return this.f9744d;
    }

    public void setExit(Doorway doorway) {
        this.f9744d = doorway;
    }

    public RouteRailwayItem getRailway() {
        return this.f9745e;
    }

    public void setRailway(RouteRailwayItem routeRailwayItem) {
        this.f9745e = routeRailwayItem;
    }

    public TaxiItemV2 getTaxi() {
        return this.f9746f;
    }

    public void setTaxi(TaxiItemV2 taxiItemV2) {
        this.f9746f = taxiItemV2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f9741a, i);
        parcel.writeTypedList(this.f9742b);
        parcel.writeParcelable(this.f9743c, i);
        parcel.writeParcelable(this.f9744d, i);
        parcel.writeParcelable(this.f9745e, i);
        parcel.writeParcelable(this.f9746f, i);
    }

    public BusStepV2(Parcel parcel) {
        this.f9742b = new ArrayList();
        this.f9741a = (RouteBusWalkItem) parcel.readParcelable(RouteBusWalkItem.class.getClassLoader());
        this.f9742b = parcel.createTypedArrayList(RouteBusLineItem.CREATOR);
        this.f9743c = (Doorway) parcel.readParcelable(Doorway.class.getClassLoader());
        this.f9744d = (Doorway) parcel.readParcelable(Doorway.class.getClassLoader());
        this.f9745e = (RouteRailwayItem) parcel.readParcelable(RouteRailwayItem.class.getClassLoader());
        this.f9746f = (TaxiItemV2) parcel.readParcelable(TaxiItem.class.getClassLoader());
    }

    public BusStepV2() {
        this.f9742b = new ArrayList();
    }
}
