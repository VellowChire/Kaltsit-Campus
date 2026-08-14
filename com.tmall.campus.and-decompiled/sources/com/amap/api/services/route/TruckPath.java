package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TruckPath implements Parcelable {
    public static final Parcelable.Creator<TruckPath> CREATOR = new Parcelable.Creator<TruckPath>() { // from class: com.amap.api.services.route.TruckPath.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TruckPath createFromParcel(Parcel parcel) {
            return m7130a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TruckPath[] newArray(int i) {
            return m7131a(i);
        }

        /* JADX INFO: renamed from: a */
        private static TruckPath m7130a(Parcel parcel) {
            return new TruckPath(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static TruckPath[] m7131a(int i) {
            return new TruckPath[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private float f10033a;

    /* JADX INFO: renamed from: b */
    private long f10034b;

    /* JADX INFO: renamed from: c */
    private String f10035c;

    /* JADX INFO: renamed from: d */
    private float f10036d;

    /* JADX INFO: renamed from: e */
    private float f10037e;

    /* JADX INFO: renamed from: f */
    private int f10038f;

    /* JADX INFO: renamed from: g */
    private int f10039g;

    /* JADX INFO: renamed from: h */
    private List<TruckStep> f10040h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TruckPath() {
    }

    public TruckPath(Parcel parcel) {
        this.f10033a = parcel.readFloat();
        this.f10034b = parcel.readLong();
        this.f10035c = parcel.readString();
        this.f10036d = parcel.readFloat();
        this.f10037e = parcel.readFloat();
        this.f10038f = parcel.readInt();
        this.f10039g = parcel.readInt();
        this.f10040h = parcel.createTypedArrayList(TruckStep.CREATOR);
    }

    public void setDistance(float f) {
        this.f10033a = f;
    }

    public void setDuration(long j) {
        this.f10034b = j;
    }

    public void setStrategy(String str) {
        this.f10035c = str;
    }

    public void setTolls(float f) {
        this.f10036d = f;
    }

    public void setTollDistance(float f) {
        this.f10037e = f;
    }

    public void setTotalTrafficlights(int i) {
        this.f10038f = i;
    }

    public void setRestriction(int i) {
        this.f10039g = i;
    }

    public void setSteps(List<TruckStep> list) {
        this.f10040h = list;
    }

    public float getDistance() {
        return this.f10033a;
    }

    public long getDuration() {
        return this.f10034b;
    }

    public String getStrategy() {
        return this.f10035c;
    }

    public float getTolls() {
        return this.f10036d;
    }

    public float getTollDistance() {
        return this.f10037e;
    }

    public int getTotalTrafficlights() {
        return this.f10038f;
    }

    public int getRestriction() {
        return this.f10039g;
    }

    public List<TruckStep> getSteps() {
        return this.f10040h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f10033a);
        parcel.writeLong(this.f10034b);
        parcel.writeString(this.f10035c);
        parcel.writeFloat(this.f10036d);
        parcel.writeFloat(this.f10037e);
        parcel.writeInt(this.f10038f);
        parcel.writeInt(this.f10039g);
        parcel.writeTypedList(this.f10040h);
    }
}
