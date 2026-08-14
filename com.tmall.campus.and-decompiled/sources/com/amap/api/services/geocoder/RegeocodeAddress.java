package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.road.Crossroad;
import com.amap.api.services.road.Road;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class RegeocodeAddress implements Parcelable {
    public static final Parcelable.Creator<RegeocodeAddress> CREATOR = new Parcelable.Creator<RegeocodeAddress>() { // from class: com.amap.api.services.geocoder.RegeocodeAddress.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RegeocodeAddress[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RegeocodeAddress createFromParcel(Parcel parcel) {
            return m7016a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RegeocodeAddress m7016a(Parcel parcel) {
            return new RegeocodeAddress(parcel, (byte) 0);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9543a;

    /* JADX INFO: renamed from: b */
    private String f9544b;

    /* JADX INFO: renamed from: c */
    private String f9545c;

    /* JADX INFO: renamed from: d */
    private String f9546d;

    /* JADX INFO: renamed from: e */
    private String f9547e;

    /* JADX INFO: renamed from: f */
    private String f9548f;

    /* JADX INFO: renamed from: g */
    private String f9549g;

    /* JADX INFO: renamed from: h */
    private StreetNumber f9550h;

    /* JADX INFO: renamed from: i */
    private String f9551i;

    /* JADX INFO: renamed from: j */
    private String f9552j;

    /* JADX INFO: renamed from: k */
    private String f9553k;

    /* JADX INFO: renamed from: l */
    private List<RegeocodeRoad> f9554l;

    /* JADX INFO: renamed from: m */
    private List<Crossroad> f9555m;

    /* JADX INFO: renamed from: n */
    private List<PoiItem> f9556n;

    /* JADX INFO: renamed from: o */
    private List<BusinessArea> f9557o;

    /* JADX INFO: renamed from: p */
    private List<AoiItem> f9558p;

    /* JADX INFO: renamed from: q */
    private String f9559q;

    /* JADX INFO: renamed from: r */
    private String f9560r;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public /* synthetic */ RegeocodeAddress(Parcel parcel, byte b) {
        this(parcel);
    }

    public RegeocodeAddress() {
        this.f9554l = new ArrayList();
        this.f9555m = new ArrayList();
        this.f9556n = new ArrayList();
        this.f9557o = new ArrayList();
        this.f9558p = new ArrayList();
    }

    public final String getFormatAddress() {
        return this.f9543a;
    }

    public final void setFormatAddress(String str) {
        this.f9543a = str;
    }

    public final String getProvince() {
        return this.f9544b;
    }

    public final void setProvince(String str) {
        this.f9544b = str;
    }

    public final String getCity() {
        return this.f9545c;
    }

    public final void setCity(String str) {
        this.f9545c = str;
    }

    public final String getCityCode() {
        return this.f9551i;
    }

    public final void setCityCode(String str) {
        this.f9551i = str;
    }

    public final String getAdCode() {
        return this.f9552j;
    }

    public final void setAdCode(String str) {
        this.f9552j = str;
    }

    public final String getDistrict() {
        return this.f9546d;
    }

    public final void setDistrict(String str) {
        this.f9546d = str;
    }

    public final String getTownship() {
        return this.f9547e;
    }

    public final void setTownship(String str) {
        this.f9547e = str;
    }

    public final String getNeighborhood() {
        return this.f9548f;
    }

    public final void setNeighborhood(String str) {
        this.f9548f = str;
    }

    public final String getBuilding() {
        return this.f9549g;
    }

    public final void setBuilding(String str) {
        this.f9549g = str;
    }

    public final StreetNumber getStreetNumber() {
        return this.f9550h;
    }

    public final void setStreetNumber(StreetNumber streetNumber) {
        this.f9550h = streetNumber;
    }

    public final List<RegeocodeRoad> getRoads() {
        return this.f9554l;
    }

    public final void setRoads(List<RegeocodeRoad> list) {
        this.f9554l = list;
    }

    public final List<PoiItem> getPois() {
        return this.f9556n;
    }

    public final void setPois(List<PoiItem> list) {
        this.f9556n = list;
    }

    public final List<Crossroad> getCrossroads() {
        return this.f9555m;
    }

    public final void setCrossroads(List<Crossroad> list) {
        this.f9555m = list;
    }

    public final List<BusinessArea> getBusinessAreas() {
        return this.f9557o;
    }

    public final void setBusinessAreas(List<BusinessArea> list) {
        this.f9557o = list;
    }

    public final List<AoiItem> getAois() {
        return this.f9558p;
    }

    public final void setAois(List<AoiItem> list) {
        this.f9558p = list;
    }

    public final String getTowncode() {
        return this.f9553k;
    }

    public final void setTowncode(String str) {
        this.f9553k = str;
    }

    public final void setCountry(String str) {
        this.f9559q = str;
    }

    public final String getCountry() {
        return this.f9559q;
    }

    public final String getCountryCode() {
        return this.f9560r;
    }

    public final void setCountryCode(String str) {
        this.f9560r = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9543a);
        parcel.writeString(this.f9544b);
        parcel.writeString(this.f9545c);
        parcel.writeString(this.f9546d);
        parcel.writeString(this.f9547e);
        parcel.writeString(this.f9548f);
        parcel.writeString(this.f9549g);
        parcel.writeValue(this.f9550h);
        parcel.writeList(this.f9554l);
        parcel.writeList(this.f9555m);
        parcel.writeList(this.f9556n);
        parcel.writeString(this.f9551i);
        parcel.writeString(this.f9552j);
        parcel.writeList(this.f9557o);
        parcel.writeList(this.f9558p);
        parcel.writeString(this.f9553k);
        parcel.writeString(this.f9559q);
        parcel.writeString(this.f9560r);
    }

    private RegeocodeAddress(Parcel parcel) {
        this.f9554l = new ArrayList();
        this.f9555m = new ArrayList();
        this.f9556n = new ArrayList();
        this.f9557o = new ArrayList();
        this.f9558p = new ArrayList();
        this.f9543a = parcel.readString();
        this.f9544b = parcel.readString();
        this.f9545c = parcel.readString();
        this.f9546d = parcel.readString();
        this.f9547e = parcel.readString();
        this.f9548f = parcel.readString();
        this.f9549g = parcel.readString();
        this.f9550h = (StreetNumber) parcel.readValue(StreetNumber.class.getClassLoader());
        this.f9554l = parcel.readArrayList(Road.class.getClassLoader());
        this.f9555m = parcel.readArrayList(Crossroad.class.getClassLoader());
        this.f9556n = parcel.readArrayList(PoiItem.class.getClassLoader());
        this.f9551i = parcel.readString();
        this.f9552j = parcel.readString();
        this.f9557o = parcel.readArrayList(BusinessArea.class.getClassLoader());
        this.f9558p = parcel.readArrayList(AoiItem.class.getClassLoader());
        this.f9553k = parcel.readString();
        this.f9559q = parcel.readString();
        this.f9560r = parcel.readString();
    }
}
