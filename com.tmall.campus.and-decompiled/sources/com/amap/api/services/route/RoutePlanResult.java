package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class RoutePlanResult implements Parcelable {
    public static final Parcelable.Creator<RoutePlanResult> CREATOR = new Parcelable.Creator<RoutePlanResult>() { // from class: com.amap.api.services.route.RoutePlanResult.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RoutePlanResult createFromParcel(Parcel parcel) {
            return m7090a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RoutePlanResult[] newArray(int i) {
            return m7091a(i);
        }

        /* JADX INFO: renamed from: a */
        private static RoutePlanResult m7090a(Parcel parcel) {
            return new RoutePlanResult(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RoutePlanResult[] m7091a(int i) {
            return new RoutePlanResult[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private LatLonPoint f9877a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f9878b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint getStartPos() {
        return this.f9877a;
    }

    public void setStartPos(LatLonPoint latLonPoint) {
        this.f9877a = latLonPoint;
    }

    public LatLonPoint getTargetPos() {
        return this.f9878b;
    }

    public void setTargetPos(LatLonPoint latLonPoint) {
        this.f9878b = latLonPoint;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f9877a, i);
        parcel.writeParcelable(this.f9878b, i);
    }

    public RoutePlanResult(Parcel parcel) {
        this.f9877a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f9878b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public RoutePlanResult() {
    }
}
