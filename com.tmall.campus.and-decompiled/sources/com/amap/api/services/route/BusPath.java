package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusPath extends Path implements Parcelable {
    public static final Parcelable.Creator<BusPath> CREATOR = new Parcelable.Creator<BusPath>() { // from class: com.amap.api.services.route.BusPath.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusPath[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusPath createFromParcel(Parcel parcel) {
            return m7046a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static BusPath m7046a(Parcel parcel) {
            return new BusPath(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private float f9718a;

    /* JADX INFO: renamed from: b */
    private boolean f9719b;

    /* JADX INFO: renamed from: c */
    private float f9720c;

    /* JADX INFO: renamed from: d */
    private float f9721d;

    /* JADX INFO: renamed from: e */
    private List<BusStep> f9722e;

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getCost() {
        return this.f9718a;
    }

    public void setCost(float f) {
        this.f9718a = f;
    }

    public boolean isNightBus() {
        return this.f9719b;
    }

    public void setNightBus(boolean z) {
        this.f9719b = z;
    }

    public float getWalkDistance() {
        return this.f9720c;
    }

    public void setWalkDistance(float f) {
        this.f9720c = f;
    }

    public float getBusDistance() {
        return this.f9721d;
    }

    public void setBusDistance(float f) {
        this.f9721d = f;
    }

    public List<BusStep> getSteps() {
        return this.f9722e;
    }

    public void setSteps(List<BusStep> list) {
        this.f9722e = list;
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f9718a);
        parcel.writeBooleanArray(new boolean[]{this.f9719b});
        parcel.writeFloat(this.f9720c);
        parcel.writeFloat(this.f9721d);
        parcel.writeTypedList(this.f9722e);
    }

    public BusPath(Parcel parcel) {
        super(parcel);
        this.f9722e = new ArrayList();
        this.f9718a = parcel.readFloat();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f9719b = zArr[0];
        this.f9720c = parcel.readFloat();
        this.f9721d = parcel.readFloat();
        this.f9722e = parcel.createTypedArrayList(BusStep.CREATOR);
    }

    public BusPath() {
        this.f9722e = new ArrayList();
    }
}
