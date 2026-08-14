package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.poisearch.IndoorData;
import com.amap.api.services.poisearch.Photo;
import com.amap.api.services.poisearch.PoiItemExtension;
import com.amap.api.services.poisearch.SubPoiItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PoiItem implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new Parcelable.Creator<PoiItem>() { // from class: com.amap.api.services.core.PoiItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem createFromParcel(Parcel parcel) {
            return m7001a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem[] newArray(int i) {
            return m7002a(i);
        }

        /* JADX INFO: renamed from: a */
        private static PoiItem m7001a(Parcel parcel) {
            return new PoiItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static PoiItem[] m7002a(int i) {
            return new PoiItem[i];
        }
    };

    /* JADX INFO: renamed from: A */
    private String f9443A;

    /* JADX INFO: renamed from: B */
    private String f9444B;

    /* JADX INFO: renamed from: a */
    private String f9445a;

    /* JADX INFO: renamed from: b */
    private String f9446b;

    /* JADX INFO: renamed from: c */
    private String f9447c;

    /* JADX INFO: renamed from: d */
    private String f9448d;

    /* JADX INFO: renamed from: e */
    private String f9449e;

    /* JADX INFO: renamed from: f */
    private int f9450f;

    /* JADX INFO: renamed from: g */
    private final LatLonPoint f9451g;

    /* JADX INFO: renamed from: h */
    private final String f9452h;

    /* JADX INFO: renamed from: i */
    private final String f9453i;

    /* JADX INFO: renamed from: j */
    private LatLonPoint f9454j;

    /* JADX INFO: renamed from: k */
    private LatLonPoint f9455k;

    /* JADX INFO: renamed from: l */
    private String f9456l;

    /* JADX INFO: renamed from: m */
    private String f9457m;

    /* JADX INFO: renamed from: n */
    private String f9458n;

    /* JADX INFO: renamed from: o */
    private String f9459o;

    /* JADX INFO: renamed from: p */
    private String f9460p;

    /* JADX INFO: renamed from: q */
    private String f9461q;

    /* JADX INFO: renamed from: r */
    private String f9462r;

    /* JADX INFO: renamed from: s */
    private boolean f9463s;

    /* JADX INFO: renamed from: t */
    private IndoorData f9464t;

    /* JADX INFO: renamed from: u */
    private String f9465u;

    /* JADX INFO: renamed from: v */
    private String f9466v;

    /* JADX INFO: renamed from: w */
    private String f9467w;

    /* JADX INFO: renamed from: x */
    private List<SubPoiItem> f9468x;

    /* JADX INFO: renamed from: y */
    private List<Photo> f9469y;

    /* JADX INFO: renamed from: z */
    private PoiItemExtension f9470z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PoiItem(String str, LatLonPoint latLonPoint, String str2, String str3) {
        this.f9449e = "";
        this.f9450f = -1;
        this.f9468x = new ArrayList();
        this.f9469y = new ArrayList();
        this.f9445a = str;
        this.f9451g = latLonPoint;
        this.f9452h = str2;
        this.f9453i = str3;
    }

    public String getBusinessArea() {
        return this.f9466v;
    }

    public void setBusinessArea(String str) {
        this.f9466v = str;
    }

    public String getAdName() {
        return this.f9462r;
    }

    public void setAdName(String str) {
        this.f9462r = str;
    }

    public String getCityName() {
        return this.f9461q;
    }

    public void setCityName(String str) {
        this.f9461q = str;
    }

    public String getProvinceName() {
        return this.f9460p;
    }

    public void setProvinceName(String str) {
        this.f9460p = str;
    }

    public String getTypeDes() {
        return this.f9449e;
    }

    public void setTypeDes(String str) {
        this.f9449e = str;
    }

    public String getTel() {
        return this.f9446b;
    }

    public void setTel(String str) {
        this.f9446b = str;
    }

    public String getAdCode() {
        return this.f9447c;
    }

    public void setAdCode(String str) {
        this.f9447c = str;
    }

    public String getPoiId() {
        return this.f9445a;
    }

    public int getDistance() {
        return this.f9450f;
    }

    public void setDistance(int i) {
        this.f9450f = i;
    }

    public String getTitle() {
        return this.f9452h;
    }

    public String getSnippet() {
        return this.f9453i;
    }

    public LatLonPoint getLatLonPoint() {
        return this.f9451g;
    }

    public String getCityCode() {
        return this.f9448d;
    }

    public void setCityCode(String str) {
        this.f9448d = str;
    }

    public LatLonPoint getEnter() {
        return this.f9454j;
    }

    public void setEnter(LatLonPoint latLonPoint) {
        this.f9454j = latLonPoint;
    }

    public LatLonPoint getExit() {
        return this.f9455k;
    }

    public void setExit(LatLonPoint latLonPoint) {
        this.f9455k = latLonPoint;
    }

    public String getWebsite() {
        return this.f9456l;
    }

    public void setWebsite(String str) {
        this.f9456l = str;
    }

    public String getPostcode() {
        return this.f9457m;
    }

    public void setPostcode(String str) {
        this.f9457m = str;
    }

    public String getEmail() {
        return this.f9458n;
    }

    public void setEmail(String str) {
        this.f9458n = str;
    }

    public String getDirection() {
        return this.f9459o;
    }

    public void setDirection(String str) {
        this.f9459o = str;
    }

    public void setIndoorMap(boolean z) {
        this.f9463s = z;
    }

    public boolean isIndoorMap() {
        return this.f9463s;
    }

    public void setProvinceCode(String str) {
        this.f9465u = str;
    }

    public String getProvinceCode() {
        return this.f9465u;
    }

    public void setParkingType(String str) {
        this.f9467w = str;
    }

    public String getParkingType() {
        return this.f9467w;
    }

    public void setSubPois(List<SubPoiItem> list) {
        this.f9468x = list;
    }

    public List<SubPoiItem> getSubPois() {
        return this.f9468x;
    }

    public IndoorData getIndoorData() {
        return this.f9464t;
    }

    public void setIndoorDate(IndoorData indoorData) {
        this.f9464t = indoorData;
    }

    public List<Photo> getPhotos() {
        return this.f9469y;
    }

    public void setPhotos(List<Photo> list) {
        this.f9469y = list;
    }

    public PoiItemExtension getPoiExtension() {
        return this.f9470z;
    }

    public void setPoiExtension(PoiItemExtension poiItemExtension) {
        this.f9470z = poiItemExtension;
    }

    public String getTypeCode() {
        return this.f9443A;
    }

    public void setTypeCode(String str) {
        this.f9443A = str;
    }

    public String getShopID() {
        return this.f9444B;
    }

    public void setShopID(String str) {
        this.f9444B = str;
    }

    public PoiItem(Parcel parcel) {
        this.f9449e = "";
        this.f9450f = -1;
        this.f9468x = new ArrayList();
        this.f9469y = new ArrayList();
        this.f9445a = parcel.readString();
        this.f9447c = parcel.readString();
        this.f9446b = parcel.readString();
        this.f9449e = parcel.readString();
        this.f9450f = parcel.readInt();
        this.f9451g = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9452h = parcel.readString();
        this.f9453i = parcel.readString();
        this.f9448d = parcel.readString();
        this.f9454j = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9455k = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9456l = parcel.readString();
        this.f9457m = parcel.readString();
        this.f9458n = parcel.readString();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f9463s = zArr[0];
        this.f9459o = parcel.readString();
        this.f9460p = parcel.readString();
        this.f9461q = parcel.readString();
        this.f9462r = parcel.readString();
        this.f9465u = parcel.readString();
        this.f9466v = parcel.readString();
        this.f9467w = parcel.readString();
        this.f9468x = parcel.readArrayList(SubPoiItem.class.getClassLoader());
        this.f9464t = (IndoorData) parcel.readValue(IndoorData.class.getClassLoader());
        this.f9469y = parcel.createTypedArrayList(Photo.CREATOR);
        this.f9470z = (PoiItemExtension) parcel.readParcelable(PoiItemExtension.class.getClassLoader());
        this.f9443A = parcel.readString();
        this.f9444B = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9445a);
        parcel.writeString(this.f9447c);
        parcel.writeString(this.f9446b);
        parcel.writeString(this.f9449e);
        parcel.writeInt(this.f9450f);
        parcel.writeValue(this.f9451g);
        parcel.writeString(this.f9452h);
        parcel.writeString(this.f9453i);
        parcel.writeString(this.f9448d);
        parcel.writeValue(this.f9454j);
        parcel.writeValue(this.f9455k);
        parcel.writeString(this.f9456l);
        parcel.writeString(this.f9457m);
        parcel.writeString(this.f9458n);
        parcel.writeBooleanArray(new boolean[]{this.f9463s});
        parcel.writeString(this.f9459o);
        parcel.writeString(this.f9460p);
        parcel.writeString(this.f9461q);
        parcel.writeString(this.f9462r);
        parcel.writeString(this.f9465u);
        parcel.writeString(this.f9466v);
        parcel.writeString(this.f9467w);
        parcel.writeList(this.f9468x);
        parcel.writeValue(this.f9464t);
        parcel.writeTypedList(this.f9469y);
        parcel.writeParcelable(this.f9470z, i);
        parcel.writeString(this.f9443A);
        parcel.writeString(this.f9444B);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PoiItem poiItem = (PoiItem) obj;
        String str = this.f9445a;
        if (str == null) {
            if (poiItem.f9445a != null) {
                return false;
            }
        } else if (!str.equals(poiItem.f9445a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f9445a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public String toString() {
        return this.f9452h;
    }
}
