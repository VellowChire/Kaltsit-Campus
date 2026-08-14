package com.amap.api.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.autonavi.aps.amapapi.utils.C5628b;

/* JADX INFO: loaded from: classes2.dex */
public class AMapLocationClientOption implements Parcelable, Cloneable {

    /* JADX INFO: renamed from: d */
    private static int f9102d = 0;

    /* JADX INFO: renamed from: e */
    private static int f9103e = 1;

    /* JADX INFO: renamed from: f */
    private static int f9104f = 2;

    /* JADX INFO: renamed from: g */
    private static int f9105g = 4;

    /* JADX INFO: renamed from: A */
    private boolean f9107A;

    /* JADX INFO: renamed from: B */
    private int f9108B;

    /* JADX INFO: renamed from: C */
    private int f9109C;

    /* JADX INFO: renamed from: D */
    private float f9110D;

    /* JADX INFO: renamed from: E */
    private AMapLocationPurpose f9111E;

    /* JADX INFO: renamed from: b */
    boolean f9112b;

    /* JADX INFO: renamed from: c */
    String f9113c;

    /* JADX INFO: renamed from: h */
    private long f9114h;

    /* JADX INFO: renamed from: i */
    private long f9115i;

    /* JADX INFO: renamed from: j */
    private boolean f9116j;

    /* JADX INFO: renamed from: k */
    private boolean f9117k;

    /* JADX INFO: renamed from: l */
    private boolean f9118l;

    /* JADX INFO: renamed from: m */
    private boolean f9119m;

    /* JADX INFO: renamed from: n */
    private boolean f9120n;

    /* JADX INFO: renamed from: o */
    private AMapLocationMode f9121o;

    /* JADX INFO: renamed from: q */
    private boolean f9122q;

    /* JADX INFO: renamed from: r */
    private boolean f9123r;

    /* JADX INFO: renamed from: s */
    private boolean f9124s;

    /* JADX INFO: renamed from: t */
    private boolean f9125t;

    /* JADX INFO: renamed from: u */
    private boolean f9126u;

    /* JADX INFO: renamed from: v */
    private boolean f9127v;

    /* JADX INFO: renamed from: w */
    private boolean f9128w;

    /* JADX INFO: renamed from: x */
    private long f9129x;

    /* JADX INFO: renamed from: y */
    private long f9130y;

    /* JADX INFO: renamed from: z */
    private GeoLanguage f9131z;

    /* JADX INFO: renamed from: p */
    private static AMapLocationProtocol f9106p = AMapLocationProtocol.HTTP;

    /* JADX INFO: renamed from: a */
    static String f9101a = "";
    public static final Parcelable.Creator<AMapLocationClientOption> CREATOR = new Parcelable.Creator<AMapLocationClientOption>() { // from class: com.amap.api.location.AMapLocationClientOption.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocationClientOption createFromParcel(Parcel parcel) {
            return m6813a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocationClientOption[] newArray(int i) {
            return m6814a(i);
        }

        /* JADX INFO: renamed from: a */
        private static AMapLocationClientOption m6813a(Parcel parcel) {
            return new AMapLocationClientOption(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static AMapLocationClientOption[] m6814a(int i) {
            return new AMapLocationClientOption[i];
        }
    };
    public static boolean OPEN_ALWAYS_SCAN_WIFI = true;
    public static long SCAN_WIFI_INTERVAL = 30000;

    public enum AMapLocationMode {
        Battery_Saving,
        Device_Sensors,
        Hight_Accuracy
    }

    public enum AMapLocationPurpose {
        SignIn,
        Transport,
        Sport
    }

    public enum GeoLanguage {
        DEFAULT,
        ZH,
        EN
    }

    public static boolean isDownloadCoordinateConvertLibrary() {
        return false;
    }

    public static void setDownloadCoordinateConvertLibrary(boolean z) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setCacheCallBack(boolean z) {
        this.f9107A = z;
    }

    public boolean getCacheCallBack() {
        return this.f9107A;
    }

    public void setCacheCallBackTime(int i) {
        this.f9108B = i;
    }

    public int getCacheCallBackTime() {
        return this.f9108B;
    }

    public void setCacheTimeOut(int i) {
        this.f9109C = i;
    }

    public int getCacheTimeOut() {
        return this.f9109C;
    }

    public enum AMapLocationProtocol {
        HTTP(0),
        HTTPS(1);


        /* JADX INFO: renamed from: a */
        private int f9135a;

        AMapLocationProtocol(int i) {
            this.f9135a = i;
        }

        public final int getValue() {
            return this.f9135a;
        }
    }

    public static String getAPIKEY() {
        return f9101a;
    }

    public boolean isMockEnable() {
        return this.f9117k;
    }

    public AMapLocationClientOption setMockEnable(boolean z) {
        this.f9117k = z;
        return this;
    }

    public long getInterval() {
        return this.f9114h;
    }

    public AMapLocationClientOption setInterval(long j) {
        if (j <= 800) {
            j = 800;
        }
        this.f9114h = j;
        return this;
    }

    public boolean isOnceLocation() {
        return this.f9116j;
    }

    public AMapLocationClientOption setOnceLocation(boolean z) {
        this.f9116j = z;
        return this;
    }

    public boolean isNeedAddress() {
        return this.f9118l;
    }

    public AMapLocationClientOption setNeedAddress(boolean z) {
        this.f9118l = z;
        return this;
    }

    public boolean isWifiActiveScan() {
        return this.f9119m;
    }

    public AMapLocationClientOption setWifiActiveScan(boolean z) {
        this.f9119m = z;
        this.f9120n = z;
        return this;
    }

    public boolean isWifiScan() {
        return this.f9128w;
    }

    public AMapLocationClientOption setWifiScan(boolean z) {
        this.f9128w = z;
        if (z) {
            this.f9119m = this.f9120n;
        } else {
            this.f9119m = false;
        }
        return this;
    }

    public AMapLocationMode getLocationMode() {
        return this.f9121o;
    }

    public AMapLocationClientOption setLocationMode(AMapLocationMode aMapLocationMode) {
        this.f9121o = aMapLocationMode;
        return this;
    }

    public AMapLocationProtocol getLocationProtocol() {
        return f9106p;
    }

    public static void setLocationProtocol(AMapLocationProtocol aMapLocationProtocol) {
        f9106p = aMapLocationProtocol;
    }

    public boolean isKillProcess() {
        return this.f9122q;
    }

    public AMapLocationClientOption setKillProcess(boolean z) {
        this.f9122q = z;
        return this;
    }

    public boolean isGpsFirst() {
        return this.f9123r;
    }

    public AMapLocationClientOption setGpsFirst(boolean z) {
        this.f9123r = z;
        return this;
    }

    public AMapLocationClientOption setGpsFirstTimeout(long j) {
        if (j < 5000) {
            j = 5000;
        }
        if (j > 30000) {
            j = 30000;
        }
        this.f9130y = j;
        return this;
    }

    public long getGpsFirstTimeout() {
        return this.f9130y;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AMapLocationClientOption m86939clone() {
        try {
            super.clone();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return new AMapLocationClientOption().m6812a(this);
    }

    public long getHttpTimeOut() {
        return this.f9115i;
    }

    public AMapLocationClientOption setHttpTimeOut(long j) {
        this.f9115i = j;
        return this;
    }

    public boolean isOffset() {
        return this.f9124s;
    }

    public AMapLocationClientOption setOffset(boolean z) {
        this.f9124s = z;
        return this;
    }

    public boolean isLocationCacheEnable() {
        return this.f9125t;
    }

    public AMapLocationClientOption setLocationCacheEnable(boolean z) {
        this.f9125t = z;
        return this;
    }

    public boolean isOnceLocationLatest() {
        return this.f9126u;
    }

    public AMapLocationClientOption setOnceLocationLatest(boolean z) {
        this.f9126u = z;
        return this;
    }

    public boolean isSensorEnable() {
        return this.f9127v;
    }

    public AMapLocationClientOption setSensorEnable(boolean z) {
        this.f9127v = z;
        return this;
    }

    public AMapLocationClientOption setLastLocationLifeCycle(long j) {
        this.f9129x = j;
        return this;
    }

    public long getLastLocationLifeCycle() {
        return this.f9129x;
    }

    public GeoLanguage getGeoLanguage() {
        return this.f9131z;
    }

    public AMapLocationClientOption setGeoLanguage(GeoLanguage geoLanguage) {
        this.f9131z = geoLanguage;
        return this;
    }

    public float getDeviceModeDistanceFilter() {
        return this.f9110D;
    }

    public AMapLocationClientOption setDeviceModeDistanceFilter(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.f9110D = f;
        return this;
    }

    public AMapLocationClientOption setLocationPurpose(AMapLocationPurpose aMapLocationPurpose) {
        this.f9111E = aMapLocationPurpose;
        if (aMapLocationPurpose != null) {
            int i = C42712.f9132a[aMapLocationPurpose.ordinal()];
            if (i == 1) {
                this.f9121o = AMapLocationMode.Hight_Accuracy;
                this.f9116j = true;
                this.f9126u = true;
                this.f9123r = false;
                this.f9117k = false;
                this.f9128w = true;
                int i2 = f9102d;
                int i3 = f9103e;
                if ((i2 & i3) == 0) {
                    this.f9112b = true;
                    f9102d = i2 | i3;
                    this.f9113c = "signin";
                }
            } else if (i == 2) {
                int i4 = f9102d;
                int i5 = f9104f;
                if ((i4 & i5) == 0) {
                    this.f9112b = true;
                    f9102d = i4 | i5;
                    this.f9113c = NotificationCompat.CATEGORY_TRANSPORT;
                }
                this.f9121o = AMapLocationMode.Hight_Accuracy;
                this.f9116j = false;
                this.f9126u = false;
                this.f9123r = true;
                this.f9117k = false;
                this.f9128w = true;
            } else if (i == 3) {
                int i6 = f9102d;
                int i7 = f9105g;
                if ((i6 & i7) == 0) {
                    this.f9112b = true;
                    f9102d = i6 | i7;
                    this.f9113c = "sport";
                }
                this.f9121o = AMapLocationMode.Hight_Accuracy;
                this.f9116j = false;
                this.f9126u = false;
                this.f9123r = true;
                this.f9117k = false;
                this.f9128w = true;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: com.amap.api.location.AMapLocationClientOption$2 */
    public static /* synthetic */ class C42712 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f9132a;

        static {
            int[] iArr = new int[AMapLocationPurpose.values().length];
            f9132a = iArr;
            try {
                iArr[AMapLocationPurpose.SignIn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9132a[AMapLocationPurpose.Transport.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9132a[AMapLocationPurpose.Sport.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AMapLocationPurpose getLocationPurpose() {
        return this.f9111E;
    }

    /* JADX INFO: renamed from: a */
    private AMapLocationClientOption m6812a(AMapLocationClientOption aMapLocationClientOption) {
        this.f9114h = aMapLocationClientOption.f9114h;
        this.f9116j = aMapLocationClientOption.f9116j;
        this.f9121o = aMapLocationClientOption.f9121o;
        this.f9117k = aMapLocationClientOption.f9117k;
        this.f9122q = aMapLocationClientOption.f9122q;
        this.f9123r = aMapLocationClientOption.f9123r;
        this.f9118l = aMapLocationClientOption.f9118l;
        this.f9119m = aMapLocationClientOption.f9119m;
        this.f9115i = aMapLocationClientOption.f9115i;
        this.f9124s = aMapLocationClientOption.f9124s;
        this.f9125t = aMapLocationClientOption.f9125t;
        this.f9126u = aMapLocationClientOption.f9126u;
        this.f9127v = aMapLocationClientOption.isSensorEnable();
        this.f9128w = aMapLocationClientOption.isWifiScan();
        this.f9129x = aMapLocationClientOption.f9129x;
        setLocationProtocol(aMapLocationClientOption.getLocationProtocol());
        this.f9131z = aMapLocationClientOption.f9131z;
        setDownloadCoordinateConvertLibrary(isDownloadCoordinateConvertLibrary());
        this.f9110D = aMapLocationClientOption.f9110D;
        this.f9111E = aMapLocationClientOption.f9111E;
        setOpenAlwaysScanWifi(isOpenAlwaysScanWifi());
        setScanWifiInterval(aMapLocationClientOption.getScanWifiInterval());
        this.f9130y = aMapLocationClientOption.f9130y;
        this.f9109C = aMapLocationClientOption.getCacheTimeOut();
        this.f9107A = aMapLocationClientOption.getCacheCallBack();
        this.f9108B = aMapLocationClientOption.getCacheCallBackTime();
        return this;
    }

    public String toString() {
        return "interval:" + String.valueOf(this.f9114h) + "#isOnceLocation:" + String.valueOf(this.f9116j) + "#locationMode:" + String.valueOf(this.f9121o) + "#locationProtocol:" + String.valueOf(f9106p) + "#isMockEnable:" + String.valueOf(this.f9117k) + "#isKillProcess:" + String.valueOf(this.f9122q) + "#isGpsFirst:" + String.valueOf(this.f9123r) + "#isNeedAddress:" + String.valueOf(this.f9118l) + "#isWifiActiveScan:" + String.valueOf(this.f9119m) + "#wifiScan:" + String.valueOf(this.f9128w) + "#httpTimeOut:" + String.valueOf(this.f9115i) + "#isLocationCacheEnable:" + String.valueOf(this.f9125t) + "#isOnceLocationLatest:" + String.valueOf(this.f9126u) + "#sensorEnable:" + String.valueOf(this.f9127v) + "#geoLanguage:" + String.valueOf(this.f9131z) + "#locationPurpose:" + String.valueOf(this.f9111E) + "#callback:" + String.valueOf(this.f9107A) + "#time:" + String.valueOf(this.f9108B) + "#";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9114h);
        parcel.writeLong(this.f9115i);
        parcel.writeByte(this.f9116j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9117k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9118l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9119m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9120n ? (byte) 1 : (byte) 0);
        AMapLocationMode aMapLocationMode = this.f9121o;
        parcel.writeInt(aMapLocationMode == null ? -1 : aMapLocationMode.ordinal());
        parcel.writeByte(this.f9122q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9123r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9124s ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9125t ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9126u ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9127v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9128w ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f9129x);
        parcel.writeInt(f9106p == null ? -1 : getLocationProtocol().ordinal());
        GeoLanguage geoLanguage = this.f9131z;
        parcel.writeInt(geoLanguage == null ? -1 : geoLanguage.ordinal());
        parcel.writeFloat(this.f9110D);
        AMapLocationPurpose aMapLocationPurpose = this.f9111E;
        parcel.writeInt(aMapLocationPurpose != null ? aMapLocationPurpose.ordinal() : -1);
        parcel.writeInt(OPEN_ALWAYS_SCAN_WIFI ? 1 : 0);
        parcel.writeLong(this.f9130y);
    }

    public AMapLocationClientOption() {
        this.f9114h = 2000L;
        this.f9115i = C5628b.f20864i;
        this.f9116j = false;
        this.f9117k = true;
        this.f9118l = true;
        this.f9119m = true;
        this.f9120n = true;
        this.f9121o = AMapLocationMode.Hight_Accuracy;
        this.f9122q = false;
        this.f9123r = false;
        this.f9124s = true;
        this.f9125t = true;
        this.f9126u = false;
        this.f9127v = false;
        this.f9128w = true;
        this.f9129x = 30000L;
        this.f9130y = 30000L;
        this.f9131z = GeoLanguage.DEFAULT;
        this.f9107A = false;
        this.f9108B = 1500;
        this.f9109C = 21600000;
        this.f9110D = 0.0f;
        this.f9111E = null;
        this.f9112b = false;
        this.f9113c = null;
    }

    public AMapLocationClientOption(Parcel parcel) {
        this.f9114h = 2000L;
        this.f9115i = C5628b.f20864i;
        this.f9116j = false;
        this.f9117k = true;
        this.f9118l = true;
        this.f9119m = true;
        this.f9120n = true;
        AMapLocationMode aMapLocationMode = AMapLocationMode.Hight_Accuracy;
        this.f9121o = aMapLocationMode;
        this.f9122q = false;
        this.f9123r = false;
        this.f9124s = true;
        this.f9125t = true;
        this.f9126u = false;
        this.f9127v = false;
        this.f9128w = true;
        this.f9129x = 30000L;
        this.f9130y = 30000L;
        GeoLanguage geoLanguage = GeoLanguage.DEFAULT;
        this.f9131z = geoLanguage;
        this.f9107A = false;
        this.f9108B = 1500;
        this.f9109C = 21600000;
        this.f9110D = 0.0f;
        this.f9111E = null;
        this.f9112b = false;
        this.f9113c = null;
        this.f9114h = parcel.readLong();
        this.f9115i = parcel.readLong();
        this.f9116j = parcel.readByte() != 0;
        this.f9117k = parcel.readByte() != 0;
        this.f9118l = parcel.readByte() != 0;
        this.f9119m = parcel.readByte() != 0;
        this.f9120n = parcel.readByte() != 0;
        int i = parcel.readInt();
        this.f9121o = i != -1 ? AMapLocationMode.values()[i] : aMapLocationMode;
        this.f9122q = parcel.readByte() != 0;
        this.f9123r = parcel.readByte() != 0;
        this.f9124s = parcel.readByte() != 0;
        this.f9125t = parcel.readByte() != 0;
        this.f9126u = parcel.readByte() != 0;
        this.f9127v = parcel.readByte() != 0;
        this.f9128w = parcel.readByte() != 0;
        this.f9129x = parcel.readLong();
        int i2 = parcel.readInt();
        f9106p = i2 == -1 ? AMapLocationProtocol.HTTP : AMapLocationProtocol.values()[i2];
        int i3 = parcel.readInt();
        this.f9131z = i3 != -1 ? GeoLanguage.values()[i3] : geoLanguage;
        this.f9110D = parcel.readFloat();
        int i4 = parcel.readInt();
        this.f9111E = i4 != -1 ? AMapLocationPurpose.values()[i4] : null;
        OPEN_ALWAYS_SCAN_WIFI = parcel.readByte() != 0;
        this.f9130y = parcel.readLong();
    }

    public static boolean isOpenAlwaysScanWifi() {
        return OPEN_ALWAYS_SCAN_WIFI;
    }

    public static void setOpenAlwaysScanWifi(boolean z) {
        OPEN_ALWAYS_SCAN_WIFI = z;
    }

    public static void setScanWifiInterval(long j) {
        SCAN_WIFI_INTERVAL = j;
    }

    public long getScanWifiInterval() {
        return SCAN_WIFI_INTERVAL;
    }
}
