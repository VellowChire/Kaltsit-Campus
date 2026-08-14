package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DriveStep implements Parcelable {
    public static final Parcelable.Creator<DriveStep> CREATOR = new Parcelable.Creator<DriveStep>() { // from class: com.amap.api.services.route.DriveStep.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DriveStep[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveStep createFromParcel(Parcel parcel) {
            return m7072a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DriveStep m7072a(Parcel parcel) {
            return new DriveStep(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9811a;

    /* JADX INFO: renamed from: b */
    private String f9812b;

    /* JADX INFO: renamed from: c */
    private String f9813c;

    /* JADX INFO: renamed from: d */
    private float f9814d;

    /* JADX INFO: renamed from: e */
    private float f9815e;

    /* JADX INFO: renamed from: f */
    private float f9816f;

    /* JADX INFO: renamed from: g */
    private String f9817g;

    /* JADX INFO: renamed from: h */
    private float f9818h;

    /* JADX INFO: renamed from: i */
    private List<LatLonPoint> f9819i;

    /* JADX INFO: renamed from: j */
    private String f9820j;

    /* JADX INFO: renamed from: k */
    private String f9821k;

    /* JADX INFO: renamed from: l */
    private List<RouteSearchCity> f9822l;

    /* JADX INFO: renamed from: m */
    private List<TMC> f9823m;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getInstruction() {
        return this.f9811a;
    }

    public void setInstruction(String str) {
        this.f9811a = str;
    }

    public String getOrientation() {
        return this.f9812b;
    }

    public void setOrientation(String str) {
        this.f9812b = str;
    }

    public String getRoad() {
        return this.f9813c;
    }

    public void setRoad(String str) {
        this.f9813c = str;
    }

    public float getDistance() {
        return this.f9814d;
    }

    public void setDistance(float f) {
        this.f9814d = f;
    }

    public float getTolls() {
        return this.f9815e;
    }

    public void setTolls(float f) {
        this.f9815e = f;
    }

    public float getTollDistance() {
        return this.f9816f;
    }

    public void setTollDistance(float f) {
        this.f9816f = f;
    }

    public String getTollRoad() {
        return this.f9817g;
    }

    public void setTollRoad(String str) {
        this.f9817g = str;
    }

    public float getDuration() {
        return this.f9818h;
    }

    public void setDuration(float f) {
        this.f9818h = f;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f9819i;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f9819i = list;
    }

    public String getAction() {
        return this.f9820j;
    }

    public void setAction(String str) {
        this.f9820j = str;
    }

    public String getAssistantAction() {
        return this.f9821k;
    }

    public void setAssistantAction(String str) {
        this.f9821k = str;
    }

    public List<RouteSearchCity> getRouteSearchCityList() {
        return this.f9822l;
    }

    public void setRouteSearchCityList(List<RouteSearchCity> list) {
        this.f9822l = list;
    }

    public List<TMC> getTMCs() {
        return this.f9823m;
    }

    public void setTMCs(List<TMC> list) {
        this.f9823m = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9811a);
        parcel.writeString(this.f9812b);
        parcel.writeString(this.f9813c);
        parcel.writeFloat(this.f9814d);
        parcel.writeFloat(this.f9815e);
        parcel.writeFloat(this.f9816f);
        parcel.writeString(this.f9817g);
        parcel.writeFloat(this.f9818h);
        parcel.writeTypedList(this.f9819i);
        parcel.writeString(this.f9820j);
        parcel.writeString(this.f9821k);
        parcel.writeTypedList(this.f9822l);
        parcel.writeTypedList(this.f9823m);
    }

    public DriveStep(Parcel parcel) {
        this.f9819i = new ArrayList();
        this.f9822l = new ArrayList();
        this.f9823m = new ArrayList();
        this.f9811a = parcel.readString();
        this.f9812b = parcel.readString();
        this.f9813c = parcel.readString();
        this.f9814d = parcel.readFloat();
        this.f9815e = parcel.readFloat();
        this.f9816f = parcel.readFloat();
        this.f9817g = parcel.readString();
        this.f9818h = parcel.readFloat();
        this.f9819i = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f9820j = parcel.readString();
        this.f9821k = parcel.readString();
        this.f9822l = parcel.createTypedArrayList(RouteSearchCity.CREATOR);
        this.f9823m = parcel.createTypedArrayList(TMC.CREATOR);
    }

    public DriveStep() {
        this.f9819i = new ArrayList();
        this.f9822l = new ArrayList();
        this.f9823m = new ArrayList();
    }
}
