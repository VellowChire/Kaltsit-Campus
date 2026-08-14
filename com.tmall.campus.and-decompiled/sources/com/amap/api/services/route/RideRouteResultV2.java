package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.RouteSearchV2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RideRouteResultV2 extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<RideRouteResultV2> CREATOR = new Parcelable.Creator<RideRouteResultV2>() { // from class: com.amap.api.services.route.RideRouteResultV2.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RideRouteResultV2 createFromParcel(Parcel parcel) {
            return m7084a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RideRouteResultV2[] newArray(int i) {
            return m7085a(i);
        }

        /* JADX INFO: renamed from: a */
        private static RideRouteResultV2 m7084a(Parcel parcel) {
            return new RideRouteResultV2(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RideRouteResultV2[] m7085a(int i) {
            return new RideRouteResultV2[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private List<RidePath> f9858a;

    /* JADX INFO: renamed from: b */
    private RouteSearchV2.RideRouteQuery f9859b;

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<RidePath> getPaths() {
        return this.f9858a;
    }

    public void setPaths(List<RidePath> list) {
        this.f9858a = list;
    }

    public RouteSearchV2.RideRouteQuery getRideQuery() {
        return this.f9859b;
    }

    public void setRideQuery(RouteSearchV2.RideRouteQuery rideRouteQuery) {
        this.f9859b = rideRouteQuery;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f9858a);
        parcel.writeParcelable(this.f9859b, i);
    }

    public RideRouteResultV2(Parcel parcel) {
        super(parcel);
        this.f9858a = new ArrayList();
        this.f9858a = parcel.createTypedArrayList(RidePath.CREATOR);
        this.f9859b = (RouteSearchV2.RideRouteQuery) parcel.readParcelable(RouteSearch.RideRouteQuery.class.getClassLoader());
    }

    public RideRouteResultV2() {
        this.f9858a = new ArrayList();
    }
}
