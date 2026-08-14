package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class RailwaySpace implements Parcelable {
    public static final Parcelable.Creator<RailwaySpace> CREATOR = new Parcelable.Creator<RailwaySpace>() { // from class: com.amap.api.services.route.RailwaySpace.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RailwaySpace createFromParcel(Parcel parcel) {
            return m7077a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RailwaySpace[] newArray(int i) {
            return m7078a(i);
        }

        /* JADX INFO: renamed from: a */
        private static RailwaySpace m7077a(Parcel parcel) {
            return new RailwaySpace(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RailwaySpace[] m7078a(int i) {
            return new RailwaySpace[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9845a;

    /* JADX INFO: renamed from: b */
    private float f9846b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RailwaySpace(String str, float f) {
        this.f9845a = str;
        this.f9846b = f;
    }

    public String getCode() {
        return this.f9845a;
    }

    public float getCost() {
        return this.f9846b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9845a);
        parcel.writeFloat(this.f9846b);
    }

    public RailwaySpace(Parcel parcel) {
        this.f9845a = parcel.readString();
        this.f9846b = parcel.readFloat();
    }
}
