package com.amap.api.fence;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import com.autonavi.aps.amapapi.utils.C5635i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GeoFence implements Parcelable {
    public static final int ADDGEOFENCE_SUCCESS = 0;
    public static final String BUNDLE_KEY_CUSTOMID = "customId";
    public static final String BUNDLE_KEY_FENCE = "fence";
    public static final String BUNDLE_KEY_FENCEID = "fenceid";
    public static final String BUNDLE_KEY_FENCESTATUS = "event";
    public static final String BUNDLE_KEY_LOCERRORCODE = "location_errorcode";
    public static final Parcelable.Creator<GeoFence> CREATOR = new Parcelable.Creator<GeoFence>() { // from class: com.amap.api.fence.GeoFence.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ GeoFence createFromParcel(Parcel parcel) {
            return m6777a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ GeoFence[] newArray(int i) {
            return m6778a(i);
        }

        /* JADX INFO: renamed from: a */
        private static GeoFence m6777a(Parcel parcel) {
            return new GeoFence(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static GeoFence[] m6778a(int i) {
            return new GeoFence[i];
        }
    };
    public static final int ERROR_CODE_EXISTS = 17;
    public static final int ERROR_CODE_FAILURE_AUTH = 7;
    public static final int ERROR_CODE_FAILURE_CONNECTION = 4;
    public static final int ERROR_CODE_FAILURE_PARSER = 5;
    public static final int ERROR_CODE_INVALID_PARAMETER = 1;
    public static final int ERROR_CODE_UNKNOWN = 8;
    public static final int ERROR_NO_VALIDFENCE = 16;
    public static final int STATUS_IN = 1;
    public static final int STATUS_LOCFAIL = 4;
    public static final int STATUS_OUT = 2;
    public static final int STATUS_STAYED = 3;
    public static final int STATUS_UNKNOWN = 0;
    public static final int TYPE_AMAPPOI = 2;
    public static final int TYPE_DISTRICT = 3;
    public static final int TYPE_POLYGON = 1;
    public static final int TYPE_ROUND = 0;

    /* JADX INFO: renamed from: a */
    private String f9033a;

    /* JADX INFO: renamed from: b */
    private String f9034b;

    /* JADX INFO: renamed from: c */
    private String f9035c;

    /* JADX INFO: renamed from: d */
    private PendingIntent f9036d;

    /* JADX INFO: renamed from: e */
    private int f9037e;

    /* JADX INFO: renamed from: f */
    private PoiItem f9038f;

    /* JADX INFO: renamed from: g */
    private List<DistrictItem> f9039g;

    /* JADX INFO: renamed from: h */
    private List<List<DPoint>> f9040h;

    /* JADX INFO: renamed from: i */
    private float f9041i;

    /* JADX INFO: renamed from: j */
    private long f9042j;

    /* JADX INFO: renamed from: k */
    private int f9043k;

    /* JADX INFO: renamed from: l */
    private float f9044l;

    /* JADX INFO: renamed from: m */
    private float f9045m;

    /* JADX INFO: renamed from: n */
    private DPoint f9046n;

    /* JADX INFO: renamed from: o */
    private int f9047o;

    /* JADX INFO: renamed from: p */
    private long f9048p;

    /* JADX INFO: renamed from: q */
    private boolean f9049q;

    /* JADX INFO: renamed from: r */
    private AMapLocation f9050r;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GeoFence() {
        this.f9036d = null;
        this.f9037e = 0;
        this.f9038f = null;
        this.f9039g = null;
        this.f9041i = 0.0f;
        this.f9042j = -1L;
        this.f9043k = 1;
        this.f9044l = 0.0f;
        this.f9045m = 0.0f;
        this.f9046n = null;
        this.f9047o = 0;
        this.f9048p = -1L;
        this.f9049q = true;
        this.f9050r = null;
    }

    public String getFenceId() {
        return this.f9033a;
    }

    public void setFenceId(String str) {
        this.f9033a = str;
    }

    public String getCustomId() {
        return this.f9034b;
    }

    public void setCustomId(String str) {
        this.f9034b = str;
    }

    public String getPendingIntentAction() {
        return this.f9035c;
    }

    public void setPendingIntentAction(String str) {
        this.f9035c = str;
    }

    public PendingIntent getPendingIntent() {
        return this.f9036d;
    }

    public void setPendingIntent(PendingIntent pendingIntent) {
        this.f9036d = pendingIntent;
    }

    public int getType() {
        return this.f9037e;
    }

    public void setType(int i) {
        this.f9037e = i;
    }

    public PoiItem getPoiItem() {
        return this.f9038f;
    }

    public void setPoiItem(PoiItem poiItem) {
        this.f9038f = poiItem;
    }

    public List<DistrictItem> getDistrictItemList() {
        return this.f9039g;
    }

    public void setDistrictItemList(List<DistrictItem> list) {
        this.f9039g = list;
    }

    public List<List<DPoint>> getPointList() {
        return this.f9040h;
    }

    public void setPointList(List<List<DPoint>> list) {
        this.f9040h = list;
    }

    public float getRadius() {
        return this.f9041i;
    }

    public void setRadius(float f) {
        this.f9041i = f;
    }

    public long getExpiration() {
        return this.f9042j;
    }

    public void setExpiration(long j) {
        if (j < 0) {
            this.f9042j = -1L;
        } else {
            this.f9042j = j + C5635i.m17762b();
        }
    }

    public int getActivatesAction() {
        return this.f9043k;
    }

    public void setActivatesAction(int i) {
        this.f9043k = i;
    }

    public int getStatus() {
        return this.f9047o;
    }

    public void setStatus(int i) {
        this.f9047o = i;
    }

    public long getEnterTime() {
        return this.f9048p;
    }

    public void setEnterTime(long j) {
        this.f9048p = j;
    }

    public DPoint getCenter() {
        return this.f9046n;
    }

    public void setCenter(DPoint dPoint) {
        this.f9046n = dPoint;
    }

    public float getMinDis2Center() {
        return this.f9044l;
    }

    public void setMinDis2Center(float f) {
        this.f9044l = f;
    }

    public float getMaxDis2Center() {
        return this.f9045m;
    }

    public void setMaxDis2Center(float f) {
        this.f9045m = f;
    }

    public boolean isAble() {
        return this.f9049q;
    }

    public void setAble(boolean z) {
        this.f9049q = z;
    }

    public void setCurrentLocation(AMapLocation aMapLocation) {
        this.f9050r = aMapLocation.m86938clone();
    }

    public AMapLocation getCurrentLocation() {
        return this.f9050r;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeoFence)) {
            return false;
        }
        GeoFence geoFence = (GeoFence) obj;
        if (TextUtils.isEmpty(this.f9034b)) {
            if (!TextUtils.isEmpty(geoFence.f9034b)) {
                return false;
            }
        } else if (!this.f9034b.equals(geoFence.f9034b)) {
            return false;
        }
        DPoint dPoint = this.f9046n;
        if (dPoint == null) {
            if (geoFence.f9046n != null) {
                return false;
            }
        } else if (!dPoint.equals(geoFence.f9046n)) {
            return false;
        }
        if (this.f9041i != geoFence.f9041i) {
            return false;
        }
        List<List<DPoint>> list = this.f9040h;
        return list == null ? geoFence.f9040h == null : list.equals(geoFence.f9040h);
    }

    public int hashCode() {
        return this.f9034b.hashCode() + this.f9040h.hashCode() + this.f9046n.hashCode() + ((int) (this.f9041i * 100.0f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9033a);
        parcel.writeString(this.f9034b);
        parcel.writeString(this.f9035c);
        parcel.writeParcelable(this.f9036d, i);
        parcel.writeInt(this.f9037e);
        parcel.writeParcelable(this.f9038f, i);
        parcel.writeTypedList(this.f9039g);
        parcel.writeFloat(this.f9041i);
        parcel.writeLong(this.f9042j);
        parcel.writeInt(this.f9043k);
        parcel.writeFloat(this.f9044l);
        parcel.writeFloat(this.f9045m);
        parcel.writeParcelable(this.f9046n, i);
        parcel.writeInt(this.f9047o);
        parcel.writeLong(this.f9048p);
        List<List<DPoint>> list = this.f9040h;
        if (list != null && !list.isEmpty()) {
            parcel.writeInt(this.f9040h.size());
            Iterator<List<DPoint>> it = this.f9040h.iterator();
            while (it.hasNext()) {
                parcel.writeTypedList(it.next());
            }
        }
        parcel.writeByte(this.f9049q ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f9050r, i);
    }

    public GeoFence(Parcel parcel) {
        this.f9036d = null;
        this.f9037e = 0;
        this.f9038f = null;
        this.f9039g = null;
        this.f9041i = 0.0f;
        this.f9042j = -1L;
        this.f9043k = 1;
        this.f9044l = 0.0f;
        this.f9045m = 0.0f;
        this.f9046n = null;
        this.f9047o = 0;
        this.f9048p = -1L;
        this.f9049q = true;
        this.f9050r = null;
        this.f9033a = parcel.readString();
        this.f9034b = parcel.readString();
        this.f9035c = parcel.readString();
        this.f9036d = (PendingIntent) parcel.readParcelable(PendingIntent.class.getClassLoader());
        this.f9037e = parcel.readInt();
        this.f9038f = (PoiItem) parcel.readParcelable(PoiItem.class.getClassLoader());
        this.f9039g = parcel.createTypedArrayList(DistrictItem.CREATOR);
        this.f9041i = parcel.readFloat();
        this.f9042j = parcel.readLong();
        this.f9043k = parcel.readInt();
        this.f9044l = parcel.readFloat();
        this.f9045m = parcel.readFloat();
        this.f9046n = (DPoint) parcel.readParcelable(DPoint.class.getClassLoader());
        this.f9047o = parcel.readInt();
        this.f9048p = parcel.readLong();
        int i = parcel.readInt();
        if (i != 0) {
            this.f9040h = new ArrayList();
            for (int i2 = 0; i2 < i; i2++) {
                this.f9040h.add(parcel.createTypedArrayList(DPoint.CREATOR));
            }
        }
        this.f9049q = parcel.readByte() != 0;
        this.f9050r = (AMapLocation) parcel.readParcelable(AMapLocation.class.getClassLoader());
    }
}
