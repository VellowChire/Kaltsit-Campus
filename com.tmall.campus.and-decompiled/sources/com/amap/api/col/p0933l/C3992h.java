package com.amap.api.col.p0933l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.anythink.core.common.p157m.C4902f;
import com.autonavi.aps.amapapi.filters.C5606a;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5629c;
import com.autonavi.aps.amapapi.utils.C5630d;
import com.autonavi.aps.amapapi.utils.C5631e;
import com.autonavi.aps.amapapi.utils.C5633g;
import com.autonavi.aps.amapapi.utils.C5634h;
import com.autonavi.aps.amapapi.utils.C5635i;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.h */
/* JADX INFO: compiled from: GpsLocation.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3992h {

    /* JADX INFO: renamed from: j */
    public static AMapLocation f7149j = null;

    /* JADX INFO: renamed from: k */
    public static long f7150k = 0;

    /* JADX INFO: renamed from: l */
    public static Object f7151l = new Object();

    /* JADX INFO: renamed from: q */
    public static long f7152q = 0;

    /* JADX INFO: renamed from: t */
    public static boolean f7153t = false;

    /* JADX INFO: renamed from: u */
    public static boolean f7154u = false;

    /* JADX INFO: renamed from: y */
    public static volatile AMapLocation f7155y;

    /* JADX INFO: renamed from: F */
    public GnssStatus.Callback f7161F;

    /* JADX INFO: renamed from: a */
    public Handler f7166a;

    /* JADX INFO: renamed from: b */
    public LocationManager f7167b;

    /* JADX INFO: renamed from: c */
    public AMapLocationClientOption f7168c;

    /* JADX INFO: renamed from: f */
    public C5606a f7171f;

    /* JADX INFO: renamed from: z */
    public Context f7184z;

    /* JADX INFO: renamed from: A */
    public long f7156A = 0;

    /* JADX INFO: renamed from: d */
    public long f7169d = 0;

    /* JADX INFO: renamed from: e */
    public boolean f7170e = false;

    /* JADX INFO: renamed from: B */
    public int f7157B = 0;

    /* JADX INFO: renamed from: g */
    public int f7172g = 240;

    /* JADX INFO: renamed from: h */
    public int f7173h = 80;

    /* JADX INFO: renamed from: i */
    public AMapLocation f7174i = null;

    /* JADX INFO: renamed from: m */
    public long f7175m = 0;

    /* JADX INFO: renamed from: n */
    public float f7176n = 0.0f;

    /* JADX INFO: renamed from: o */
    public Object f7177o = new Object();

    /* JADX INFO: renamed from: p */
    public Object f7178p = new Object();

    /* JADX INFO: renamed from: C */
    public int f7158C = 0;

    /* JADX INFO: renamed from: D */
    public GpsStatus f7159D = null;

    /* JADX INFO: renamed from: E */
    public GpsStatus.Listener f7160E = null;

    /* JADX INFO: renamed from: r */
    public AMapLocationClientOption.GeoLanguage f7179r = AMapLocationClientOption.GeoLanguage.DEFAULT;

    /* JADX INFO: renamed from: s */
    public boolean f7180s = true;

    /* JADX INFO: renamed from: v */
    public long f7181v = 0;

    /* JADX INFO: renamed from: w */
    public int f7182w = 0;

    /* JADX INFO: renamed from: x */
    public LocationListener f7183x = null;

    /* JADX INFO: renamed from: G */
    public String f7162G = null;

    /* JADX INFO: renamed from: H */
    public boolean f7163H = false;

    /* JADX INFO: renamed from: I */
    public int f7164I = 0;

    /* JADX INFO: renamed from: J */
    public boolean f7165J = false;

    /* JADX INFO: renamed from: j */
    public static void m4826j() {
    }

    /* JADX INFO: renamed from: l */
    public static void m4827l() {
    }

    public C3992h(Context context, Handler handler) {
        this.f7171f = null;
        this.f7184z = context;
        this.f7166a = handler;
        try {
            this.f7167b = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            C5628b.m17647a(th, "GpsLocation", "<init>");
        }
        this.f7171f = new C5606a();
    }

    /* JADX INFO: renamed from: a */
    public final void m4838a(AMapLocationClientOption aMapLocationClientOption) {
        this.f7168c = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.f7168c = new AMapLocationClientOption();
        }
        try {
            f7152q = C5634h.m17724a(this.f7184z, "pref", "lagt", f7152q);
        } catch (Throwable unused) {
        }
        m4853i();
    }

    /* JADX INFO: renamed from: b */
    public final void m4841b(AMapLocationClientOption aMapLocationClientOption) {
        Handler handler;
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.f7168c = aMapLocationClientOption;
        if (aMapLocationClientOption.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors && (handler = this.f7166a) != null) {
            handler.removeMessages(8);
        }
        if (this.f7179r != this.f7168c.getGeoLanguage()) {
            synchronized (this.f7177o) {
                f7155y = null;
            }
        }
        this.f7179r = this.f7168c.getGeoLanguage();
    }

    /* JADX INFO: renamed from: a */
    public final void m4830a() {
        LocationManager locationManager = this.f7167b;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.f7183x;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((a) this.f7183x).m4857a();
                this.f7183x = null;
            }
        } catch (Throwable unused) {
        }
        try {
            GpsStatus.Listener listener = this.f7160E;
            if (listener != null) {
                this.f7167b.removeGpsStatusListener(listener);
            }
        } catch (Throwable unused2) {
        }
        try {
            GnssStatus.Callback callback = this.f7161F;
            if (callback != null) {
                this.f7167b.unregisterGnssStatusCallback(callback);
            }
        } catch (Throwable unused3) {
        }
        try {
            Handler handler = this.f7166a;
            if (handler != null) {
                handler.removeMessages(8);
            }
        } catch (Throwable unused4) {
        }
        this.f7158C = 0;
        this.f7156A = 0L;
        this.f7181v = 0L;
        this.f7169d = 0L;
        this.f7157B = 0;
        this.f7182w = 0;
        this.f7171f.m17329a();
        this.f7174i = null;
        this.f7175m = 0L;
        this.f7176n = 0.0f;
        this.f7162G = null;
        this.f7165J = false;
    }

    /* JADX INFO: renamed from: i */
    public final void m4853i() {
        if (this.f7167b == null) {
            return;
        }
        try {
            m4855n();
            this.f7180s = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.f7184z.getMainLooper();
            }
            Looper looper = looperMyLooper;
            this.f7156A = C5635i.m17762b();
            if (m4822a(this.f7167b)) {
                try {
                    if (C5635i.m17741a() - f7152q >= 259200000) {
                        if (C5635i.m17774c(this.f7184z, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                            this.f7167b.sendExtraCommand(GeocodeSearch.GPS, "force_xtra_injection", null);
                            f7152q = C5635i.m17741a();
                            SharedPreferences.Editor editorM17725a = C5634h.m17725a(this.f7184z, "pref");
                            C5634h.m17731a(editorM17725a, "lagt", f7152q);
                            C5634h.m17728a(editorM17725a);
                        } else {
                            C5628b.m17647a(new Exception("n_alec"), "OPENSDK_GL", "rlu_n_alec");
                        }
                    }
                } catch (Throwable th) {
                    new StringBuilder("GpsLocation | sendExtraCommand error: ").append(th.getMessage());
                }
                if (this.f7183x == null) {
                    this.f7183x = new a(this);
                }
                if (this.f7168c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) && this.f7168c.getDeviceModeDistanceFilter() > 0.0f) {
                    this.f7167b.requestLocationUpdates(GeocodeSearch.GPS, this.f7168c.getInterval(), this.f7168c.getDeviceModeDistanceFilter(), this.f7183x, looper);
                } else {
                    this.f7167b.requestLocationUpdates(GeocodeSearch.GPS, 900L, 0.0f, this.f7183x, looper);
                }
                GnssStatus.Callback callback = new GnssStatus.Callback() { // from class: com.amap.api.col.3l.h.1
                    @Override // android.location.GnssStatus.Callback
                    public final void onStarted() {
                        C3992h.m4826j();
                    }

                    @Override // android.location.GnssStatus.Callback
                    public final void onStopped() {
                        C3992h.this.m4854k();
                    }

                    @Override // android.location.GnssStatus.Callback
                    public final void onFirstFix(int i) {
                        C3992h.m4827l();
                    }

                    @Override // android.location.GnssStatus.Callback
                    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                        C3992h.this.m4833a(gnssStatus);
                    }
                };
                this.f7161F = callback;
                this.f7167b.registerGnssStatusCallback(callback);
                m4832a(8, 14, "no enough satellites#1401", this.f7168c.getHttpTimeOut());
                return;
            }
            m4832a(8, 14, "no gps provider#1402", 0L);
        } catch (SecurityException e) {
            this.f7180s = false;
            C5633g.m17710a((String) null, 2121);
            m4832a(2, 12, e.getMessage() + "#1201", 0L);
        } catch (Throwable th2) {
            new StringBuilder("GpsLocation | requestLocationUpdates error: ").append(th2.getMessage());
            C5628b.m17647a(th2, "GpsLocation", "requestLocationUpdates part2");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4854k() {
        this.f7158C = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m4833a(GnssStatus gnssStatus) {
        int i = 0;
        if (gnssStatus != null) {
            try {
                int satelliteCount = gnssStatus.getSatelliteCount();
                int i2 = 0;
                while (i < satelliteCount) {
                    try {
                        if (gnssStatus.usedInFix(i)) {
                            i2++;
                        }
                        i++;
                    } catch (Throwable th) {
                        th = th;
                        i = i2;
                        C5628b.m17647a(th, "GpsLocation_Gnss", "GPS_EVENT_SATELLITE_STATUS");
                        this.f7158C = i;
                    }
                }
                i = i2;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        this.f7158C = i;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4822a(LocationManager locationManager) {
        try {
            if (f7153t) {
                return f7154u;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders != null && allProviders.size() > 0) {
                f7154u = allProviders.contains(GeocodeSearch.GPS);
            } else {
                f7154u = false;
            }
            f7153t = true;
            return f7154u;
        } catch (Throwable th) {
            new StringBuilder("GpsLocation | hasProvider error: ").append(th.getMessage());
            return f7154u;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4832a(int i, int i2, String str, long j) {
        try {
            if (this.f7166a == null || this.f7168c.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
                return;
            }
            Message messageObtain = Message.obtain();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setProvider(GeocodeSearch.GPS);
            aMapLocation.setErrorCode(i2);
            aMapLocation.setLocationDetail(str);
            aMapLocation.setLocationType(1);
            messageObtain.obj = aMapLocation;
            messageObtain.what = i;
            this.f7166a.sendMessageDelayed(messageObtain, j);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4834a(Location location) {
        Handler handler = this.f7166a;
        if (handler != null) {
            handler.removeMessages(8);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (C5635i.m17751a(aMapLocation)) {
                aMapLocation.setProvider(GeocodeSearch.GPS);
                aMapLocation.setLocationType(1);
                if (!this.f7170e && C5635i.m17751a(aMapLocation)) {
                    C5633g.m17701a(this.f7184z, C5635i.m17762b() - this.f7156A, C5628b.m17648a(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.f7170e = true;
                }
                if (C5635i.m17750a(aMapLocation, this.f7158C)) {
                    aMapLocation.setMock(true);
                    aMapLocation.setTrustedLevel(4);
                    if (!this.f7168c.isMockEnable()) {
                        int i = this.f7182w;
                        if (i > 3) {
                            C5633g.m17710a((String) null, 2152);
                            aMapLocation.setErrorCode(15);
                            aMapLocation.setLocationDetail("GpsLocation has been mocked!#1501");
                            aMapLocation.setLatitude(0.0d);
                            aMapLocation.setLongitude(0.0d);
                            aMapLocation.setAltitude(0.0d);
                            aMapLocation.setSpeed(0.0f);
                            aMapLocation.setAccuracy(0.0f);
                            aMapLocation.setBearing(0.0f);
                            aMapLocation.setExtras(null);
                            m4845c(aMapLocation);
                            return;
                        }
                        this.f7182w = i + 1;
                        return;
                    }
                } else {
                    this.f7182w = 0;
                }
                aMapLocation.setSatellites(this.f7158C);
                m4849e(aMapLocation);
                m4850f(aMapLocation);
                m4825h(aMapLocation);
                AMapLocation aMapLocationM4852g = m4852g(aMapLocation);
                m4836a(aMapLocationM4852g);
                m4840b(aMapLocationM4852g);
                synchronized (this.f7177o) {
                    m4837a(aMapLocationM4852g, f7155y);
                }
                try {
                    if (C5635i.m17751a(aMapLocationM4852g)) {
                        if (this.f7174i != null) {
                            this.f7175m = location.getTime() - this.f7174i.getTime();
                            this.f7176n = C5635i.m17737a(this.f7174i, aMapLocationM4852g);
                        }
                        synchronized (this.f7178p) {
                            this.f7174i = aMapLocationM4852g.m86938clone();
                        }
                        this.f7162G = null;
                        this.f7163H = false;
                        this.f7164I = 0;
                    }
                } catch (Throwable th) {
                    C5628b.m17647a(th, "GpsLocation", "onLocationChangedLast");
                }
                m4845c(aMapLocationM4852g);
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "GpsLocation", "onLocationChanged");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4839a(String str) {
        try {
            if (GeocodeSearch.GPS.equalsIgnoreCase(str)) {
                this.f7169d = 0L;
                this.f7158C = 0;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4831a(int i) {
        if (i == 0) {
            try {
                this.f7169d = 0L;
                this.f7158C = 0;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.h$a */
    /* JADX INFO: compiled from: GpsLocation.java */
    public static class a implements LocationListener {

        /* JADX INFO: renamed from: a */
        public C3992h f7186a;

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        public a(C3992h c3992h) {
            this.f7186a = c3992h;
        }

        /* JADX INFO: renamed from: a */
        public final void m4857a() {
            this.f7186a = null;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                new StringBuilder("tid=").append(Thread.currentThread().getId());
                C3992h c3992h = this.f7186a;
                if (c3992h != null) {
                    c3992h.m4834a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                C3992h c3992h = this.f7186a;
                if (c3992h != null) {
                    c3992h.m4839a(str);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
            try {
                C3992h c3992h = this.f7186a;
                if (c3992h != null) {
                    c3992h.m4831a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4836a(AMapLocation aMapLocation) {
        if (C5635i.m17751a(aMapLocation)) {
            this.f7169d = C5635i.m17762b();
            synchronized (f7151l) {
                f7150k = C5635i.m17762b();
                f7149j = aMapLocation.m86938clone();
            }
            this.f7157B++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4840b(AMapLocation aMapLocation) {
        if (C5635i.m17751a(aMapLocation) && this.f7166a != null) {
            long jM17762b = C5635i.m17762b();
            if (this.f7168c.getInterval() <= 8000 || jM17762b - this.f7181v > this.f7168c.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble("lat", aMapLocation.getLatitude());
                bundle.putDouble(C4902f.f15101D, aMapLocation.getLongitude());
                bundle.putFloat(BQCCameraParam.FOCUS_AREA_RADIUS, aMapLocation.getAccuracy());
                bundle.putLong("time", aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 5;
                synchronized (this.f7177o) {
                    try {
                        if (f7155y == null || C5635i.m17737a(aMapLocation, f7155y) > this.f7173h) {
                            this.f7166a.sendMessage(messageObtain);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4845c(AMapLocation aMapLocation) {
        if (aMapLocation.getErrorCode() != 15 || AMapLocationClientOption.AMapLocationMode.Device_Sensors.equals(this.f7168c.getLocationMode())) {
            if (this.f7168c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) && this.f7168c.getDeviceModeDistanceFilter() > 0.0f) {
                m4847d(aMapLocation);
            } else if (C5635i.m17762b() - this.f7181v >= this.f7168c.getInterval() - 200) {
                this.f7181v = C5635i.m17762b();
                m4847d(aMapLocation);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4847d(AMapLocation aMapLocation) {
        if (this.f7166a != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 2;
            this.f7166a.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4842b() {
        return C5635i.m17762b() - this.f7169d <= 2800;
    }

    /* JADX INFO: renamed from: e */
    public final void m4849e(AMapLocation aMapLocation) {
        try {
            if (C5628b.m17648a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) && this.f7168c.isOffset()) {
                DPoint dPointM17668a = C5630d.m17668a(this.f7184z, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                aMapLocation.setLatitude(dPointM17668a.getLatitude());
                aMapLocation.setLongitude(dPointM17668a.getLongitude());
                aMapLocation.setOffset(this.f7168c.isOffset());
                aMapLocation.setCoordType(AMapLocation.COORD_TYPE_GCJ02);
                return;
            }
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType(AMapLocation.COORD_TYPE_WGS84);
        } catch (Throwable unused) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType(AMapLocation.COORD_TYPE_WGS84);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4850f(AMapLocation aMapLocation) {
        try {
            int i = this.f7158C;
            if (i >= 4) {
                aMapLocation.setGpsAccuracyStatus(1);
            } else if (i == 0) {
                aMapLocation.setGpsAccuracyStatus(-1);
            } else {
                aMapLocation.setGpsAccuracyStatus(0);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public final AMapLocation m4852g(AMapLocation aMapLocation) {
        if (!C5635i.m17751a(aMapLocation) || this.f7157B < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.f7171f.m17327a(aMapLocation);
    }

    /* JADX INFO: renamed from: a */
    public final void m4835a(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.f7172g = bundle.getInt("I_MAX_GEO_DIS");
                this.f7173h = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                if (TextUtils.isEmpty(aMapLocation.getAdCode())) {
                    return;
                }
                synchronized (this.f7177o) {
                    f7155y = aMapLocation;
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "GpsLocation", "setLastGeoLocation");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4837a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.f7168c.isNeedAddress() || C5635i.m17737a(aMapLocation, aMapLocation2) >= this.f7172g) {
            return;
        }
        C5628b.m17641a(aMapLocation, aMapLocation2);
    }

    /* JADX INFO: renamed from: c */
    public final void m4844c() {
        this.f7182w = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AMapLocation m4829a(AMapLocation aMapLocation, String str) {
        long j;
        if (this.f7174i == null) {
            return aMapLocation;
        }
        if ((!this.f7168c.isMockEnable() && this.f7174i.isMock()) || !C5635i.m17751a(this.f7174i)) {
            return aMapLocation;
        }
        AMapLocation aMapLocationM4856p = m4856p();
        if (aMapLocationM4856p != null && C5635i.m17751a(aMapLocationM4856p)) {
            aMapLocationM4856p.setTrustedLevel(2);
            return aMapLocationM4856p;
        }
        float speed = this.f7174i.getSpeed();
        if (speed == 0.0f) {
            long j2 = this.f7175m;
            if (j2 > 0 && j2 < 8) {
                float f = this.f7176n;
                if (f > 0.0f) {
                    speed = f / j2;
                }
            }
        }
        if (aMapLocation == null || !C5635i.m17751a(aMapLocation)) {
            j = 30000;
        } else if (aMapLocation.getAccuracy() < 200.0f) {
            int i = this.f7164I + 1;
            this.f7164I = i;
            if (this.f7162G == null && i >= 2) {
                this.f7163H = true;
            }
            j = speed > 5.0f ? 10000L : 15000L;
        } else {
            if (!TextUtils.isEmpty(this.f7162G)) {
                this.f7163H = false;
                this.f7164I = 0;
            }
            if (speed > 5.0f) {
                j = 20000;
            }
        }
        long jM17762b = C5635i.m17762b() - this.f7169d;
        if (jM17762b > 30000) {
            return aMapLocation;
        }
        if (jM17762b >= j) {
            if (this.f7163H && m4843b(str)) {
                AMapLocation aMapLocationM86938clone = this.f7174i.m86938clone();
                aMapLocationM86938clone.setTrustedLevel(3);
                return aMapLocationM86938clone;
            }
            this.f7162G = null;
            this.f7164I = 0;
            synchronized (this.f7178p) {
                this.f7174i = null;
            }
            this.f7175m = 0L;
            this.f7176n = 0.0f;
            return aMapLocation;
        }
        if (this.f7162G == null && this.f7164I >= 2) {
            this.f7162G = str;
        }
        AMapLocation aMapLocationM86938clone2 = this.f7174i.m86938clone();
        aMapLocationM86938clone2.setTrustedLevel(2);
        return aMapLocationM86938clone2;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4843b(String str) {
        try {
            ArrayList<String> arrayListM17765b = C5635i.m17765b(str);
            ArrayList<String> arrayListM17765b2 = C5635i.m17765b(this.f7162G);
            if (arrayListM17765b.size() < 8 || arrayListM17765b2.size() < 8) {
                return false;
            }
            return C5635i.m17754a(this.f7162G, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public final int m4846d() {
        LocationManager locationManager = this.f7167b;
        if (locationManager == null || !m4822a(locationManager)) {
            return 1;
        }
        int i = Settings.Secure.getInt(this.f7184z.getContentResolver(), "location_mode", 0);
        if (i == 0) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return !this.f7180s ? 4 : 0;
    }

    /* JADX INFO: renamed from: e */
    public final int m4848e() {
        return this.f7158C;
    }

    /* JADX INFO: renamed from: n */
    public final void m4855n() {
        if (C5635i.m17762b() - f7150k > 5000 || !C5635i.m17751a(f7149j)) {
            return;
        }
        if (this.f7168c.isMockEnable() || !f7149j.isMock()) {
            this.f7169d = C5635i.m17762b();
            m4845c(f7149j);
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m4828o() {
        try {
            return ((Boolean) C5631e.m17687a(C3957fs.m4543c("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), C3957fs.m4543c("UaXNOYXZpU3RhcnRlZA=="), (Object[]) null, (Class<?>[]) null)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public final AMapLocation m4856p() {
        float f;
        float f2;
        try {
            if (C5635i.m17751a(this.f7174i) && C5627a.m17629j() && m4828o()) {
                JSONObject jSONObject = new JSONObject((String) C5631e.m17687a(C3957fs.m4543c("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), C3957fs.m4543c("UZ2V0TmF2aUxvY2F0aW9u"), (Object[]) null, (Class<?>[]) null));
                long jOptLong = jSONObject.optLong("time");
                if (!this.f7165J) {
                    this.f7165J = true;
                    C5633g.m17711a("useNaviLoc", "use NaviLoc");
                }
                if (C5635i.m17741a() - jOptLong <= 5500) {
                    double dOptDouble = jSONObject.optDouble("lat", 0.0d);
                    double dOptDouble2 = jSONObject.optDouble("lng", 0.0d);
                    float f3 = 0.0f;
                    try {
                        f = Float.parseFloat(jSONObject.optString("accuracy", "0"));
                    } catch (NumberFormatException unused) {
                        f = 0.0f;
                    }
                    double dOptDouble3 = jSONObject.optDouble("altitude", 0.0d);
                    try {
                        f2 = Float.parseFloat(jSONObject.optString("bearing", "0"));
                    } catch (NumberFormatException unused2) {
                        f2 = 0.0f;
                    }
                    try {
                        f3 = (Float.parseFloat(jSONObject.optString("speed", "0")) * 10.0f) / 36.0f;
                    } catch (NumberFormatException unused3) {
                    }
                    AMapLocation aMapLocation = new AMapLocation("lbs");
                    aMapLocation.setLocationType(9);
                    aMapLocation.setLatitude(dOptDouble);
                    aMapLocation.setLongitude(dOptDouble2);
                    aMapLocation.setAccuracy(f);
                    aMapLocation.setAltitude(dOptDouble3);
                    aMapLocation.setBearing(f2);
                    aMapLocation.setSpeed(f3);
                    aMapLocation.setTime(jOptLong);
                    aMapLocation.setCoordType(AMapLocation.COORD_TYPE_GCJ02);
                    if (C5635i.m17737a(aMapLocation, this.f7174i) <= 300.0f) {
                        synchronized (this.f7178p) {
                            this.f7174i.setLongitude(dOptDouble2);
                            this.f7174i.setLatitude(dOptDouble);
                            this.f7174i.setAccuracy(f);
                            this.f7174i.setBearing(f2);
                            this.f7174i.setSpeed(f3);
                            this.f7174i.setTime(jOptLong);
                            this.f7174i.setCoordType(AMapLocation.COORD_TYPE_GCJ02);
                        }
                        return aMapLocation;
                    }
                }
            }
        } catch (Throwable unused4) {
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4851f() {
        AMapLocationClientOption aMapLocationClientOption = this.f7168c;
        return (aMapLocationClientOption == null || aMapLocationClientOption.isOnceLocation() || C5635i.m17762b() - this.f7169d <= 300000) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public static void m4825h(AMapLocation aMapLocation) {
        if (C5635i.m17751a(aMapLocation) && C5627a.m17637r()) {
            long time = aMapLocation.getTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM17663a = C5629c.m17663a(time, jCurrentTimeMillis, C5627a.m17638s());
            if (jM17663a != time) {
                aMapLocation.setTime(jM17663a);
                C5633g.m17698a(time, jCurrentTimeMillis);
            }
        }
    }
}
