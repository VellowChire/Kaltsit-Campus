package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class RouteResult implements Parcelable {
    public static final Parcelable.Creator<RouteResult> CREATOR = new Parcelable.Creator<RouteResult>() { // from class: com.amap.api.services.route.RouteResult.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteResult createFromParcel(Parcel parcel) {
            return m7094a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteResult[] newArray(int i) {
            return m7095a(i);
        }

        /* JADX INFO: renamed from: a */
        private static RouteResult m7094a(Parcel parcel) {
            return new RouteResult(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RouteResult[] m7095a(int i) {
            return new RouteResult[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private LatLonPoint f9888a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f9889b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint getStartPos() {
        return this.f9888a;
    }

    public void setStartPos(LatLonPoint latLonPoint) {
        this.f9888a = latLonPoint;
    }

    public LatLonPoint getTargetPos() {
        return this.f9889b;
    }

    public void setTargetPos(LatLonPoint latLonPoint) {
        this.f9889b = latLonPoint;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f9888a, i);
        parcel.writeParcelable(this.f9889b, i);
    }

    public RouteResult(Parcel parcel) {
        this.f9888a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f9889b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public RouteResult() {
    }
}
