package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TaxiItemV2 implements Parcelable {
    public static final Parcelable.Creator<TaxiItemV2> CREATOR = new Parcelable.Creator<TaxiItemV2>() { // from class: com.amap.api.services.route.TaxiItemV2.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TaxiItemV2 createFromParcel(Parcel parcel) {
            return m7126a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TaxiItemV2[] newArray(int i) {
            return m7127a(i);
        }

        /* JADX INFO: renamed from: a */
        private static TaxiItemV2 m7126a(Parcel parcel) {
            return new TaxiItemV2(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static TaxiItemV2[] m7127a(int i) {
            return new TaxiItemV2[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private LatLonPoint f10018a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f10019b;

    /* JADX INFO: renamed from: c */
    private float f10020c;

    /* JADX INFO: renamed from: d */
    private float f10021d;

    /* JADX INFO: renamed from: e */
    private String f10022e;

    /* JADX INFO: renamed from: f */
    private String f10023f;

    /* JADX INFO: renamed from: g */
    private float f10024g;

    /* JADX INFO: renamed from: h */
    private List<LatLonPoint> f10025h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TaxiItemV2() {
        this.f10025h = new ArrayList();
    }

    public LatLonPoint getOrigin() {
        return this.f10018a;
    }

    public LatLonPoint getDestination() {
        return this.f10019b;
    }

    public float getDistance() {
        return this.f10020c;
    }

    public float getDuration() {
        return this.f10021d;
    }

    public String getmSname() {
        return this.f10022e;
    }

    public String getmTname() {
        return this.f10023f;
    }

    public void setOrigin(LatLonPoint latLonPoint) {
        this.f10018a = latLonPoint;
    }

    public void setDestination(LatLonPoint latLonPoint) {
        this.f10019b = latLonPoint;
    }

    public void setDistance(float f) {
        this.f10020c = f;
    }

    public void setDuration(float f) {
        this.f10021d = f;
    }

    public void setSname(String str) {
        this.f10022e = str;
    }

    public void setTname(String str) {
        this.f10023f = str;
    }

    public float getPrice() {
        return this.f10024g;
    }

    public void setPrice(float f) {
        this.f10024g = f;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f10025h;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f10025h = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f10018a, i);
        parcel.writeParcelable(this.f10019b, i);
        parcel.writeFloat(this.f10020c);
        parcel.writeFloat(this.f10021d);
        parcel.writeString(this.f10022e);
        parcel.writeString(this.f10023f);
        parcel.writeFloat(this.f10024g);
        parcel.writeTypedList(this.f10025h);
    }

    public TaxiItemV2(Parcel parcel) {
        this.f10025h = new ArrayList();
        this.f10018a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f10019b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f10020c = parcel.readFloat();
        this.f10021d = parcel.readFloat();
        this.f10022e = parcel.readString();
        this.f10023f = parcel.readString();
        this.f10024g = parcel.readFloat();
        this.f10025h = parcel.createTypedArrayList(LatLonPoint.CREATOR);
    }
}
