package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<BusRouteResult> CREATOR = new Parcelable.Creator<BusRouteResult>() { // from class: com.amap.api.services.route.BusRouteResult.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusRouteResult createFromParcel(Parcel parcel) {
            return m7048a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusRouteResult[] newArray(int i) {
            return m7049a(i);
        }

        /* JADX INFO: renamed from: a */
        private static BusRouteResult m7048a(Parcel parcel) {
            return new BusRouteResult(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static BusRouteResult[] m7049a(int i) {
            return new BusRouteResult[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private float f9728a;

    /* JADX INFO: renamed from: b */
    private List<BusPath> f9729b;

    /* JADX INFO: renamed from: c */
    private RouteSearch.BusRouteQuery f9730c;

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getTaxiCost() {
        return this.f9728a;
    }

    public void setTaxiCost(float f) {
        this.f9728a = f;
    }

    public List<BusPath> getPaths() {
        return this.f9729b;
    }

    public void setPaths(List<BusPath> list) {
        this.f9729b = list;
    }

    public RouteSearch.BusRouteQuery getBusQuery() {
        return this.f9730c;
    }

    public void setBusQuery(RouteSearch.BusRouteQuery busRouteQuery) {
        this.f9730c = busRouteQuery;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f9728a);
        parcel.writeTypedList(this.f9729b);
        parcel.writeParcelable(this.f9730c, i);
    }

    public BusRouteResult(Parcel parcel) {
        super(parcel);
        this.f9729b = new ArrayList();
        this.f9728a = parcel.readFloat();
        this.f9729b = parcel.createTypedArrayList(BusPath.CREATOR);
        this.f9730c = (RouteSearch.BusRouteQuery) parcel.readParcelable(RouteSearch.BusRouteQuery.class.getClassLoader());
    }

    public BusRouteResult() {
        this.f9729b = new ArrayList();
    }
}
