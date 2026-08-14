package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RouteSearchCity extends SearchCity implements Parcelable {
    public static final Parcelable.Creator<RouteSearchCity> CREATOR = new Parcelable.Creator<RouteSearchCity>() { // from class: com.amap.api.services.route.RouteSearchCity.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RouteSearchCity[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteSearchCity createFromParcel(Parcel parcel) {
            return m7110a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RouteSearchCity m7110a(Parcel parcel) {
            return new RouteSearchCity(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    List<District> f9937a;

    @Override // com.amap.api.services.route.SearchCity, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<District> getDistricts() {
        return this.f9937a;
    }

    public void setDistricts(List<District> list) {
        this.f9937a = list;
    }

    @Override // com.amap.api.services.route.SearchCity, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f9937a);
    }

    public RouteSearchCity(Parcel parcel) {
        super(parcel);
        this.f9937a = new ArrayList();
        this.f9937a = parcel.createTypedArrayList(District.CREATOR);
    }

    public RouteSearchCity() {
        this.f9937a = new ArrayList();
    }
}
