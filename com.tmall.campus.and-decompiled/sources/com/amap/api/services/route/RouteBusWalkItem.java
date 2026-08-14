package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class RouteBusWalkItem extends WalkPath implements Parcelable {
    public static final Parcelable.Creator<RouteBusWalkItem> CREATOR = new Parcelable.Creator<RouteBusWalkItem>() { // from class: com.amap.api.services.route.RouteBusWalkItem.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RouteBusWalkItem[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteBusWalkItem createFromParcel(Parcel parcel) {
            return m7089a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RouteBusWalkItem m7089a(Parcel parcel) {
            return new RouteBusWalkItem(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private LatLonPoint f9875a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f9876b;

    @Override // com.amap.api.services.route.WalkPath, com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint getOrigin() {
        return this.f9875a;
    }

    public void setOrigin(LatLonPoint latLonPoint) {
        this.f9875a = latLonPoint;
    }

    public LatLonPoint getDestination() {
        return this.f9876b;
    }

    public void setDestination(LatLonPoint latLonPoint) {
        this.f9876b = latLonPoint;
    }

    @Override // com.amap.api.services.route.WalkPath, com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.f9875a, i);
        parcel.writeParcelable(this.f9876b, i);
    }

    public RouteBusWalkItem(Parcel parcel) {
        super(parcel);
        this.f9875a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f9876b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public RouteBusWalkItem() {
    }
}
