package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class City implements Parcelable {
    public static final Parcelable.Creator<City> CREATOR = new Parcelable.Creator<City>() { // from class: com.amap.api.maps.offlinemap.City.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ City createFromParcel(Parcel parcel) {
            return m6942a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ City[] newArray(int i) {
            return m6943a(i);
        }

        /* JADX INFO: renamed from: a */
        private static City m6942a(Parcel parcel) {
            return new City(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static City[] m6943a(int i) {
            return new City[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9286a;

    /* JADX INFO: renamed from: b */
    private String f9287b;

    /* JADX INFO: renamed from: c */
    private String f9288c;

    /* JADX INFO: renamed from: d */
    private String f9289d;

    /* JADX INFO: renamed from: e */
    private String f9290e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public City() {
        this.f9286a = "";
        this.f9287b = "";
        this.f9290e = "";
    }

    public void setCity(String str) {
        this.f9286a = str;
    }

    public String getCity() {
        return this.f9286a;
    }

    public void setCode(String str) {
        if (str == null || "[]".equals(str)) {
            return;
        }
        this.f9287b = str;
    }

    public String getCode() {
        return this.f9287b;
    }

    public String getJianpin() {
        return this.f9288c;
    }

    public void setJianpin(String str) {
        this.f9288c = str;
    }

    public String getPinyin() {
        return this.f9289d;
    }

    public void setPinyin(String str) {
        this.f9289d = str;
    }

    public String getAdcode() {
        return this.f9290e;
    }

    public void setAdcode(String str) {
        this.f9290e = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9286a);
        parcel.writeString(this.f9287b);
        parcel.writeString(this.f9288c);
        parcel.writeString(this.f9289d);
        parcel.writeString(this.f9290e);
    }

    public City(Parcel parcel) {
        this.f9286a = "";
        this.f9287b = "";
        this.f9290e = "";
        this.f9286a = parcel.readString();
        this.f9287b = parcel.readString();
        this.f9288c = parcel.readString();
        this.f9289d = parcel.readString();
        this.f9290e = parcel.readString();
    }
}
