package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.RouteSearch;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TruckRouteRestult implements Parcelable {
    public static final Parcelable.Creator<TruckRouteRestult> CREATOR = new Parcelable.Creator<TruckRouteRestult>() { // from class: com.amap.api.services.route.TruckRouteRestult.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TruckRouteRestult createFromParcel(Parcel parcel) {
            return m7132a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TruckRouteRestult[] newArray(int i) {
            return m7133a(i);
        }

        /* JADX INFO: renamed from: a */
        private static TruckRouteRestult m7132a(Parcel parcel) {
            return new TruckRouteRestult(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static TruckRouteRestult[] m7133a(int i) {
            return new TruckRouteRestult[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private RouteSearch.TruckRouteQuery f10041a;

    /* JADX INFO: renamed from: b */
    private List<TruckPath> f10042b;

    /* JADX INFO: renamed from: c */
    private LatLonPoint f10043c;

    /* JADX INFO: renamed from: d */
    private LatLonPoint f10044d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TruckRouteRestult() {
    }

    public TruckRouteRestult(Parcel parcel) {
        this.f10042b = parcel.createTypedArrayList(TruckPath.CREATOR);
        this.f10043c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f10044d = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public void setTruckQuery(RouteSearch.TruckRouteQuery truckRouteQuery) {
        this.f10041a = truckRouteQuery;
    }

    public void setPaths(List<TruckPath> list) {
        this.f10042b = list;
    }

    public void setStartPos(LatLonPoint latLonPoint) {
        this.f10043c = latLonPoint;
    }

    public void setTargetPos(LatLonPoint latLonPoint) {
        this.f10044d = latLonPoint;
    }

    public RouteSearch.TruckRouteQuery getTruckQuery() {
        return this.f10041a;
    }

    public List<TruckPath> getPaths() {
        return this.f10042b;
    }

    public LatLonPoint getStartPos() {
        return this.f10043c;
    }

    public LatLonPoint getTargetPos() {
        return this.f10044d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f10042b);
        parcel.writeParcelable(this.f10043c, i);
        parcel.writeParcelable(this.f10044d, i);
    }
}
