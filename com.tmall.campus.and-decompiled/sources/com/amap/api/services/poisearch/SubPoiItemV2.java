package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class SubPoiItemV2 implements Parcelable {
    public static final Parcelable.Creator<SubPoiItemV2> CREATOR = new Parcelable.Creator<SubPoiItemV2>() { // from class: com.amap.api.services.poisearch.SubPoiItemV2.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SubPoiItemV2[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SubPoiItemV2 createFromParcel(Parcel parcel) {
            return m7043a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static SubPoiItemV2 m7043a(Parcel parcel) {
            return new SubPoiItemV2(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9700a;

    /* JADX INFO: renamed from: b */
    private String f9701b;

    /* JADX INFO: renamed from: c */
    private LatLonPoint f9702c;

    /* JADX INFO: renamed from: d */
    private String f9703d;

    /* JADX INFO: renamed from: e */
    private String f9704e;

    /* JADX INFO: renamed from: f */
    private String f9705f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubPoiItemV2(String str, LatLonPoint latLonPoint, String str2, String str3) {
        this.f9700a = str;
        this.f9702c = latLonPoint;
        this.f9701b = str2;
        this.f9703d = str3;
    }

    public SubPoiItemV2(Parcel parcel) {
        this.f9700a = parcel.readString();
        this.f9701b = parcel.readString();
        this.f9702c = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9703d = parcel.readString();
        this.f9704e = parcel.readString();
        this.f9705f = parcel.readString();
    }

    public String getPoiId() {
        return this.f9700a;
    }

    public void setPoiId(String str) {
        this.f9700a = str;
    }

    public String getTitle() {
        return this.f9701b;
    }

    public void setTitle(String str) {
        this.f9701b = str;
    }

    public LatLonPoint getLatLonPoint() {
        return this.f9702c;
    }

    public void setLatLonPoint(LatLonPoint latLonPoint) {
        this.f9702c = latLonPoint;
    }

    public String getSnippet() {
        return this.f9703d;
    }

    public void setSnippet(String str) {
        this.f9703d = str;
    }

    public String getSubTypeDes() {
        return this.f9704e;
    }

    public void setSubTypeDes(String str) {
        this.f9704e = str;
    }

    public String getTypeCode() {
        return this.f9705f;
    }

    public void setTypeCode(String str) {
        this.f9705f = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9700a);
        parcel.writeString(this.f9701b);
        parcel.writeValue(this.f9702c);
        parcel.writeString(this.f9703d);
        parcel.writeString(this.f9704e);
        parcel.writeString(this.f9705f);
    }
}
