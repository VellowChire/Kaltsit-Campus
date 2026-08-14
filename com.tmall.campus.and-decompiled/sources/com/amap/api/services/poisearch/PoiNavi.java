package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class PoiNavi implements Parcelable {
    public static final Parcelable.Creator<PoiNavi> CREATOR = new Parcelable.Creator<PoiNavi>() { // from class: com.amap.api.services.poisearch.PoiNavi.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ PoiNavi[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiNavi createFromParcel(Parcel parcel) {
            return m7030a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static PoiNavi m7030a(Parcel parcel) {
            return new PoiNavi(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9633a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f9634b;

    /* JADX INFO: renamed from: c */
    private LatLonPoint f9635c;

    /* JADX INFO: renamed from: d */
    private String f9636d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PoiNavi() {
    }

    public PoiNavi(String str, LatLonPoint latLonPoint, LatLonPoint latLonPoint2, String str2) {
        this.f9633a = str;
        this.f9634b = latLonPoint;
        this.f9635c = latLonPoint2;
        this.f9636d = str2;
    }

    public String getNaviPoiID() {
        return this.f9633a;
    }

    public void setNaviPoiID(String str) {
        this.f9633a = str;
    }

    public LatLonPoint getEnter() {
        return this.f9634b;
    }

    public void setEnter(LatLonPoint latLonPoint) {
        this.f9634b = latLonPoint;
    }

    public LatLonPoint getExit() {
        return this.f9635c;
    }

    public void setExit(LatLonPoint latLonPoint) {
        this.f9635c = latLonPoint;
    }

    public String getGridCode() {
        return this.f9636d;
    }

    public void setGridCode(String str) {
        this.f9636d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9633a);
        parcel.writeValue(this.f9634b);
        parcel.writeValue(this.f9635c);
        parcel.writeString(this.f9636d);
    }

    public PoiNavi(Parcel parcel) {
        this.f9633a = parcel.readString();
        this.f9634b = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9635c = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9636d = parcel.readString();
    }
}
