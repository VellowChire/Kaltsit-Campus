package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class OfflineMapCity extends City {
    public static final Parcelable.Creator<OfflineMapCity> CREATOR = new Parcelable.Creator<OfflineMapCity>() { // from class: com.amap.api.maps.offlinemap.OfflineMapCity.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OfflineMapCity createFromParcel(Parcel parcel) {
            return m6950a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OfflineMapCity[] newArray(int i) {
            return m6951a(i);
        }

        /* JADX INFO: renamed from: a */
        private static OfflineMapCity m6950a(Parcel parcel) {
            return new OfflineMapCity(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static OfflineMapCity[] m6951a(int i) {
            return new OfflineMapCity[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9306a;

    /* JADX INFO: renamed from: b */
    private long f9307b;

    /* JADX INFO: renamed from: c */
    private int f9308c;

    /* JADX INFO: renamed from: d */
    private String f9309d;

    /* JADX INFO: renamed from: e */
    private int f9310e;

    @Override // com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OfflineMapCity() {
        this.f9306a = "";
        this.f9307b = 0L;
        this.f9308c = 6;
        this.f9309d = "";
        this.f9310e = 0;
    }

    public String getUrl() {
        return this.f9306a;
    }

    public void setUrl(String str) {
        this.f9306a = str;
    }

    public long getSize() {
        return this.f9307b;
    }

    public void setSize(long j) {
        this.f9307b = j;
    }

    public int getState() {
        return this.f9308c;
    }

    public void setState(int i) {
        this.f9308c = i;
    }

    public String getVersion() {
        return this.f9309d;
    }

    public void setVersion(String str) {
        this.f9309d = str;
    }

    public int getcompleteCode() {
        return this.f9310e;
    }

    public void setCompleteCode(int i) {
        this.f9310e = i;
    }

    @Override // com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f9306a);
        parcel.writeLong(this.f9307b);
        parcel.writeInt(this.f9308c);
        parcel.writeString(this.f9309d);
        parcel.writeInt(this.f9310e);
    }

    public OfflineMapCity(Parcel parcel) {
        super(parcel);
        this.f9306a = "";
        this.f9307b = 0L;
        this.f9308c = 6;
        this.f9309d = "";
        this.f9310e = 0;
        this.f9306a = parcel.readString();
        this.f9307b = parcel.readLong();
        this.f9308c = parcel.readInt();
        this.f9309d = parcel.readString();
        this.f9310e = parcel.readInt();
    }
}
