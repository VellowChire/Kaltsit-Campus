package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.busline.BusLineItem;
import com.amap.api.services.busline.BusStationItem;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RouteBusLineItem extends BusLineItem implements Parcelable {
    public static final Parcelable.Creator<RouteBusLineItem> CREATOR = new Parcelable.Creator<RouteBusLineItem>() { // from class: com.amap.api.services.route.RouteBusLineItem.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RouteBusLineItem[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteBusLineItem createFromParcel(Parcel parcel) {
            return m7088a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static RouteBusLineItem m7088a(Parcel parcel) {
            return new RouteBusLineItem(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private BusStationItem f9869a;

    /* JADX INFO: renamed from: b */
    private BusStationItem f9870b;

    /* JADX INFO: renamed from: c */
    private List<LatLonPoint> f9871c;

    /* JADX INFO: renamed from: d */
    private int f9872d;

    /* JADX INFO: renamed from: e */
    private List<BusStationItem> f9873e;

    /* JADX INFO: renamed from: f */
    private float f9874f;

    @Override // com.amap.api.services.busline.BusLineItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BusStationItem getDepartureBusStation() {
        return this.f9869a;
    }

    public void setDepartureBusStation(BusStationItem busStationItem) {
        this.f9869a = busStationItem;
    }

    public BusStationItem getArrivalBusStation() {
        return this.f9870b;
    }

    public void setArrivalBusStation(BusStationItem busStationItem) {
        this.f9870b = busStationItem;
    }

    public List<LatLonPoint> getPolyline() {
        return this.f9871c;
    }

    public void setPolyline(List<LatLonPoint> list) {
        this.f9871c = list;
    }

    public int getPassStationNum() {
        return this.f9872d;
    }

    public void setPassStationNum(int i) {
        this.f9872d = i;
    }

    public List<BusStationItem> getPassStations() {
        return this.f9873e;
    }

    public void setPassStations(List<BusStationItem> list) {
        this.f9873e = list;
    }

    public float getDuration() {
        return this.f9874f;
    }

    public void setDuration(float f) {
        this.f9874f = f;
    }

    @Override // com.amap.api.services.busline.BusLineItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.f9869a, i);
        parcel.writeParcelable(this.f9870b, i);
        parcel.writeTypedList(this.f9871c);
        parcel.writeInt(this.f9872d);
        parcel.writeTypedList(this.f9873e);
        parcel.writeFloat(this.f9874f);
    }

    public RouteBusLineItem(Parcel parcel) {
        super(parcel);
        this.f9871c = new ArrayList();
        this.f9873e = new ArrayList();
        this.f9869a = (BusStationItem) parcel.readParcelable(BusStationItem.class.getClassLoader());
        this.f9870b = (BusStationItem) parcel.readParcelable(BusStationItem.class.getClassLoader());
        this.f9871c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f9872d = parcel.readInt();
        this.f9873e = parcel.createTypedArrayList(BusStationItem.CREATOR);
        this.f9874f = parcel.readFloat();
    }

    public RouteBusLineItem() {
        this.f9871c = new ArrayList();
        this.f9873e = new ArrayList();
    }

    @Override // com.amap.api.services.busline.BusLineItem
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        BusStationItem busStationItem = this.f9870b;
        int iHashCode2 = (iHashCode + (busStationItem == null ? 0 : busStationItem.hashCode())) * 31;
        BusStationItem busStationItem2 = this.f9869a;
        return iHashCode2 + (busStationItem2 != null ? busStationItem2.hashCode() : 0);
    }

    @Override // com.amap.api.services.busline.BusLineItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        RouteBusLineItem routeBusLineItem = (RouteBusLineItem) obj;
        BusStationItem busStationItem = this.f9870b;
        if (busStationItem == null) {
            if (routeBusLineItem.f9870b != null) {
                return false;
            }
        } else if (!busStationItem.equals(routeBusLineItem.f9870b)) {
            return false;
        }
        BusStationItem busStationItem2 = this.f9869a;
        if (busStationItem2 == null) {
            if (routeBusLineItem.f9869a != null) {
                return false;
            }
        } else if (!busStationItem2.equals(routeBusLineItem.f9869a)) {
            return false;
        }
        return true;
    }
}
