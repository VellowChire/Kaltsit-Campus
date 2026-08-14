package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class IndoorData implements Parcelable {
    public static final Parcelable.Creator<IndoorData> CREATOR = new Parcelable.Creator<IndoorData>() { // from class: com.amap.api.services.poisearch.IndoorData.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IndoorData createFromParcel(Parcel parcel) {
            return m7023a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IndoorData[] newArray(int i) {
            return m7024a(i);
        }

        /* JADX INFO: renamed from: a */
        private static IndoorData m7023a(Parcel parcel) {
            return new IndoorData(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static IndoorData[] m7024a(int i) {
            return new IndoorData[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9622a;

    /* JADX INFO: renamed from: b */
    private int f9623b;

    /* JADX INFO: renamed from: c */
    private String f9624c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IndoorData(String str, int i, String str2) {
        this.f9622a = str;
        this.f9623b = i;
        this.f9624c = str2;
    }

    public String getPoiId() {
        return this.f9622a;
    }

    public void setPoiId(String str) {
        this.f9622a = str;
    }

    public int getFloor() {
        return this.f9623b;
    }

    public void setFloor(int i) {
        this.f9623b = i;
    }

    public String getFloorName() {
        return this.f9624c;
    }

    public void setFloorName(String str) {
        this.f9624c = str;
    }

    public IndoorData(Parcel parcel) {
        this.f9622a = parcel.readString();
        this.f9623b = parcel.readInt();
        this.f9624c = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9622a);
        parcel.writeInt(this.f9623b);
        parcel.writeString(this.f9624c);
    }
}
