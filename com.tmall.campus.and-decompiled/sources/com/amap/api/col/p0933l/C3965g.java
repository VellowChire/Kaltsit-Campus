package com.amap.api.col.p0933l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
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
import com.autonavi.aps.amapapi.model.C5607a;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5629c;
import com.autonavi.aps.amapapi.utils.C5630d;
import com.autonavi.aps.amapapi.utils.C5631e;
import com.autonavi.aps.amapapi.utils.C5633g;
import com.autonavi.aps.amapapi.utils.C5634h;
import com.autonavi.aps.amapapi.utils.C5635i;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.g */
/* JADX INFO: compiled from: CoarseLocation.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3965g {

    /* JADX INFO: renamed from: a */
    public static volatile AMapLocation f6958a = null;

    /* JADX INFO: renamed from: b */
    public static String f6959b = "CoarseLocation";

    /* JADX INFO: renamed from: q */
    public static long f6960q = 0;

    /* JADX INFO: renamed from: r */
    public static boolean f6961r = false;

    /* JADX INFO: renamed from: s */
    public static boolean f6962s = false;

    /* JADX INFO: renamed from: t */
    public static boolean f6963t = false;

    /* JADX INFO: renamed from: u */
    public static boolean f6964u = false;

    /* JADX INFO: renamed from: f */
    public C5606a f6968f;

    /* JADX INFO: renamed from: j */
    public Handler f6972j;

    /* JADX INFO: renamed from: k */
    public Context f6973k;

    /* JADX INFO: renamed from: n */
    public LocationManager f6976n;

    /* JADX INFO: renamed from: o */
    public AMapLocationClientOption f6977o;

    /* JADX INFO: renamed from: c */
    public long f6965c = 0;

    /* JADX INFO: renamed from: d */
    public boolean f6966d = false;

    /* JADX INFO: renamed from: e */
    public int f6967e = 0;

    /* JADX INFO: renamed from: g */
    public int f6969g = 240;

    /* JADX INFO: renamed from: h */
    public int f6970h = 80;

    /* JADX INFO: renamed from: i */
    public int f6971i = 0;

    /* JADX INFO: renamed from: l */
    public long f6974l = 0;

    /* JADX INFO: renamed from: m */
    public int f6975m = 0;

    /* JADX INFO: renamed from: p */
    public Object f6978p = new Object();

    /* JADX INFO: renamed from: v */
    public boolean f6979v = true;

    /* JADX INFO: renamed from: w */
    public AMapLocationClientOption.GeoLanguage f6980w = AMapLocationClientOption.GeoLanguage.DEFAULT;

    /* JADX INFO: renamed from: x */
    public LocationListener f6981x = null;

    public C3965g(Context context, Handler handler) {
        this.f6968f = null;
        this.f6973k = context;
        this.f6972j = handler;
        try {
            this.f6976n = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            C5628b.m17647a(th, f6959b, "<init>");
        }
        this.f6968f = new C5606a();
    }

    /* JADX INFO: renamed from: a */
    public final void m4626a(AMapLocationClientOption aMapLocationClientOption) {
        this.f6977o = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.f6977o = new AMapLocationClientOption();
        }
        new StringBuilder("option: ").append(this.f6977o.toString());
        if (!this.f6977o.isOnceLocation()) {
            m4634e();
        } else if (!m4631c()) {
            m4632d();
        } else {
            try {
                f6960q = C5634h.m17724a(this.f6973k, "pref", "lagt", f6960q);
            } catch (Throwable unused) {
            }
            m4637f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4631c() {
        boolean zBooleanValue = true;
        try {
            if (C5635i.m17771c() >= 28) {
                if (this.f6976n == null) {
                    this.f6976n = (LocationManager) this.f6973k.getApplicationContext().getSystemService("location");
                }
                zBooleanValue = ((Boolean) C5631e.m17685a(this.f6976n, "isLocationEnabled", new Object[0])).booleanValue();
            }
            if (C5635i.m17771c() >= 24 && C5635i.m17771c() < 28) {
                if (Settings.Secure.getInt(this.f6973k.getContentResolver(), "location_mode", 0) == 0) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: d */
    public final void m4632d() {
        m4630c(m4611a(12, "定位服务没有开启，请在设置中打开定位服务开关#1206"));
    }

    /* JADX INFO: renamed from: e */
    public final void m4634e() {
        m4630c(m4611a(20, "模糊权限下不支持连续定位#2006"));
    }

    /* JADX INFO: renamed from: a */
    public static C5607a m4611a(int i, String str) {
        C5607a c5607a = new C5607a("");
        c5607a.setErrorCode(i);
        c5607a.setLocationDetail(str);
        return c5607a;
    }

    /* JADX INFO: renamed from: b */
    public final void m4629b(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.f6977o = aMapLocationClientOption;
        new StringBuilder("option: ").append(this.f6977o.toString());
        this.f6972j.removeMessages(100);
        if (this.f6980w != this.f6977o.getGeoLanguage()) {
            synchronized (this.f6978p) {
                f6958a = null;
            }
        }
        this.f6980w = this.f6977o.getGeoLanguage();
    }

    /* JADX INFO: renamed from: a */
    public final void m4619a() {
        LocationManager locationManager = this.f6976n;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.f6981x;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((a) this.f6981x).m4639a();
                this.f6981x = null;
            }
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | removeUpdates error ").append(th.getMessage());
        }
        try {
            Handler handler = this.f6972j;
            if (handler != null) {
                handler.removeMessages(100);
            }
        } catch (Throwable unused) {
        }
        this.f6971i = 0;
        this.f6965c = 0L;
        this.f6974l = 0L;
        this.f6967e = 0;
        this.f6975m = 0;
        this.f6968f.m17329a();
    }

    /* JADX INFO: renamed from: f */
    public final void m4637f() {
        if (this.f6976n == null) {
            return;
        }
        try {
            this.f6979v = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.f6973k.getMainLooper();
            }
            this.f6965c = C5635i.m17762b();
            if (m4617b(this.f6976n)) {
                if (this.f6981x == null) {
                    this.f6981x = new a(this);
                }
                this.f6976n.requestLocationUpdates("network", this.f6977o.getInterval(), this.f6977o.getDeviceModeDistanceFilter(), this.f6981x, looperMyLooper);
            }
            if (m4615a(this.f6976n)) {
                try {
                    if (C5635i.m17741a() - f6960q >= 259200000) {
                        if (C5635i.m17774c(this.f6973k, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                            this.f6976n.sendExtraCommand(GeocodeSearch.GPS, "force_xtra_injection", null);
                            f6960q = C5635i.m17741a();
                            SharedPreferences.Editor editorM17725a = C5634h.m17725a(this.f6973k, "pref");
                            C5634h.m17731a(editorM17725a, "lagt", f6960q);
                            C5634h.m17728a(editorM17725a);
                        } else {
                            C5628b.m17647a(new Exception("n_alec"), "OPENSDK_CL", "rlu_n_alec");
                        }
                    }
                } catch (Throwable th) {
                    new StringBuilder("CoarseLocation | sendExtraCommand error: ").append(th.getMessage());
                }
                if (this.f6981x == null) {
                    this.f6981x = new a(this);
                }
                this.f6976n.requestLocationUpdates(GeocodeSearch.GPS, this.f6977o.getInterval(), this.f6977o.getDeviceModeDistanceFilter(), this.f6981x, looperMyLooper);
            }
            if (f6962s || f6964u) {
                m4621a(100, "系统返回定位结果超时#2002", this.f6977o.getHttpTimeOut());
            }
            if (f6962s || f6964u) {
                return;
            }
            m4621a(100, "系统定位当前不可用#2003", 0L);
        } catch (SecurityException e) {
            this.f6979v = false;
            C5633g.m17710a((String) null, 2121);
            m4621a(101, e.getMessage() + "#2004", 0L);
        } catch (Throwable th2) {
            new StringBuilder("CoarseLocation | requestLocationUpdates error: ").append(th2.getMessage());
            C5628b.m17647a(th2, "CoarseLocation", "requestLocationUpdates part2");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4615a(LocationManager locationManager) {
        try {
            if (f6961r) {
                return f6962s;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders != null && allProviders.size() > 0) {
                f6962s = allProviders.contains(GeocodeSearch.GPS);
            } else {
                f6962s = false;
            }
            f6961r = true;
            return f6962s;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            return f6962s;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4617b(LocationManager locationManager) {
        try {
            if (f6963t) {
                return f6964u;
            }
            boolean zIsProviderEnabled = locationManager.isProviderEnabled("network");
            f6964u = zIsProviderEnabled;
            f6963t = true;
            return zIsProviderEnabled;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            return f6964u;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4621a(int i, String str, long j) {
        try {
            if (this.f6972j != null) {
                Message messageObtain = Message.obtain();
                AMapLocation aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(20);
                aMapLocation.setLocationDetail(str);
                aMapLocation.setLocationType(11);
                messageObtain.obj = aMapLocation;
                messageObtain.what = i;
                this.f6972j.sendMessageDelayed(messageObtain, j);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4622a(Location location) {
        Boolean bool;
        Handler handler = this.f6972j;
        if (handler != null) {
            handler.removeMessages(100);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (C5635i.m17751a(aMapLocation)) {
                if (GeocodeSearch.GPS.equals(location.getProvider())) {
                    aMapLocation.setProvider("gps_coarse");
                } else {
                    aMapLocation.setProvider("network_coarse");
                }
                aMapLocation.setLocationType(11);
                if (!this.f6966d && C5635i.m17751a(aMapLocation)) {
                    C5633g.m17715b(this.f6973k, C5635i.m17762b() - this.f6965c, C5628b.m17648a(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.f6966d = true;
                }
                Boolean bool2 = Boolean.FALSE;
                try {
                    bool = (Boolean) C5631e.m17685a(location, "isFromMockProvider", new Object[0]);
                    try {
                        "CoarseLocation | isFromMock=".concat(String.valueOf(bool));
                    } catch (Throwable unused) {
                        bool2 = bool;
                        bool = bool2;
                    }
                } catch (Throwable unused2) {
                }
                if (bool.booleanValue()) {
                    aMapLocation.setMock(true);
                    aMapLocation.setTrustedLevel(4);
                    if (!this.f6977o.isMockEnable()) {
                        int i = this.f6975m;
                        if (i > 3) {
                            C5633g.m17710a((String) null, 2152);
                            aMapLocation.setErrorCode(15);
                            aMapLocation.setLocationDetail("CoarseLocation has been mocked!#2007");
                            aMapLocation.setLatitude(0.0d);
                            aMapLocation.setLongitude(0.0d);
                            aMapLocation.setAltitude(0.0d);
                            aMapLocation.setSpeed(0.0f);
                            aMapLocation.setAccuracy(0.0f);
                            aMapLocation.setBearing(0.0f);
                            aMapLocation.setExtras(null);
                            m4630c(aMapLocation);
                            return;
                        }
                        this.f6975m = i + 1;
                        return;
                    }
                } else {
                    this.f6975m = 0;
                }
                int iM4616b = m4616b(location);
                this.f6971i = iM4616b;
                aMapLocation.setSatellites(iM4616b);
                m4635e(aMapLocation);
                m4618g(aMapLocation);
                AMapLocation aMapLocationM4636f = m4636f(aMapLocation);
                m4624a(aMapLocationM4636f);
                m4628b(aMapLocationM4636f);
                synchronized (this.f6978p) {
                    m4625a(aMapLocationM4636f, f6958a);
                }
                m4630c(aMapLocationM4636f);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "CoarseLocation", "onLocationChanged");
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m4616b(Location location) {
        Bundle extras = location.getExtras();
        if (extras != null) {
            return extras.getInt("satellites");
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m4638g() {
        try {
            this.f6971i = 0;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4620a(int i) {
        if (i == 0) {
            try {
                this.f6971i = 0;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.g$a */
    /* JADX INFO: compiled from: CoarseLocation.java */
    public static class a implements LocationListener {

        /* JADX INFO: renamed from: a */
        public C3965g f6982a;

        public a(C3965g c3965g) {
            this.f6982a = c3965g;
        }

        /* JADX INFO: renamed from: a */
        public final void m4639a() {
            this.f6982a = null;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                C3965g c3965g = this.f6982a;
                if (c3965g != null) {
                    c3965g.m4622a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                C3965g c3965g = this.f6982a;
                if (c3965g != null) {
                    c3965g.m4638g();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
            GeocodeSearch.GPS.equalsIgnoreCase(str);
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
            try {
                C3965g c3965g = this.f6982a;
                if (c3965g != null) {
                    c3965g.m4620a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4624a(AMapLocation aMapLocation) {
        if (C5635i.m17751a(aMapLocation)) {
            this.f6967e++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4628b(AMapLocation aMapLocation) {
        if (C5635i.m17751a(aMapLocation) && this.f6972j != null) {
            long jM17762b = C5635i.m17762b();
            if (this.f6977o.getInterval() <= 8000 || jM17762b - this.f6974l > this.f6977o.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble("lat", aMapLocation.getLatitude());
                bundle.putDouble(C4902f.f15101D, aMapLocation.getLongitude());
                bundle.putFloat(BQCCameraParam.FOCUS_AREA_RADIUS, aMapLocation.getAccuracy());
                bundle.putLong("time", aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 102;
                synchronized (this.f6978p) {
                    try {
                        if (f6958a == null || C5635i.m17737a(aMapLocation, f6958a) > this.f6970h) {
                            this.f6972j.sendMessage(messageObtain);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4630c(AMapLocation aMapLocation) {
        if (this.f6977o.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) && this.f6977o.getDeviceModeDistanceFilter() > 0.0f) {
            m4633d(aMapLocation);
        } else if (C5635i.m17762b() - this.f6974l >= this.f6977o.getInterval() - 200) {
            this.f6974l = C5635i.m17762b();
            m4633d(aMapLocation);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4633d(AMapLocation aMapLocation) {
        if (this.f6972j != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 101;
            this.f6972j.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4635e(AMapLocation aMapLocation) {
        try {
            if (C5628b.m17648a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) && this.f6977o.isOffset()) {
                DPoint dPointM17668a = C5630d.m17668a(this.f6973k, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                aMapLocation.setLatitude(dPointM17668a.getLatitude());
                aMapLocation.setLongitude(dPointM17668a.getLongitude());
                aMapLocation.setOffset(this.f6977o.isOffset());
                aMapLocation.setCoordType(AMapLocation.COORD_TYPE_GCJ02);
                return;
            }
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType(AMapLocation.COORD_TYPE_WGS84);
        } catch (Throwable th) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType(AMapLocation.COORD_TYPE_WGS84);
            new StringBuilder("CoarseLocation | offset error: ").append(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public final AMapLocation m4636f(AMapLocation aMapLocation) {
        if (!C5635i.m17751a(aMapLocation) || this.f6967e < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.f6968f.m17327a(aMapLocation);
    }

    /* JADX INFO: renamed from: a */
    public final void m4623a(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.f6969g = bundle.getInt("I_MAX_GEO_DIS");
                this.f6970h = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                if (TextUtils.isEmpty(aMapLocation.getAdCode())) {
                    return;
                }
                synchronized (this.f6978p) {
                    f6958a = aMapLocation;
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "CoarseLocation", "setLastGeoLocation");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4625a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.f6977o.isNeedAddress() || C5635i.m17737a(aMapLocation, aMapLocation2) >= this.f6969g) {
            return;
        }
        C5628b.m17641a(aMapLocation, aMapLocation2);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public final int m4627b() {
        LocationManager locationManager = this.f6976n;
        if (locationManager == null || !m4615a(locationManager)) {
            return 1;
        }
        int i = Settings.Secure.getInt(this.f6973k.getContentResolver(), "location_mode", 0);
        if (i == 0) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return !this.f6979v ? 4 : 0;
    }

    /* JADX INFO: renamed from: g */
    public static void m4618g(AMapLocation aMapLocation) {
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
