package com.amap.api.services.busline;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.p094s.C4249j;
import com.amap.api.services.core.LatLonPoint;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusLineItem implements Parcelable {
    public static final Parcelable.Creator<BusLineItem> CREATOR = new Parcelable.Creator<BusLineItem>() { // from class: com.amap.api.services.busline.BusLineItem.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusLineItem[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusLineItem createFromParcel(Parcel parcel) {
            return m6974a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static BusLineItem m6974a(Parcel parcel) {
            return new BusLineItem(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private float f9358a;

    /* JADX INFO: renamed from: b */
    private String f9359b;

    /* JADX INFO: renamed from: c */
    private String f9360c;

    /* JADX INFO: renamed from: d */
    private String f9361d;

    /* JADX INFO: renamed from: e */
    private List<LatLonPoint> f9362e;

    /* JADX INFO: renamed from: f */
    private List<LatLonPoint> f9363f;

    /* JADX INFO: renamed from: g */
    private String f9364g;

    /* JADX INFO: renamed from: h */
    private String f9365h;

    /* JADX INFO: renamed from: i */
    private String f9366i;

    /* JADX INFO: renamed from: j */
    private Date f9367j;

    /* JADX INFO: renamed from: k */
    private Date f9368k;

    /* JADX INFO: renamed from: l */
    private String f9369l;

    /* JADX INFO: renamed from: m */
    private float f9370m;

    /* JADX INFO: renamed from: n */
    private float f9371n;

    /* JADX INFO: renamed from: o */
    private List<BusStationItem> f9372o;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BusLineItem() {
        this.f9362e = new ArrayList();
        this.f9363f = new ArrayList();
        this.f9372o = new ArrayList();
    }

    public float getDistance() {
        return this.f9358a;
    }

    public void setDistance(float f) {
        this.f9358a = f;
    }

    public String getBusLineName() {
        return this.f9359b;
    }

    public void setBusLineName(String str) {
        this.f9359b = str;
    }

    public String getBusLineType() {
        return this.f9360c;
    }

    public void setBusLineType(String str) {
        this.f9360c = str;
    }

    public String getCityCode() {
        return this.f9361d;
    }

    public void setCityCode(String str) {
        this.f9361d = str;
    }

    public List<LatLonPoint> getDirectionsCoordinates() {
        return this.f9362e;
    }

    public void setDirectionsCoordinates(List<LatLonPoint> list) {
        this.f9362e = list;
    }

    public List<LatLonPoint> getBounds() {
        return this.f9363f;
    }

    public void setBounds(List<LatLonPoint> list) {
        this.f9363f = list;
    }

    public String getBusLineId() {
        return this.f9364g;
    }

    public void setBusLineId(String str) {
        this.f9364g = str;
    }

    public String getOriginatingStation() {
        return this.f9365h;
    }

    public void setOriginatingStation(String str) {
        this.f9365h = str;
    }

    public String getTerminalStation() {
        return this.f9366i;
    }

    public void setTerminalStation(String str) {
        this.f9366i = str;
    }

    public Date getFirstBusTime() {
        Date date = this.f9367j;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public void setFirstBusTime(Date date) {
        if (date == null) {
            this.f9367j = null;
        } else {
            this.f9367j = (Date) date.clone();
        }
    }

    public Date getLastBusTime() {
        Date date = this.f9368k;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public void setLastBusTime(Date date) {
        if (date == null) {
            this.f9368k = null;
        } else {
            this.f9368k = (Date) date.clone();
        }
    }

    public String getBusCompany() {
        return this.f9369l;
    }

    public void setBusCompany(String str) {
        this.f9369l = str;
    }

    public float getBasicPrice() {
        return this.f9370m;
    }

    public void setBasicPrice(float f) {
        this.f9370m = f;
    }

    public float getTotalPrice() {
        return this.f9371n;
    }

    public void setTotalPrice(float f) {
        this.f9371n = f;
    }

    public List<BusStationItem> getBusStations() {
        return this.f9372o;
    }

    public void setBusStations(List<BusStationItem> list) {
        this.f9372o = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BusLineItem busLineItem = (BusLineItem) obj;
        String str = this.f9364g;
        if (str == null) {
            if (busLineItem.f9364g != null) {
                return false;
            }
        } else if (!str.equals(busLineItem.f9364g)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f9364g;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public String toString() {
        return this.f9359b + TextNode.PADDING_TEXT + C4249j.m6614a(this.f9367j) + "-" + C4249j.m6614a(this.f9368k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f9358a);
        parcel.writeString(this.f9359b);
        parcel.writeString(this.f9360c);
        parcel.writeString(this.f9361d);
        parcel.writeList(this.f9362e);
        parcel.writeList(this.f9363f);
        parcel.writeString(this.f9364g);
        parcel.writeString(this.f9365h);
        parcel.writeString(this.f9366i);
        parcel.writeString(C4249j.m6614a(this.f9367j));
        parcel.writeString(C4249j.m6614a(this.f9368k));
        parcel.writeString(this.f9369l);
        parcel.writeFloat(this.f9370m);
        parcel.writeFloat(this.f9371n);
        parcel.writeList(this.f9372o);
    }

    public BusLineItem(Parcel parcel) {
        this.f9362e = new ArrayList();
        this.f9363f = new ArrayList();
        this.f9372o = new ArrayList();
        this.f9358a = parcel.readFloat();
        this.f9359b = parcel.readString();
        this.f9360c = parcel.readString();
        this.f9361d = parcel.readString();
        this.f9362e = parcel.readArrayList(LatLonPoint.class.getClassLoader());
        this.f9363f = parcel.readArrayList(LatLonPoint.class.getClassLoader());
        this.f9364g = parcel.readString();
        this.f9365h = parcel.readString();
        this.f9366i = parcel.readString();
        this.f9367j = C4249j.m6624e(parcel.readString());
        this.f9368k = C4249j.m6624e(parcel.readString());
        this.f9369l = parcel.readString();
        this.f9370m = parcel.readFloat();
        this.f9371n = parcel.readFloat();
        this.f9372o = parcel.readArrayList(BusStationItem.class.getClassLoader());
    }
}
