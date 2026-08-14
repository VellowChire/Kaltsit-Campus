package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DrivePlanPath implements Parcelable {
    public static final Parcelable.Creator<DrivePlanPath> CREATOR = new Parcelable.Creator<DrivePlanPath>() { // from class: com.amap.api.services.route.DrivePlanPath.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DrivePlanPath[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DrivePlanPath createFromParcel(Parcel parcel) {
            return m7064a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static DrivePlanPath m7064a(Parcel parcel) {
            return new DrivePlanPath(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    float f9794a;

    /* JADX INFO: renamed from: b */
    int f9795b;

    /* JADX INFO: renamed from: c */
    private List<DrivePlanStep> f9796c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getDistance() {
        return this.f9794a;
    }

    public void setDistance(float f) {
        this.f9794a = f;
    }

    public float getTrafficLights() {
        return this.f9795b;
    }

    public void setTrafficLights(int i) {
        this.f9795b = i;
    }

    public List<DrivePlanStep> getSteps() {
        return this.f9796c;
    }

    public void setSteps(List<DrivePlanStep> list) {
        this.f9796c = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f9794a);
        parcel.writeInt(this.f9795b);
        parcel.writeTypedList(this.f9796c);
    }

    public DrivePlanPath(Parcel parcel) {
        this.f9796c = new ArrayList();
        this.f9794a = parcel.readFloat();
        this.f9795b = parcel.readInt();
        this.f9796c = parcel.createTypedArrayList(DrivePlanStep.CREATOR);
    }

    public DrivePlanPath() {
        this.f9796c = new ArrayList();
    }
}
