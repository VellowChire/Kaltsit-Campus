package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WalkRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<WalkRouteResult> CREATOR = new Parcelable.Creator<WalkRouteResult>() { // from class: com.amap.api.services.route.WalkRouteResult.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WalkRouteResult createFromParcel(Parcel parcel) {
            return m7137a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WalkRouteResult[] newArray(int i) {
            return m7138a(i);
        }

        /* JADX INFO: renamed from: a */
        private static WalkRouteResult m7137a(Parcel parcel) {
            return new WalkRouteResult(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static WalkRouteResult[] m7138a(int i) {
            return new WalkRouteResult[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private List<WalkPath> f10059a;

    /* JADX INFO: renamed from: b */
    private RouteSearch.WalkRouteQuery f10060b;

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<WalkPath> getPaths() {
        return this.f10059a;
    }

    public void setPaths(List<WalkPath> list) {
        this.f10059a = list;
    }

    public RouteSearch.WalkRouteQuery getWalkQuery() {
        return this.f10060b;
    }

    public void setWalkQuery(RouteSearch.WalkRouteQuery walkRouteQuery) {
        this.f10060b = walkRouteQuery;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f10059a);
        parcel.writeParcelable(this.f10060b, i);
    }

    public WalkRouteResult(Parcel parcel) {
        super(parcel);
        this.f10059a = new ArrayList();
        this.f10059a = parcel.createTypedArrayList(WalkPath.CREATOR);
        this.f10060b = (RouteSearch.WalkRouteQuery) parcel.readParcelable(RouteSearch.WalkRouteQuery.class.getClassLoader());
    }

    public WalkRouteResult() {
        this.f10059a = new ArrayList();
    }
}
