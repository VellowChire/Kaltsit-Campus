package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TimeInfosElement implements Parcelable {
    public static final Parcelable.Creator<TimeInfosElement> CREATOR = new Parcelable.Creator<TimeInfosElement>() { // from class: com.amap.api.services.route.TimeInfosElement.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TimeInfosElement[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TimeInfosElement createFromParcel(Parcel parcel) {
            return m7129a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static TimeInfosElement m7129a(Parcel parcel) {
            return new TimeInfosElement(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    int f10028a;

    /* JADX INFO: renamed from: b */
    float f10029b;

    /* JADX INFO: renamed from: c */
    float f10030c;

    /* JADX INFO: renamed from: d */
    int f10031d;

    /* JADX INFO: renamed from: e */
    private List<TMC> f10032e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getPathindex() {
        return this.f10028a;
    }

    public void setPathindex(int i) {
        this.f10028a = i;
    }

    public float getDuration() {
        return this.f10029b;
    }

    public void setDuration(float f) {
        this.f10029b = f;
    }

    public float getTolls() {
        return this.f10030c;
    }

    public void setTolls(float f) {
        this.f10030c = f;
    }

    public int getRestriction() {
        return this.f10031d;
    }

    public void setRestriction(int i) {
        this.f10031d = i;
    }

    public void setTMCs(List<TMC> list) {
        this.f10032e = list;
    }

    public List<TMC> getTMCs() {
        return this.f10032e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f10028a);
        parcel.writeFloat(this.f10029b);
        parcel.writeFloat(this.f10030c);
        parcel.writeInt(this.f10031d);
        parcel.writeTypedList(this.f10032e);
    }

    public TimeInfosElement(Parcel parcel) {
        this.f10032e = new ArrayList();
        this.f10028a = parcel.readInt();
        this.f10029b = parcel.readFloat();
        this.f10030c = parcel.readFloat();
        this.f10031d = parcel.readInt();
        this.f10032e = parcel.createTypedArrayList(TMC.CREATOR);
    }

    public TimeInfosElement() {
        this.f10032e = new ArrayList();
    }
}
