package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Path implements Parcelable {
    public static final Parcelable.Creator<Path> CREATOR = new Parcelable.Creator<Path>() { // from class: com.amap.api.services.route.Path.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Path[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Path createFromParcel(Parcel parcel) {
            return m7074a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static Path m7074a(Parcel parcel) {
            return new Path(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private float f9840a;

    /* JADX INFO: renamed from: b */
    private long f9841b;

    /* JADX INFO: renamed from: c */
    private List<LatLonPoint> f9842c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f9842c;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f9842c = list;
    }

    public float getDistance() {
        return this.f9840a;
    }

    public void setDistance(float f) {
        this.f9840a = f;
    }

    public long getDuration() {
        return this.f9841b;
    }

    public void setDuration(long j) {
        this.f9841b = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f9840a);
        parcel.writeLong(this.f9841b);
        parcel.writeTypedList(this.f9842c);
    }

    public Path(Parcel parcel) {
        this.f9842c = new ArrayList();
        this.f9840a = parcel.readFloat();
        this.f9841b = parcel.readLong();
        this.f9842c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
    }

    public Path() {
        this.f9842c = new ArrayList();
    }
}
