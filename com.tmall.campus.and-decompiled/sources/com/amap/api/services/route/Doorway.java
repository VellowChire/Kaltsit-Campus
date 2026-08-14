package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class Doorway implements Parcelable {
    public static final Parcelable.Creator<Doorway> CREATOR = new Parcelable.Creator<Doorway>() { // from class: com.amap.api.services.route.Doorway.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Doorway[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Doorway createFromParcel(Parcel parcel) {
            return m7061a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static Doorway m7061a(Parcel parcel) {
            return new Doorway(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9780a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f9781b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.f9780a;
    }

    public void setName(String str) {
        this.f9780a = str;
    }

    public LatLonPoint getLatLonPoint() {
        return this.f9781b;
    }

    public void setLatLonPoint(LatLonPoint latLonPoint) {
        this.f9781b = latLonPoint;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9780a);
        parcel.writeParcelable(this.f9781b, i);
    }

    public Doorway(Parcel parcel) {
        this.f9780a = parcel.readString();
        this.f9781b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public Doorway() {
    }
}
