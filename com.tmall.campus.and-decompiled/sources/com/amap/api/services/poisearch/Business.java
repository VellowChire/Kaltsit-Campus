package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class Business implements Parcelable {
    public static final Parcelable.Creator<Business> CREATOR = new Parcelable.Creator<Business>() { // from class: com.amap.api.services.poisearch.Business.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Business createFromParcel(Parcel parcel) {
            return m7021a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Business[] newArray(int i) {
            return m7022a(i);
        }

        /* JADX INFO: renamed from: a */
        private static Business m7021a(Parcel parcel) {
            return new Business(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static Business[] m7022a(int i) {
            return new Business[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9612a;

    /* JADX INFO: renamed from: b */
    private String f9613b;

    /* JADX INFO: renamed from: c */
    private String f9614c;

    /* JADX INFO: renamed from: d */
    private String f9615d;

    /* JADX INFO: renamed from: e */
    private String f9616e;

    /* JADX INFO: renamed from: f */
    private String f9617f;

    /* JADX INFO: renamed from: g */
    private String f9618g;

    /* JADX INFO: renamed from: h */
    private String f9619h;

    /* JADX INFO: renamed from: i */
    private String f9620i;

    /* JADX INFO: renamed from: j */
    private String f9621j;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Business(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.f9612a = str;
        this.f9613b = str2;
        this.f9614c = str3;
        this.f9615d = str4;
        this.f9616e = str5;
        this.f9617f = str6;
        this.f9618g = str7;
        this.f9619h = str8;
        this.f9620i = str9;
    }

    public String getBusinessArea() {
        return this.f9612a;
    }

    public String getOpentimeToday() {
        return this.f9613b;
    }

    public String getOpentimeWeek() {
        return this.f9614c;
    }

    public String getTel() {
        return this.f9615d;
    }

    public String getTag() {
        return this.f9616e;
    }

    public String getmRating() {
        return this.f9617f;
    }

    public String getCost() {
        return this.f9618g;
    }

    public String getParkingType() {
        return this.f9619h;
    }

    public String getAlias() {
        return this.f9620i;
    }

    public String getCPID() {
        return this.f9621j;
    }

    public void setCPID(String str) {
        this.f9621j = str;
    }

    public Business(Parcel parcel) {
        this.f9612a = parcel.readString();
        this.f9613b = parcel.readString();
        this.f9614c = parcel.readString();
        this.f9615d = parcel.readString();
        this.f9616e = parcel.readString();
        this.f9617f = parcel.readString();
        this.f9618g = parcel.readString();
        this.f9619h = parcel.readString();
        this.f9620i = parcel.readString();
        this.f9621j = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9612a);
        parcel.writeString(this.f9613b);
        parcel.writeString(this.f9614c);
        parcel.writeString(this.f9615d);
        parcel.writeString(this.f9616e);
        parcel.writeString(this.f9617f);
        parcel.writeString(this.f9618g);
        parcel.writeString(this.f9619h);
        parcel.writeString(this.f9620i);
        parcel.writeString(this.f9621j);
    }
}
