package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class District implements Parcelable {
    public static final Parcelable.Creator<District> CREATOR = new Parcelable.Creator<District>() { // from class: com.amap.api.services.route.District.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ District[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ District createFromParcel(Parcel parcel) {
            return m7060a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static District m7060a(Parcel parcel) {
            return new District(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9778a;

    /* JADX INFO: renamed from: b */
    private String f9779b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDistrictName() {
        return this.f9778a;
    }

    public void setDistrictName(String str) {
        this.f9778a = str;
    }

    public String getDistrictAdcode() {
        return this.f9779b;
    }

    public void setDistrictAdcode(String str) {
        this.f9779b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9778a);
        parcel.writeString(this.f9779b);
    }

    public District(Parcel parcel) {
        this.f9778a = parcel.readString();
        this.f9779b = parcel.readString();
    }

    public District() {
    }
}
