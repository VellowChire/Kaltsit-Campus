package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class IndoorDataV2 implements Parcelable {
    public static final Parcelable.Creator<IndoorDataV2> CREATOR = new Parcelable.Creator<IndoorDataV2>() { // from class: com.amap.api.services.poisearch.IndoorDataV2.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IndoorDataV2 createFromParcel(Parcel parcel) {
            return m7025a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IndoorDataV2[] newArray(int i) {
            return m7026a(i);
        }

        /* JADX INFO: renamed from: a */
        private static IndoorDataV2 m7025a(Parcel parcel) {
            return new IndoorDataV2(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static IndoorDataV2[] m7026a(int i) {
            return new IndoorDataV2[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private boolean f9625a;

    /* JADX INFO: renamed from: b */
    private String f9626b;

    /* JADX INFO: renamed from: c */
    private int f9627c;

    /* JADX INFO: renamed from: d */
    private String f9628d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IndoorDataV2(boolean z, String str, int i, String str2) {
        this.f9625a = z;
        this.f9626b = str;
        this.f9627c = i;
        this.f9628d = str2;
    }

    public void setIndoorMap(boolean z) {
        this.f9625a = z;
    }

    public boolean isIndoorMap() {
        return this.f9625a;
    }

    public String getPoiId() {
        return this.f9626b;
    }

    public void setPoiId(String str) {
        this.f9626b = str;
    }

    public int getFloor() {
        return this.f9627c;
    }

    public void setFloor(int i) {
        this.f9627c = i;
    }

    public String getFloorName() {
        return this.f9628d;
    }

    public void setFloorName(String str) {
        this.f9628d = str;
    }

    public IndoorDataV2(Parcel parcel) {
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f9625a = zArr[0];
        this.f9626b = parcel.readString();
        this.f9627c = parcel.readInt();
        this.f9628d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBooleanArray(new boolean[]{this.f9625a});
        parcel.writeString(this.f9626b);
        parcel.writeInt(this.f9627c);
        parcel.writeString(this.f9628d);
    }
}
