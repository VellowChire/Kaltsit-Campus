package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DrivePlanStep implements Parcelable {
    public static final Parcelable.Creator<DrivePlanStep> CREATOR = new Parcelable.Creator<DrivePlanStep>() { // from class: com.amap.api.services.route.DrivePlanStep.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DrivePlanStep[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DrivePlanStep createFromParcel(Parcel parcel) {
            return m7065a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DrivePlanStep m7065a(Parcel parcel) {
            return new DrivePlanStep(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9797a;

    /* JADX INFO: renamed from: b */
    private String f9798b;

    /* JADX INFO: renamed from: c */
    private float f9799c;

    /* JADX INFO: renamed from: d */
    private boolean f9800d;

    /* JADX INFO: renamed from: e */
    private List<LatLonPoint> f9801e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getRoad() {
        return this.f9797a;
    }

    public void setAdCode(String str) {
        this.f9798b = str;
    }

    public String getAdCode() {
        return this.f9798b;
    }

    public void setRoad(String str) {
        this.f9797a = str;
    }

    public float getDistance() {
        return this.f9799c;
    }

    public void setDistance(float f) {
        this.f9799c = f;
    }

    public boolean getToll() {
        return this.f9800d;
    }

    public void setToll(boolean z) {
        this.f9800d = z;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f9801e;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f9801e = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9797a);
        parcel.writeString(this.f9798b);
        parcel.writeFloat(this.f9799c);
        parcel.writeInt(this.f9800d ? 1 : 0);
        parcel.writeFloat(this.f9799c);
        parcel.writeTypedList(this.f9801e);
    }

    public DrivePlanStep(Parcel parcel) {
        this.f9801e = new ArrayList();
        this.f9797a = parcel.readString();
        this.f9798b = parcel.readString();
        this.f9799c = parcel.readFloat();
        this.f9800d = parcel.readInt() == 1;
        this.f9799c = parcel.readFloat();
        this.f9801e = parcel.createTypedArrayList(LatLonPoint.CREATOR);
    }

    public DrivePlanStep() {
        this.f9801e = new ArrayList();
    }
}
