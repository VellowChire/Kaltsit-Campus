package com.amap.api.fence;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class PoiItem implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new Parcelable.Creator<PoiItem>() { // from class: com.amap.api.fence.PoiItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem createFromParcel(Parcel parcel) {
            return m6780a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem[] newArray(int i) {
            return m6781a(i);
        }

        /* JADX INFO: renamed from: a */
        private static PoiItem m6780a(Parcel parcel) {
            return new PoiItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static PoiItem[] m6781a(int i) {
            return new PoiItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9053a;

    /* JADX INFO: renamed from: b */
    private String f9054b;

    /* JADX INFO: renamed from: c */
    private String f9055c;

    /* JADX INFO: renamed from: d */
    private String f9056d;

    /* JADX INFO: renamed from: e */
    private String f9057e;

    /* JADX INFO: renamed from: f */
    private double f9058f;

    /* JADX INFO: renamed from: g */
    private double f9059g;

    /* JADX INFO: renamed from: h */
    private String f9060h;

    /* JADX INFO: renamed from: i */
    private String f9061i;

    /* JADX INFO: renamed from: j */
    private String f9062j;

    /* JADX INFO: renamed from: k */
    private String f9063k;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getLatitude() {
        return this.f9058f;
    }

    public void setLatitude(double d) {
        this.f9058f = d;
    }

    public double getLongitude() {
        return this.f9059g;
    }

    public void setLongitude(double d) {
        this.f9059g = d;
    }

    public String getPoiId() {
        return this.f9054b;
    }

    public void setPoiId(String str) {
        this.f9054b = str;
    }

    public String getPoiType() {
        return this.f9055c;
    }

    public void setPoiType(String str) {
        this.f9055c = str;
    }

    public String getTypeCode() {
        return this.f9056d;
    }

    public void setTypeCode(String str) {
        this.f9056d = str;
    }

    public String getAddress() {
        return this.f9057e;
    }

    public void setAddress(String str) {
        this.f9057e = str;
    }

    public String getTel() {
        return this.f9060h;
    }

    public void setTel(String str) {
        this.f9060h = str;
    }

    public String getProvince() {
        return this.f9061i;
    }

    public void setProvince(String str) {
        this.f9061i = str;
    }

    public String getCity() {
        return this.f9062j;
    }

    public void setCity(String str) {
        this.f9062j = str;
    }

    public String getAdname() {
        return this.f9063k;
    }

    public String getPoiName() {
        return this.f9053a;
    }

    public void setPoiName(String str) {
        this.f9053a = str;
    }

    public void setAdname(String str) {
        this.f9063k = str;
    }

    public static Parcelable.Creator<PoiItem> getCreator() {
        return CREATOR;
    }

    public PoiItem() {
        this.f9053a = "";
        this.f9054b = "";
        this.f9055c = "";
        this.f9056d = "";
        this.f9057e = "";
        this.f9058f = 0.0d;
        this.f9059g = 0.0d;
        this.f9060h = "";
        this.f9061i = "";
        this.f9062j = "";
        this.f9063k = "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9053a);
        parcel.writeString(this.f9054b);
        parcel.writeString(this.f9055c);
        parcel.writeString(this.f9056d);
        parcel.writeString(this.f9057e);
        parcel.writeDouble(this.f9058f);
        parcel.writeDouble(this.f9059g);
        parcel.writeString(this.f9060h);
        parcel.writeString(this.f9061i);
        parcel.writeString(this.f9062j);
        parcel.writeString(this.f9063k);
    }

    public PoiItem(Parcel parcel) {
        this.f9053a = "";
        this.f9054b = "";
        this.f9055c = "";
        this.f9056d = "";
        this.f9057e = "";
        this.f9058f = 0.0d;
        this.f9059g = 0.0d;
        this.f9060h = "";
        this.f9061i = "";
        this.f9062j = "";
        this.f9063k = "";
        this.f9053a = parcel.readString();
        this.f9054b = parcel.readString();
        this.f9055c = parcel.readString();
        this.f9056d = parcel.readString();
        this.f9057e = parcel.readString();
        this.f9058f = parcel.readDouble();
        this.f9059g = parcel.readDouble();
        this.f9060h = parcel.readString();
        this.f9061i = parcel.readString();
        this.f9062j = parcel.readString();
        this.f9063k = parcel.readString();
    }
}
