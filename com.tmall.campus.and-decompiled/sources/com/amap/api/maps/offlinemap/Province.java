package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class Province implements Parcelable {
    public static final Parcelable.Creator<Province> CREATOR = new Parcelable.Creator<Province>() { // from class: com.amap.api.maps.offlinemap.Province.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Province createFromParcel(Parcel parcel) {
            return m6961a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Province[] newArray(int i) {
            return m6962a(i);
        }

        /* JADX INFO: renamed from: a */
        private static Province m6961a(Parcel parcel) {
            return new Province(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static Province[] m6962a(int i) {
            return new Province[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9336a;

    /* JADX INFO: renamed from: b */
    private String f9337b;

    /* JADX INFO: renamed from: c */
    private String f9338c;

    /* JADX INFO: renamed from: d */
    private String f9339d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Province() {
        this.f9336a = "";
        this.f9339d = "";
    }

    public String getProvinceName() {
        return this.f9336a;
    }

    public String getJianpin() {
        return this.f9337b;
    }

    public String getPinyin() {
        return this.f9338c;
    }

    public void setProvinceName(String str) {
        this.f9336a = str;
    }

    public void setJianpin(String str) {
        this.f9337b = str;
    }

    public void setPinyin(String str) {
        this.f9338c = str;
    }

    public void setProvinceCode(String str) {
        this.f9339d = str;
    }

    public String getProvinceCode() {
        return this.f9339d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9336a);
        parcel.writeString(this.f9337b);
        parcel.writeString(this.f9338c);
        parcel.writeString(this.f9339d);
    }

    public Province(Parcel parcel) {
        this.f9336a = "";
        this.f9339d = "";
        this.f9336a = parcel.readString();
        this.f9337b = parcel.readString();
        this.f9338c = parcel.readString();
        this.f9339d = parcel.readString();
    }
}
