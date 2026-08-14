package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusStep implements Parcelable {
    public static final Parcelable.Creator<BusStep> CREATOR = new Parcelable.Creator<BusStep>() { // from class: com.amap.api.services.route.BusStep.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusStep[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusStep createFromParcel(Parcel parcel) {
            return m7052a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static BusStep m7052a(Parcel parcel) {
            return new BusStep(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private RouteBusWalkItem f9735a;

    /* JADX INFO: renamed from: b */
    private List<RouteBusLineItem> f9736b;

    /* JADX INFO: renamed from: c */
    private Doorway f9737c;

    /* JADX INFO: renamed from: d */
    private Doorway f9738d;

    /* JADX INFO: renamed from: e */
    private RouteRailwayItem f9739e;

    /* JADX INFO: renamed from: f */
    private TaxiItem f9740f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteBusWalkItem getWalk() {
        return this.f9735a;
    }

    public void setWalk(RouteBusWalkItem routeBusWalkItem) {
        this.f9735a = routeBusWalkItem;
    }

    @Deprecated
    public RouteBusLineItem getBusLine() {
        List<RouteBusLineItem> list = this.f9736b;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.f9736b.get(0);
    }

    public List<RouteBusLineItem> getBusLines() {
        return this.f9736b;
    }

    @Deprecated
    public void setBusLine(RouteBusLineItem routeBusLineItem) {
        List<RouteBusLineItem> list = this.f9736b;
        if (list == null) {
            return;
        }
        if (list.size() == 0) {
            this.f9736b.add(routeBusLineItem);
        }
        this.f9736b.set(0, routeBusLineItem);
    }

    public void setBusLines(List<RouteBusLineItem> list) {
        this.f9736b = list;
    }

    public Doorway getEntrance() {
        return this.f9737c;
    }

    public void setEntrance(Doorway doorway) {
        this.f9737c = doorway;
    }

    public Doorway getExit() {
        return this.f9738d;
    }

    public void setExit(Doorway doorway) {
        this.f9738d = doorway;
    }

    public RouteRailwayItem getRailway() {
        return this.f9739e;
    }

    public void setRailway(RouteRailwayItem routeRailwayItem) {
        this.f9739e = routeRailwayItem;
    }

    public TaxiItem getTaxi() {
        return this.f9740f;
    }

    public void setTaxi(TaxiItem taxiItem) {
        this.f9740f = taxiItem;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f9735a, i);
        parcel.writeTypedList(this.f9736b);
        parcel.writeParcelable(this.f9737c, i);
        parcel.writeParcelable(this.f9738d, i);
        parcel.writeParcelable(this.f9739e, i);
        parcel.writeParcelable(this.f9740f, i);
    }

    public BusStep(Parcel parcel) {
        this.f9736b = new ArrayList();
        this.f9735a = (RouteBusWalkItem) parcel.readParcelable(RouteBusWalkItem.class.getClassLoader());
        this.f9736b = parcel.createTypedArrayList(RouteBusLineItem.CREATOR);
        this.f9737c = (Doorway) parcel.readParcelable(Doorway.class.getClassLoader());
        this.f9738d = (Doorway) parcel.readParcelable(Doorway.class.getClassLoader());
        this.f9739e = (RouteRailwayItem) parcel.readParcelable(RouteRailwayItem.class.getClassLoader());
        this.f9740f = (TaxiItem) parcel.readParcelable(TaxiItem.class.getClassLoader());
    }

    public BusStep() {
        this.f9736b = new ArrayList();
    }
}
