package com.amap.api.services.routepoisearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class RoutePOIItem implements Parcelable {
    public static final Parcelable.Creator<RoutePOIItem> CREATOR = new Parcelable.Creator<RoutePOIItem>() { // from class: com.amap.api.services.routepoisearch.RoutePOIItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RoutePOIItem createFromParcel(Parcel parcel) {
            return m7142a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RoutePOIItem[] newArray(int i) {
            return m7143a(i);
        }

        /* JADX INFO: renamed from: a */
        private static RoutePOIItem m7142a(Parcel parcel) {
            return new RoutePOIItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RoutePOIItem[] m7143a(int i) {
            return new RoutePOIItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f10072a;

    /* JADX INFO: renamed from: b */
    private String f10073b;

    /* JADX INFO: renamed from: c */
    private LatLonPoint f10074c;

    /* JADX INFO: renamed from: d */
    private float f10075d;

    /* JADX INFO: renamed from: e */
    private float f10076e;

    /* JADX INFO: renamed from: f */
    private String f10077f;

    public RoutePOIItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getID() {
        return this.f10072a;
    }

    public void setID(String str) {
        this.f10072a = str;
    }

    public String getTitle() {
        return this.f10073b;
    }

    public void setTitle(String str) {
        this.f10073b = str;
    }

    public LatLonPoint getPoint() {
        return this.f10074c;
    }

    public void setPoint(LatLonPoint latLonPoint) {
        this.f10074c = latLonPoint;
    }

    public float getDistance() {
        return this.f10075d;
    }

    public void setDistance(float f) {
        this.f10075d = f;
    }

    public float getDuration() {
        return this.f10076e;
    }

    public void setDuration(float f) {
        this.f10076e = f;
    }

    public String getCPID() {
        return this.f10077f;
    }

    public void setCPID(String str) {
        this.f10077f = str;
    }

    public RoutePOIItem(Parcel parcel) {
        this.f10072a = parcel.readString();
        this.f10073b = parcel.readString();
        this.f10074c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f10075d = parcel.readFloat();
        this.f10076e = parcel.readFloat();
        this.f10077f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10072a);
        parcel.writeString(this.f10073b);
        parcel.writeParcelable(this.f10074c, i);
        parcel.writeFloat(this.f10075d);
        parcel.writeFloat(this.f10076e);
        parcel.writeString(this.f10077f);
    }
}
