package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DriveStepV2 implements Parcelable {
    public static final Parcelable.Creator<DriveStepV2> CREATOR = new Parcelable.Creator<DriveStepV2>() { // from class: com.amap.api.services.route.DriveStepV2.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DriveStepV2[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveStepV2 createFromParcel(Parcel parcel) {
            return m7073a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DriveStepV2 m7073a(Parcel parcel) {
            return new DriveStepV2(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9824a;

    /* JADX INFO: renamed from: b */
    private String f9825b;

    /* JADX INFO: renamed from: c */
    private String f9826c;

    /* JADX INFO: renamed from: d */
    private List<LatLonPoint> f9827d;

    /* JADX INFO: renamed from: e */
    private List<RouteSearchCity> f9828e;

    /* JADX INFO: renamed from: f */
    private List<TMC> f9829f;

    /* JADX INFO: renamed from: g */
    private int f9830g;

    /* JADX INFO: renamed from: h */
    private Cost f9831h;

    /* JADX INFO: renamed from: i */
    private Navi f9832i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Navi getNavi() {
        return this.f9832i;
    }

    public void setNavi(Navi navi) {
        this.f9832i = navi;
    }

    public Cost getCostDetail() {
        return this.f9831h;
    }

    public void setCostDetail(Cost cost) {
        this.f9831h = cost;
    }

    public int getStepDistance() {
        return this.f9830g;
    }

    public void setStepDistance(int i) {
        this.f9830g = i;
    }

    public String getInstruction() {
        return this.f9824a;
    }

    public void setInstruction(String str) {
        this.f9824a = str;
    }

    public String getOrientation() {
        return this.f9825b;
    }

    public void setOrientation(String str) {
        this.f9825b = str;
    }

    public String getRoad() {
        return this.f9826c;
    }

    public void setRoad(String str) {
        this.f9826c = str;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f9827d;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f9827d = list;
    }

    public List<RouteSearchCity> getRouteSearchCityList() {
        return this.f9828e;
    }

    public void setRouteSearchCityList(List<RouteSearchCity> list) {
        this.f9828e = list;
    }

    public List<TMC> getTMCs() {
        return this.f9829f;
    }

    public void setTMCs(List<TMC> list) {
        this.f9829f = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9824a);
        parcel.writeString(this.f9825b);
        parcel.writeString(this.f9826c);
        parcel.writeTypedList(this.f9827d);
        parcel.writeTypedList(this.f9828e);
        parcel.writeTypedList(this.f9829f);
    }

    public DriveStepV2(Parcel parcel) {
        this.f9827d = new ArrayList();
        this.f9828e = new ArrayList();
        this.f9829f = new ArrayList();
        this.f9830g = -1;
        this.f9824a = parcel.readString();
        this.f9825b = parcel.readString();
        this.f9826c = parcel.readString();
        this.f9827d = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f9828e = parcel.createTypedArrayList(RouteSearchCity.CREATOR);
        this.f9829f = parcel.createTypedArrayList(TMC.CREATOR);
    }

    public DriveStepV2() {
        this.f9827d = new ArrayList();
        this.f9828e = new ArrayList();
        this.f9829f = new ArrayList();
        this.f9830g = -1;
    }
}
