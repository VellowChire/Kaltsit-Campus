package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RideStep implements Parcelable {
    public static final Parcelable.Creator<RideStep> CREATOR = new Parcelable.Creator<RideStep>() { // from class: com.amap.api.services.route.RideStep.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RideStep createFromParcel(Parcel parcel) {
            return m7086a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RideStep[] newArray(int i) {
            return m7087a(i);
        }

        /* JADX INFO: renamed from: a */
        private static RideStep m7086a(Parcel parcel) {
            return new RideStep(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RideStep[] m7087a(int i) {
            return new RideStep[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9860a;

    /* JADX INFO: renamed from: b */
    private String f9861b;

    /* JADX INFO: renamed from: c */
    private String f9862c;

    /* JADX INFO: renamed from: d */
    private float f9863d;

    /* JADX INFO: renamed from: e */
    private float f9864e;

    /* JADX INFO: renamed from: f */
    private List<LatLonPoint> f9865f;

    /* JADX INFO: renamed from: g */
    private String f9866g;

    /* JADX INFO: renamed from: h */
    private String f9867h;

    /* JADX INFO: renamed from: i */
    private int f9868i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RideStep() {
        this.f9865f = new ArrayList();
    }

    public String getInstruction() {
        return this.f9860a;
    }

    public void setInstruction(String str) {
        this.f9860a = str;
    }

    public String getOrientation() {
        return this.f9861b;
    }

    public void setOrientation(String str) {
        this.f9861b = str;
    }

    public String getRoad() {
        return this.f9862c;
    }

    public void setRoad(String str) {
        this.f9862c = str;
    }

    public float getDistance() {
        return this.f9863d;
    }

    public void setDistance(float f) {
        this.f9863d = f;
    }

    public float getDuration() {
        return this.f9864e;
    }

    public void setDuration(float f) {
        this.f9864e = f;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f9865f;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f9865f = list;
    }

    public String getAction() {
        return this.f9866g;
    }

    public void setAction(String str) {
        this.f9866g = str;
    }

    public String getAssistantAction() {
        return this.f9867h;
    }

    public void setAssistantAction(String str) {
        this.f9867h = str;
    }

    public int getRoadType() {
        return this.f9868i;
    }

    public void setRoadType(int i) {
        this.f9868i = i;
    }

    public RideStep(Parcel parcel) {
        this.f9865f = new ArrayList();
        this.f9860a = parcel.readString();
        this.f9861b = parcel.readString();
        this.f9862c = parcel.readString();
        this.f9863d = parcel.readFloat();
        this.f9864e = parcel.readFloat();
        this.f9865f = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f9866g = parcel.readString();
        this.f9867h = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9860a);
        parcel.writeString(this.f9861b);
        parcel.writeString(this.f9862c);
        parcel.writeFloat(this.f9863d);
        parcel.writeFloat(this.f9864e);
        parcel.writeTypedList(this.f9865f);
        parcel.writeString(this.f9866g);
        parcel.writeString(this.f9867h);
    }
}
