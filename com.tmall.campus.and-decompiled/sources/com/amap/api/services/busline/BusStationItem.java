package com.amap.api.services.busline;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusStationItem implements Parcelable {
    public static final Parcelable.Creator<BusStationItem> CREATOR = new Parcelable.Creator<BusStationItem>() { // from class: com.amap.api.services.busline.BusStationItem.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusStationItem[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusStationItem createFromParcel(Parcel parcel) {
            return m6977a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static BusStationItem m6977a(Parcel parcel) {
            return new BusStationItem(parcel, (byte) 0);
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9386a;

    /* JADX INFO: renamed from: b */
    private String f9387b;

    /* JADX INFO: renamed from: c */
    private LatLonPoint f9388c;

    /* JADX INFO: renamed from: d */
    private String f9389d;

    /* JADX INFO: renamed from: e */
    private String f9390e;

    /* JADX INFO: renamed from: f */
    private List<BusLineItem> f9391f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public /* synthetic */ BusStationItem(Parcel parcel, byte b) {
        this(parcel);
    }

    public BusStationItem() {
        this.f9391f = new ArrayList();
    }

    public String getBusStationId() {
        return this.f9386a;
    }

    public void setBusStationId(String str) {
        this.f9386a = str;
    }

    public String getBusStationName() {
        return this.f9387b;
    }

    public void setBusStationName(String str) {
        this.f9387b = str;
    }

    public LatLonPoint getLatLonPoint() {
        return this.f9388c;
    }

    public void setLatLonPoint(LatLonPoint latLonPoint) {
        this.f9388c = latLonPoint;
    }

    public String getCityCode() {
        return this.f9389d;
    }

    public void setCityCode(String str) {
        this.f9389d = str;
    }

    public String getAdCode() {
        return this.f9390e;
    }

    public void setAdCode(String str) {
        this.f9390e = str;
    }

    public List<BusLineItem> getBusLineItems() {
        return this.f9391f;
    }

    public void setBusLineItems(List<BusLineItem> list) {
        this.f9391f = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BusStationItem busStationItem = (BusStationItem) obj;
        String str = this.f9386a;
        if (str == null) {
            if (busStationItem.f9386a != null) {
                return false;
            }
        } else if (!str.equals(busStationItem.f9386a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f9386a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public String toString() {
        return "BusStationName: " + this.f9387b + " LatLonPoint: " + this.f9388c.toString() + " BusLines: " + m6976a(this.f9391f) + " CityCode: " + this.f9389d + " AdCode: " + this.f9390e;
    }

    /* JADX INFO: renamed from: a */
    private static String m6976a(List<BusLineItem> list) {
        StringBuffer stringBuffer = new StringBuffer();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                stringBuffer.append(list.get(i).getBusLineName());
                if (i < list.size() - 1) {
                    stringBuffer.append("|");
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9387b);
        parcel.writeString(this.f9386a);
        parcel.writeValue(this.f9388c);
        parcel.writeString(this.f9389d);
        parcel.writeString(this.f9390e);
        parcel.writeList(this.f9391f);
    }

    private BusStationItem(Parcel parcel) {
        this.f9391f = new ArrayList();
        this.f9387b = parcel.readString();
        this.f9386a = parcel.readString();
        this.f9388c = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f9389d = parcel.readString();
        this.f9390e = parcel.readString();
        this.f9391f = parcel.readArrayList(BusLineItem.class.getClassLoader());
    }
}
