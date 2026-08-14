package com.amap.api.services.road;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class Crossroad extends Road implements Parcelable {
    public static final Parcelable.Creator<Crossroad> CREATOR = new Parcelable.Creator<Crossroad>() { // from class: com.amap.api.services.road.Crossroad.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Crossroad[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Crossroad createFromParcel(Parcel parcel) {
            return m7044a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static Crossroad m7044a(Parcel parcel) {
            return new Crossroad(parcel, (byte) 0);
        }
    };

    /* JADX INFO: renamed from: a */
    private float f9706a;

    /* JADX INFO: renamed from: b */
    private String f9707b;

    /* JADX INFO: renamed from: c */
    private String f9708c;

    /* JADX INFO: renamed from: d */
    private String f9709d;

    /* JADX INFO: renamed from: e */
    private String f9710e;

    /* JADX INFO: renamed from: f */
    private String f9711f;

    @Override // com.amap.api.services.road.Road, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public /* synthetic */ Crossroad(Parcel parcel, byte b) {
        this(parcel);
    }

    public Crossroad() {
    }

    public final float getDistance() {
        return this.f9706a;
    }

    public final void setDistance(float f) {
        this.f9706a = f;
    }

    public final String getDirection() {
        return this.f9707b;
    }

    public final void setDirection(String str) {
        this.f9707b = str;
    }

    public final String getFirstRoadId() {
        return this.f9708c;
    }

    public final void setFirstRoadId(String str) {
        this.f9708c = str;
    }

    public final String getFirstRoadName() {
        return this.f9709d;
    }

    public final void setFirstRoadName(String str) {
        this.f9709d = str;
    }

    public final String getSecondRoadId() {
        return this.f9710e;
    }

    public final void setSecondRoadId(String str) {
        this.f9710e = str;
    }

    public final String getSecondRoadName() {
        return this.f9711f;
    }

    public final void setSecondRoadName(String str) {
        this.f9711f = str;
    }

    @Override // com.amap.api.services.road.Road, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f9706a);
        parcel.writeString(this.f9707b);
        parcel.writeString(this.f9708c);
        parcel.writeString(this.f9709d);
        parcel.writeString(this.f9710e);
        parcel.writeString(this.f9711f);
    }

    private Crossroad(Parcel parcel) {
        super(parcel);
        this.f9706a = parcel.readFloat();
        this.f9707b = parcel.readString();
        this.f9708c = parcel.readString();
        this.f9709d = parcel.readString();
        this.f9710e = parcel.readString();
        this.f9711f = parcel.readString();
    }
}
