package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.poisearch.Business;
import com.amap.api.services.poisearch.IndoorDataV2;
import com.amap.api.services.poisearch.Photo;
import com.amap.api.services.poisearch.PoiNavi;
import com.amap.api.services.poisearch.SubPoiItemV2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PoiItemV2 implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new Parcelable.Creator<PoiItem>() { // from class: com.amap.api.services.core.PoiItemV2.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem createFromParcel(Parcel parcel) {
            return m7003a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem[] newArray(int i) {
            return m7004a(i);
        }

        /* JADX INFO: renamed from: a */
        private static PoiItem m7003a(Parcel parcel) {
            return new PoiItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static PoiItem[] m7004a(int i) {
            return new PoiItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9471a;

    /* JADX INFO: renamed from: b */
    private String f9472b;

    /* JADX INFO: renamed from: c */
    private String f9473c;

    /* JADX INFO: renamed from: d */
    private String f9474d;

    /* JADX INFO: renamed from: e */
    private final LatLonPoint f9475e;

    /* JADX INFO: renamed from: f */
    private final String f9476f;

    /* JADX INFO: renamed from: g */
    private final String f9477g;

    /* JADX INFO: renamed from: h */
    private String f9478h;

    /* JADX INFO: renamed from: i */
    private String f9479i;

    /* JADX INFO: renamed from: j */
    private String f9480j;

    /* JADX INFO: renamed from: k */
    private String f9481k;

    /* JADX INFO: renamed from: l */
    private String f9482l;

    /* JADX INFO: renamed from: m */
    private List<SubPoiItemV2> f9483m;

    /* JADX INFO: renamed from: n */
    private Business f9484n;

    /* JADX INFO: renamed from: o */
    private IndoorDataV2 f9485o;

    /* JADX INFO: renamed from: p */
    private PoiNavi f9486p;

    /* JADX INFO: renamed from: q */
    private List<Photo> f9487q;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PoiItemV2(String str, LatLonPoint latLonPoint, String str2, String str3) {
        this.f9474d = "";
        this.f9483m = new ArrayList();
        this.f9487q = new ArrayList();
        this.f9471a = str;
        this.f9475e = latLonPoint;
        this.f9476f = str2;
        this.f9477g = str3;
    }

    public String getAdName() {
        return this.f9481k;
    }

    public void setAdName(String str) {
        this.f9481k = str;
    }

    public String getCityName() {
        return this.f9480j;
    }

    public void setCityName(String str) {
        this.f9480j = str;
    }

    public String getProvinceName() {
        return this.f9479i;
    }

    public void setProvinceName(String str) {
        this.f9479i = str;
    }

    public String getTypeDes() {
        return this.f9474d;
    }

    public void setTypeDes(String str) {
        this.f9474d = str;
    }

    public String getAdCode() {
        return this.f9472b;
    }

    public void setAdCode(String str) {
        this.f9472b = str;
    }

    public String getPoiId() {
        return this.f9471a;
    }

    public String getTitle() {
        return this.f9476f;
    }

    public String getSnippet() {
        return this.f9477g;
    }

    public LatLonPoint getLatLonPoint() {
        return this.f9475e;
    }

    public String getCityCode() {
        return this.f9473c;
    }

    public void setCityCode(String str) {
        this.f9473c = str;
    }

    public void setProvinceCode(String str) {
        this.f9482l = str;
    }

    public String getProvinceCode() {
        return this.f9482l;
    }

    public String getTypeCode() {
        return this.f9478h;
    }

    public void setTypeCode(String str) {
        this.f9478h = str;
    }

    public void setSubPois(List<SubPoiItemV2> list) {
        this.f9483m = list;
    }

    public List<SubPoiItemV2> getSubPois() {
        return this.f9483m;
    }

    public void setBusiness(Business business) {
        this.f9484n = business;
    }

    public Business getBusiness() {
        return this.f9484n;
    }

    public void setIndoorData(IndoorDataV2 indoorDataV2) {
        this.f9485o = indoorDataV2;
    }

    public IndoorDataV2 getIndoorData() {
        return this.f9485o;
    }

    public void setPoiNavi(PoiNavi poiNavi) {
        this.f9486p = poiNavi;
    }

    public PoiNavi getPoiNavi() {
        return this.f9486p;
    }

    public List<Photo> getPhotos() {
        return this.f9487q;
    }

    public void setPhotos(List<Photo> list) {
        this.f9487q = list;
    }

    public PoiItemV2(Parcel parcel) {
        this.f9474d = "";
        this.f9483m = new ArrayList();
        this.f9487q = new ArrayList();
        this.f9471a = parcel.readString();
        this.f9472b = parcel.readString();
        this.f9474d = parcel.readString();
        this.f9475e = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9476f = parcel.readString();
        this.f9477g = parcel.readString();
        this.f9473c = parcel.readString();
        this.f9479i = parcel.readString();
        this.f9480j = parcel.readString();
        this.f9481k = parcel.readString();
        this.f9482l = parcel.readString();
        this.f9478h = parcel.readString();
        this.f9483m = parcel.readArrayList(SubPoiItemV2.class.getClassLoader());
        this.f9484n = (Business) parcel.readValue(Business.class.getClassLoader());
        this.f9485o = (IndoorDataV2) parcel.readValue(IndoorDataV2.class.getClassLoader());
        this.f9486p = (PoiNavi) parcel.readValue(PoiNavi.class.getClassLoader());
        this.f9487q = parcel.createTypedArrayList(Photo.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9471a);
        parcel.writeString(this.f9472b);
        parcel.writeString(this.f9474d);
        parcel.writeValue(this.f9475e);
        parcel.writeString(this.f9476f);
        parcel.writeString(this.f9477g);
        parcel.writeString(this.f9473c);
        parcel.writeString(this.f9479i);
        parcel.writeString(this.f9480j);
        parcel.writeString(this.f9481k);
        parcel.writeString(this.f9482l);
        parcel.writeString(this.f9478h);
        parcel.writeList(this.f9483m);
        parcel.writeValue(this.f9484n);
        parcel.writeValue(this.f9485o);
        parcel.writeValue(this.f9486p);
        parcel.writeTypedList(this.f9487q);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PoiItemV2 poiItemV2 = (PoiItemV2) obj;
        String str = this.f9471a;
        if (str == null) {
            if (poiItemV2.f9471a != null) {
                return false;
            }
        } else if (!str.equals(poiItemV2.f9471a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f9471a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public String toString() {
        return this.f9476f;
    }
}
