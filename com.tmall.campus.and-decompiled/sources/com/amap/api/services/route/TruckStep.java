package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TruckStep implements Parcelable {
    public static final Parcelable.Creator<TruckStep> CREATOR = new Parcelable.Creator<TruckStep>() { // from class: com.amap.api.services.route.TruckStep.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TruckStep createFromParcel(Parcel parcel) {
            return m7134a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TruckStep[] newArray(int i) {
            return m7135a(i);
        }

        /* JADX INFO: renamed from: a */
        private static TruckStep m7134a(Parcel parcel) {
            return new TruckStep(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static TruckStep[] m7135a(int i) {
            return new TruckStep[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f10045a;

    /* JADX INFO: renamed from: b */
    private String f10046b;

    /* JADX INFO: renamed from: c */
    private String f10047c;

    /* JADX INFO: renamed from: d */
    private float f10048d;

    /* JADX INFO: renamed from: e */
    private float f10049e;

    /* JADX INFO: renamed from: f */
    private float f10050f;

    /* JADX INFO: renamed from: g */
    private String f10051g;

    /* JADX INFO: renamed from: h */
    private float f10052h;

    /* JADX INFO: renamed from: i */
    private List<LatLonPoint> f10053i;

    /* JADX INFO: renamed from: j */
    private String f10054j;

    /* JADX INFO: renamed from: k */
    private String f10055k;

    /* JADX INFO: renamed from: l */
    private List<RouteSearchCity> f10056l;

    /* JADX INFO: renamed from: m */
    private List<TMC> f10057m;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TruckStep() {
    }

    public TruckStep(Parcel parcel) {
        this.f10045a = parcel.readString();
        this.f10046b = parcel.readString();
        this.f10047c = parcel.readString();
        this.f10048d = parcel.readFloat();
        this.f10049e = parcel.readFloat();
        this.f10050f = parcel.readFloat();
        this.f10051g = parcel.readString();
        this.f10052h = parcel.readFloat();
        this.f10053i = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f10054j = parcel.readString();
        this.f10055k = parcel.readString();
        this.f10056l = parcel.createTypedArrayList(RouteSearchCity.CREATOR);
        this.f10057m = parcel.createTypedArrayList(TMC.CREATOR);
    }

    public void setInstruction(String str) {
        this.f10045a = str;
    }

    public void setOrientation(String str) {
        this.f10046b = str;
    }

    public void setRoad(String str) {
        this.f10047c = str;
    }

    public void setTolls(float f) {
        this.f10048d = f;
    }

    public void setDistance(float f) {
        this.f10049e = f;
    }

    public void setTollDistance(float f) {
        this.f10050f = f;
    }

    public void setTollRoad(String str) {
        this.f10051g = str;
    }

    public void setDuration(float f) {
        this.f10052h = f;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f10053i = list;
    }

    public void setAction(String str) {
        this.f10054j = str;
    }

    public void setAssistantAction(String str) {
        this.f10055k = str;
    }

    public void setRouteSearchCityList(List<RouteSearchCity> list) {
        this.f10056l = list;
    }

    public void setTMCs(List<TMC> list) {
        this.f10057m = list;
    }

    public String getInstruction() {
        return this.f10045a;
    }

    public String getOrientation() {
        return this.f10046b;
    }

    public String getRoad() {
        return this.f10047c;
    }

    public float getTolls() {
        return this.f10048d;
    }

    public float getDistance() {
        return this.f10049e;
    }

    public float getTollDistance() {
        return this.f10050f;
    }

    public String getTollRoad() {
        return this.f10051g;
    }

    public float getDuration() {
        return this.f10052h;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f10053i;
    }

    public String getAction() {
        return this.f10054j;
    }

    public String getAssistantAction() {
        return this.f10055k;
    }

    public List<RouteSearchCity> getRouteSearchCityList() {
        return this.f10056l;
    }

    public List<TMC> getTMCs() {
        return this.f10057m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10045a);
        parcel.writeString(this.f10046b);
        parcel.writeString(this.f10047c);
        parcel.writeFloat(this.f10048d);
        parcel.writeFloat(this.f10049e);
        parcel.writeFloat(this.f10050f);
        parcel.writeString(this.f10051g);
        parcel.writeFloat(this.f10052h);
        parcel.writeTypedList(this.f10053i);
        parcel.writeString(this.f10054j);
        parcel.writeString(this.f10055k);
        parcel.writeTypedList(this.f10056l);
        parcel.writeTypedList(this.f10057m);
    }
}
