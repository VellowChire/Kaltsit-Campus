package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TMC implements Parcelable {
    public static final Parcelable.Creator<TMC> CREATOR = new Parcelable.Creator<TMC>() { // from class: com.amap.api.services.route.TMC.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TMC[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TMC createFromParcel(Parcel parcel) {
            return m7123a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static TMC m7123a(Parcel parcel) {
            return new TMC(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private int f10009a;

    /* JADX INFO: renamed from: b */
    private String f10010b;

    /* JADX INFO: renamed from: c */
    private List<LatLonPoint> f10011c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDistance() {
        return this.f10009a;
    }

    public String getStatus() {
        return this.f10010b;
    }

    public void setDistance(int i) {
        this.f10009a = i;
    }

    public void setStatus(String str) {
        this.f10010b = str;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f10011c;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f10011c = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f10009a);
        parcel.writeString(this.f10010b);
        parcel.writeTypedList(this.f10011c);
    }

    public TMC(Parcel parcel) {
        this.f10011c = new ArrayList();
        this.f10009a = parcel.readInt();
        this.f10010b = parcel.readString();
        this.f10011c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
    }

    public TMC() {
        this.f10011c = new ArrayList();
    }
}
