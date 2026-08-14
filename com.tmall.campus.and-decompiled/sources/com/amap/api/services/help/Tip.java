package com.amap.api.services.help;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class Tip implements Parcelable {
    public static final Parcelable.Creator<Tip> CREATOR = new Parcelable.Creator<Tip>() { // from class: com.amap.api.services.help.Tip.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Tip[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Tip createFromParcel(Parcel parcel) {
            return m7019a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static Tip m7019a(Parcel parcel) {
            return new Tip(parcel, (byte) 0);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9585a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f9586b;

    /* JADX INFO: renamed from: c */
    private String f9587c;

    /* JADX INFO: renamed from: d */
    private String f9588d;

    /* JADX INFO: renamed from: e */
    private String f9589e;

    /* JADX INFO: renamed from: f */
    private String f9590f;

    /* JADX INFO: renamed from: g */
    private String f9591g;

    /* JADX INFO: renamed from: h */
    private String f9592h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public /* synthetic */ Tip(Parcel parcel, byte b) {
        this(parcel);
    }

    public Tip() {
        this.f9592h = "";
    }

    public String getPoiID() {
        return this.f9585a;
    }

    public void setID(String str) {
        this.f9585a = str;
    }

    public LatLonPoint getPoint() {
        return this.f9586b;
    }

    public void setPostion(LatLonPoint latLonPoint) {
        this.f9586b = latLonPoint;
    }

    public String getName() {
        return this.f9587c;
    }

    public void setName(String str) {
        this.f9587c = str;
    }

    public String getDistrict() {
        return this.f9588d;
    }

    public void setDistrict(String str) {
        this.f9588d = str;
    }

    public String getAdcode() {
        return this.f9589e;
    }

    public void setAdcode(String str) {
        this.f9589e = str;
    }

    public String getAddress() {
        return this.f9590f;
    }

    public void setAddress(String str) {
        this.f9590f = str;
    }

    public void setTypeCode(String str) {
        this.f9591g = str;
    }

    public String getTypeCode() {
        return this.f9591g;
    }

    public String toString() {
        return "name:" + this.f9587c + " district:" + this.f9588d + " adcode:" + this.f9589e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9587c);
        parcel.writeString(this.f9589e);
        parcel.writeString(this.f9588d);
        parcel.writeString(this.f9585a);
        parcel.writeValue(this.f9586b);
        parcel.writeString(this.f9590f);
        parcel.writeString(this.f9591g);
        parcel.writeString(this.f9592h);
    }

    private Tip(Parcel parcel) {
        this.f9592h = "";
        this.f9587c = parcel.readString();
        this.f9589e = parcel.readString();
        this.f9588d = parcel.readString();
        this.f9585a = parcel.readString();
        this.f9586b = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9590f = parcel.readString();
        this.f9591g = parcel.readString();
        this.f9592h = parcel.readString();
    }
}
