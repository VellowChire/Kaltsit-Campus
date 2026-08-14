package com.amap.api.fence;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.location.DPoint;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DistrictItem implements Parcelable {
    public static final Parcelable.Creator<DistrictItem> CREATOR = new Parcelable.Creator<DistrictItem>() { // from class: com.amap.api.fence.DistrictItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictItem createFromParcel(Parcel parcel) {
            return m6775a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictItem[] newArray(int i) {
            return m6776a(i);
        }

        /* JADX INFO: renamed from: a */
        private static DistrictItem m6775a(Parcel parcel) {
            return new DistrictItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DistrictItem[] m6776a(int i) {
            return new DistrictItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9029a;

    /* JADX INFO: renamed from: b */
    private String f9030b;

    /* JADX INFO: renamed from: c */
    private String f9031c;

    /* JADX INFO: renamed from: d */
    private List<DPoint> f9032d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCitycode() {
        return this.f9030b;
    }

    public void setCitycode(String str) {
        this.f9030b = str;
    }

    public String getAdcode() {
        return this.f9031c;
    }

    public void setAdcode(String str) {
        this.f9031c = str;
    }

    public List<DPoint> getPolyline() {
        return this.f9032d;
    }

    public void setPolyline(List<DPoint> list) {
        this.f9032d = list;
    }

    public String getDistrictName() {
        return this.f9029a;
    }

    public void setDistrictName(String str) {
        this.f9029a = str;
    }

    public static Parcelable.Creator<DistrictItem> getCreator() {
        return CREATOR;
    }

    public DistrictItem() {
        this.f9029a = "";
        this.f9030b = null;
        this.f9031c = null;
        this.f9032d = null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9029a);
        parcel.writeString(this.f9030b);
        parcel.writeString(this.f9031c);
        parcel.writeTypedList(this.f9032d);
    }

    public DistrictItem(Parcel parcel) {
        this.f9029a = "";
        this.f9030b = null;
        this.f9031c = null;
        this.f9032d = null;
        this.f9029a = parcel.readString();
        this.f9030b = parcel.readString();
        this.f9031c = parcel.readString();
        this.f9032d = parcel.createTypedArrayList(DPoint.CREATOR);
    }
}
