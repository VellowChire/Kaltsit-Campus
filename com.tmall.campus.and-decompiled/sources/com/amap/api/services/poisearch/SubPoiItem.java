package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class SubPoiItem implements Parcelable {
    public static final Parcelable.Creator<SubPoiItem> CREATOR = new Parcelable.Creator<SubPoiItem>() { // from class: com.amap.api.services.poisearch.SubPoiItem.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SubPoiItem[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SubPoiItem createFromParcel(Parcel parcel) {
            return m7042a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static SubPoiItem m7042a(Parcel parcel) {
            return new SubPoiItem(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9693a;

    /* JADX INFO: renamed from: b */
    private String f9694b;

    /* JADX INFO: renamed from: c */
    private String f9695c;

    /* JADX INFO: renamed from: d */
    private int f9696d;

    /* JADX INFO: renamed from: e */
    private LatLonPoint f9697e;

    /* JADX INFO: renamed from: f */
    private String f9698f;

    /* JADX INFO: renamed from: g */
    private String f9699g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubPoiItem(String str, LatLonPoint latLonPoint, String str2, String str3) {
        this.f9693a = str;
        this.f9697e = latLonPoint;
        this.f9694b = str2;
        this.f9698f = str3;
    }

    public SubPoiItem(Parcel parcel) {
        this.f9693a = parcel.readString();
        this.f9694b = parcel.readString();
        this.f9695c = parcel.readString();
        this.f9696d = parcel.readInt();
        this.f9697e = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9698f = parcel.readString();
        this.f9699g = parcel.readString();
    }

    public String getPoiId() {
        return this.f9693a;
    }

    public void setPoiId(String str) {
        this.f9693a = str;
    }

    public String getTitle() {
        return this.f9694b;
    }

    public void setTitle(String str) {
        this.f9694b = str;
    }

    public String getSubName() {
        return this.f9695c;
    }

    public void setSubName(String str) {
        this.f9695c = str;
    }

    public int getDistance() {
        return this.f9696d;
    }

    public void setDistance(int i) {
        this.f9696d = i;
    }

    public LatLonPoint getLatLonPoint() {
        return this.f9697e;
    }

    public void setLatLonPoint(LatLonPoint latLonPoint) {
        this.f9697e = latLonPoint;
    }

    public String getSnippet() {
        return this.f9698f;
    }

    public void setSnippet(String str) {
        this.f9698f = str;
    }

    public String getSubTypeDes() {
        return this.f9699g;
    }

    public void setSubTypeDes(String str) {
        this.f9699g = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9693a);
        parcel.writeString(this.f9694b);
        parcel.writeString(this.f9695c);
        parcel.writeInt(this.f9696d);
        parcel.writeValue(this.f9697e);
        parcel.writeString(this.f9698f);
        parcel.writeString(this.f9699g);
    }
}
