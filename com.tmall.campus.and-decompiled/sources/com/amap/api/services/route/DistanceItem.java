package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class DistanceItem implements Parcelable {
    public static final Parcelable.Creator<DistanceItem> CREATOR = new Parcelable.Creator<DistanceItem>() { // from class: com.amap.api.services.route.DistanceItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistanceItem createFromParcel(Parcel parcel) {
            return m7054a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistanceItem[] newArray(int i) {
            return m7055a(i);
        }

        /* JADX INFO: renamed from: a */
        private static DistanceItem m7054a(Parcel parcel) {
            return new DistanceItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DistanceItem[] m7055a(int i) {
            return new DistanceItem[i];
        }
    };
    public final int ERROR_CODE_NOT_IN_CHINA;
    public final int ERROR_CODE_NO_DRIVE;
    public final int ERROR_CODE_TOO_FAR;

    /* JADX INFO: renamed from: a */
    private int f9764a;

    /* JADX INFO: renamed from: b */
    private int f9765b;

    /* JADX INFO: renamed from: c */
    private float f9766c;

    /* JADX INFO: renamed from: d */
    private float f9767d;

    /* JADX INFO: renamed from: e */
    private String f9768e;

    /* JADX INFO: renamed from: f */
    private int f9769f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getOriginId() {
        return this.f9764a;
    }

    public int getDestId() {
        return this.f9765b;
    }

    public float getDistance() {
        return this.f9766c;
    }

    public float getDuration() {
        return this.f9767d;
    }

    public String getErrorInfo() {
        return this.f9768e;
    }

    public int getErrorCode() {
        return this.f9769f;
    }

    public void setOriginId(int i) {
        this.f9764a = i;
    }

    public void setDestId(int i) {
        this.f9765b = i;
    }

    public void setDistance(float f) {
        this.f9766c = f;
    }

    public void setDuration(float f) {
        this.f9767d = f;
    }

    public void setErrorInfo(String str) {
        this.f9768e = str;
    }

    public void setErrorCode(int i) {
        this.f9769f = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9764a);
        parcel.writeInt(this.f9765b);
        parcel.writeFloat(this.f9766c);
        parcel.writeFloat(this.f9767d);
        parcel.writeString(this.f9768e);
        parcel.writeInt(this.f9769f);
    }

    public DistanceItem() {
        this.ERROR_CODE_NO_DRIVE = 1;
        this.ERROR_CODE_TOO_FAR = 2;
        this.ERROR_CODE_NOT_IN_CHINA = 3;
        this.f9764a = 1;
        this.f9765b = 1;
        this.f9766c = 0.0f;
        this.f9767d = 0.0f;
    }

    public DistanceItem(Parcel parcel) {
        this.ERROR_CODE_NO_DRIVE = 1;
        this.ERROR_CODE_TOO_FAR = 2;
        this.ERROR_CODE_NOT_IN_CHINA = 3;
        this.f9764a = 1;
        this.f9765b = 1;
        this.f9766c = 0.0f;
        this.f9767d = 0.0f;
        this.f9764a = parcel.readInt();
        this.f9765b = parcel.readInt();
        this.f9766c = parcel.readFloat();
        this.f9767d = parcel.readFloat();
        this.f9768e = parcel.readString();
        this.f9769f = parcel.readInt();
    }
}
