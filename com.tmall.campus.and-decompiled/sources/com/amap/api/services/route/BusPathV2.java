package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusPathV2 extends Path implements Parcelable {
    public static final Parcelable.Creator<BusPathV2> CREATOR = new Parcelable.Creator<BusPathV2>() { // from class: com.amap.api.services.route.BusPathV2.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusPathV2[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusPathV2 createFromParcel(Parcel parcel) {
            return m7047a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static BusPathV2 m7047a(Parcel parcel) {
            return new BusPathV2(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private float f9723a;

    /* JADX INFO: renamed from: b */
    private boolean f9724b;

    /* JADX INFO: renamed from: c */
    private float f9725c;

    /* JADX INFO: renamed from: d */
    private float f9726d;

    /* JADX INFO: renamed from: e */
    private List<BusStepV2> f9727e;

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getCost() {
        return this.f9723a;
    }

    public void setCost(float f) {
        this.f9723a = f;
    }

    public boolean isNightBus() {
        return this.f9724b;
    }

    public void setNightBus(boolean z) {
        this.f9724b = z;
    }

    public float getWalkDistance() {
        return this.f9725c;
    }

    public void setWalkDistance(float f) {
        this.f9725c = f;
    }

    public float getBusDistance() {
        return this.f9726d;
    }

    public void setBusDistance(float f) {
        this.f9726d = f;
    }

    public List<BusStepV2> getSteps() {
        return this.f9727e;
    }

    public void setSteps(List<BusStepV2> list) {
        this.f9727e = list;
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f9723a);
        parcel.writeBooleanArray(new boolean[]{this.f9724b});
        parcel.writeFloat(this.f9725c);
        parcel.writeFloat(this.f9726d);
        parcel.writeTypedList(this.f9727e);
    }

    public BusPathV2(Parcel parcel) {
        super(parcel);
        this.f9727e = new ArrayList();
        this.f9723a = parcel.readFloat();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f9724b = zArr[0];
        this.f9725c = parcel.readFloat();
        this.f9726d = parcel.readFloat();
        this.f9727e = parcel.createTypedArrayList(BusStepV2.CREATOR);
    }

    public BusPathV2() {
        this.f9727e = new ArrayList();
    }
}
