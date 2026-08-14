package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WalkStep implements Parcelable {
    public static final Parcelable.Creator<WalkStep> CREATOR = new Parcelable.Creator<WalkStep>() { // from class: com.amap.api.services.route.WalkStep.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ WalkStep[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WalkStep createFromParcel(Parcel parcel) {
            return m7141a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static WalkStep m7141a(Parcel parcel) {
            return new WalkStep(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f10063a;

    /* JADX INFO: renamed from: b */
    private String f10064b;

    /* JADX INFO: renamed from: c */
    private String f10065c;

    /* JADX INFO: renamed from: d */
    private float f10066d;

    /* JADX INFO: renamed from: e */
    private float f10067e;

    /* JADX INFO: renamed from: f */
    private List<LatLonPoint> f10068f;

    /* JADX INFO: renamed from: g */
    private String f10069g;

    /* JADX INFO: renamed from: h */
    private String f10070h;

    /* JADX INFO: renamed from: i */
    private int f10071i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getInstruction() {
        return this.f10063a;
    }

    public void setInstruction(String str) {
        this.f10063a = str;
    }

    public String getOrientation() {
        return this.f10064b;
    }

    public void setOrientation(String str) {
        this.f10064b = str;
    }

    public String getRoad() {
        return this.f10065c;
    }

    public void setRoad(String str) {
        this.f10065c = str;
    }

    public float getDistance() {
        return this.f10066d;
    }

    public void setDistance(float f) {
        this.f10066d = f;
    }

    public float getDuration() {
        return this.f10067e;
    }

    public void setDuration(float f) {
        this.f10067e = f;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f10068f;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f10068f = list;
    }

    public String getAction() {
        return this.f10069g;
    }

    public void setAction(String str) {
        this.f10069g = str;
    }

    public String getAssistantAction() {
        return this.f10070h;
    }

    public void setAssistantAction(String str) {
        this.f10070h = str;
    }

    public int getRoadType() {
        return this.f10071i;
    }

    public void setRoadType(int i) {
        this.f10071i = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10063a);
        parcel.writeString(this.f10064b);
        parcel.writeString(this.f10065c);
        parcel.writeFloat(this.f10066d);
        parcel.writeFloat(this.f10067e);
        parcel.writeTypedList(this.f10068f);
        parcel.writeString(this.f10069g);
        parcel.writeString(this.f10070h);
        parcel.writeInt(this.f10071i);
    }

    public WalkStep(Parcel parcel) {
        this.f10068f = new ArrayList();
        this.f10063a = parcel.readString();
        this.f10064b = parcel.readString();
        this.f10065c = parcel.readString();
        this.f10066d = parcel.readFloat();
        this.f10067e = parcel.readFloat();
        this.f10068f = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f10069g = parcel.readString();
        this.f10070h = parcel.readString();
        this.f10071i = parcel.readInt();
    }

    public WalkStep() {
        this.f10068f = new ArrayList();
    }
}
