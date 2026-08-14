package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class OfflineMapProvince extends Province {
    public static final Parcelable.Creator<OfflineMapProvince> CREATOR = new Parcelable.Creator<OfflineMapProvince>() { // from class: com.amap.api.maps.offlinemap.OfflineMapProvince.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OfflineMapProvince createFromParcel(Parcel parcel) {
            return m6959a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OfflineMapProvince[] newArray(int i) {
            return m6960a(i);
        }

        /* JADX INFO: renamed from: a */
        private static OfflineMapProvince m6959a(Parcel parcel) {
            return new OfflineMapProvince(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static OfflineMapProvince[] m6960a(int i) {
            return new OfflineMapProvince[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9330a;

    /* JADX INFO: renamed from: b */
    private int f9331b;

    /* JADX INFO: renamed from: c */
    private long f9332c;

    /* JADX INFO: renamed from: d */
    private String f9333d;

    /* JADX INFO: renamed from: e */
    private int f9334e;

    /* JADX INFO: renamed from: f */
    private ArrayList<OfflineMapCity> f9335f;

    @Override // com.amap.api.maps.offlinemap.Province, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OfflineMapProvince() {
        this.f9331b = 6;
        this.f9334e = 0;
    }

    public String getUrl() {
        return this.f9330a;
    }

    public void setUrl(String str) {
        this.f9330a = str;
    }

    public int getState() {
        return this.f9331b;
    }

    public void setState(int i) {
        this.f9331b = i;
    }

    public long getSize() {
        return this.f9332c;
    }

    public void setSize(long j) {
        this.f9332c = j;
    }

    public String getVersion() {
        return this.f9333d;
    }

    public void setVersion(String str) {
        this.f9333d = str;
    }

    public int getcompleteCode() {
        return this.f9334e;
    }

    public void setCompleteCode(int i) {
        this.f9334e = i;
    }

    @Override // com.amap.api.maps.offlinemap.Province, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f9330a);
        parcel.writeInt(this.f9331b);
        parcel.writeLong(this.f9332c);
        parcel.writeString(this.f9333d);
        parcel.writeInt(this.f9334e);
        parcel.writeTypedList(this.f9335f);
    }

    public ArrayList<OfflineMapCity> getCityList() {
        ArrayList<OfflineMapCity> arrayList = this.f9335f;
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    public ArrayList<OfflineMapCity> getDownloadedCityList() {
        ArrayList<OfflineMapCity> arrayList = new ArrayList<>();
        ArrayList<OfflineMapCity> arrayList2 = this.f9335f;
        if (arrayList2 == null) {
            return arrayList;
        }
        for (OfflineMapCity offlineMapCity : arrayList2) {
            if (offlineMapCity.getState() != 6) {
                arrayList.add(offlineMapCity);
            }
        }
        return arrayList;
    }

    public void setCityList(ArrayList<OfflineMapCity> arrayList) {
        this.f9335f = arrayList;
    }

    public OfflineMapProvince(Parcel parcel) {
        super(parcel);
        this.f9331b = 6;
        this.f9334e = 0;
        this.f9330a = parcel.readString();
        this.f9331b = parcel.readInt();
        this.f9332c = parcel.readLong();
        this.f9333d = parcel.readString();
        this.f9334e = parcel.readInt();
        this.f9335f = parcel.createTypedArrayList(OfflineMapCity.CREATOR);
    }
}
