package com.beizi.fusion;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.beizi.fusion.model.EnvInfo;
import com.beizi.fusion.model.RequestInfo;
import com.beizi.fusion.model.ResponseInfo;
import com.beizi.p235ad.model.BeiZiLocation;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.Iterator;

/* JADX INFO: renamed from: com.beizi.fusion.up */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6643up {

    /* JADX INFO: renamed from: q */
    private static C6643up f26650q;

    /* JADX INFO: renamed from: e */
    public String f26655e;

    /* JADX INFO: renamed from: f */
    public String f26656f;

    /* JADX INFO: renamed from: h */
    public long f26658h;

    /* JADX INFO: renamed from: i */
    private EnvInfo f26659i;

    /* JADX INFO: renamed from: j */
    private Context f26660j;

    /* JADX INFO: renamed from: k */
    private boolean f26661k;

    /* JADX INFO: renamed from: l */
    private boolean f26662l;

    /* JADX INFO: renamed from: m */
    private boolean f26663m;

    /* JADX INFO: renamed from: n */
    private long f26664n;

    /* JADX INFO: renamed from: o */
    private long f26665o;

    /* JADX INFO: renamed from: p */
    private int f26666p;

    /* JADX INFO: renamed from: a */
    private EnumC6430n7 f26651a = EnumC6430n7.NET_OTHER;

    /* JADX INFO: renamed from: b */
    private EnumC6386m7 f26652b = EnumC6386m7.ISP_OTHER;

    /* JADX INFO: renamed from: c */
    public boolean f26653c = true;

    /* JADX INFO: renamed from: d */
    private int f26654d = -1;

    /* JADX INFO: renamed from: g */
    public String f26657g = AMapLocation.COORD_TYPE_WGS84;

    private C6643up() {
        RequestInfo requestInfo;
        this.f26664n = 86400000L;
        Context contextM23874n = C6508q1.m23854i().m23874n();
        this.f26660j = contextM23874n;
        if (contextM23874n == null || (requestInfo = RequestInfo.getInstance(contextM23874n)) == null) {
            return;
        }
        if (!requestInfo.isInit) {
            requestInfo.init();
        }
        this.f26662l = C6508q1.m23854i().m23885z();
        this.f26663m = C6508q1.m23854i().m23883x();
        if (this.f26662l) {
            long locationFrequency = ResponseInfo.getInstance(this.f26660j).getLocationFrequency();
            if (locationFrequency > 0) {
                this.f26664n = locationFrequency;
            }
        }
        EnvInfo envInfo = requestInfo.getEnvInfo();
        this.f26659i = envInfo;
        if (envInfo == null || !"true".equals(envInfo.isIsVpn())) {
            return;
        }
        this.f26666p = 1;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C6643up m24807a() {
        try {
            if (f26650q == null) {
                synchronized (C6643up.class) {
                    try {
                        if (f26650q == null) {
                            f26650q = new C6643up();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26650q;
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m24808d() {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        }
        if (TextUtils.isEmpty(this.f26655e) && TextUtils.isEmpty(this.f26656f) && !this.f26661k) {
            this.f26661k = true;
            if (AbstractC6593t3.m24553a() == null || AbstractC6593t3.m24553a().mo24713c()) {
                Context contextM20093g = C6076b4.m20076j().m20093g();
                if (contextM20093g.checkCallingOrSelfPermission(C12995g.f54646g) == 0 || contextM20093g.checkCallingOrSelfPermission(C12995g.f54647h) == 0) {
                    if (this.f26665o == 0) {
                        this.f26665o = ((Long) AbstractC6236go.m21583a(this.f26660j, "LOCATION_TIME", (Object) 0L)).longValue();
                    }
                    if (this.f26665o > 0 && System.currentTimeMillis() - this.f26665o < this.f26664n) {
                        this.f26655e = (String) AbstractC6236go.m21583a(this.f26660j, "LOCATION_LONGITUDE", (Object) "");
                        this.f26656f = (String) AbstractC6236go.m21583a(this.f26660j, "LOCATION_LATITUDE", (Object) "");
                        this.f26658h = ((Long) AbstractC6236go.m21583a(this.f26660j, "LOCATION_TIMESTAMP", (Object) 0L)).longValue();
                        this.f26661k = false;
                        return;
                    }
                    LocationManager locationManager = (LocationManager) contextM20093g.getSystemService("location");
                    if (locationManager == null) {
                        m24809f();
                        this.f26661k = false;
                        return;
                    }
                    String bestProvider = locationManager.getBestProvider(new Criteria(), true);
                    if (TextUtils.isEmpty(bestProvider)) {
                        m24809f();
                        this.f26661k = false;
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.f26665o = jCurrentTimeMillis;
                    AbstractC6236go.m21587b(this.f26660j, "LOCATION_TIME", Long.valueOf(jCurrentTimeMillis));
                    Location lastKnownLocation = locationManager.getLastKnownLocation(bestProvider);
                    if (lastKnownLocation != null) {
                        this.f26655e = String.valueOf(lastKnownLocation.getLongitude());
                        this.f26656f = String.valueOf(lastKnownLocation.getLatitude());
                        this.f26658h = lastKnownLocation.getTime();
                        AbstractC6236go.m21587b(this.f26660j, "LOCATION_LONGITUDE", this.f26655e);
                        AbstractC6236go.m21587b(this.f26660j, "LOCATION_LATITUDE", this.f26656f);
                        AbstractC6236go.m21587b(this.f26660j, "LOCATION_TIMESTAMP", Long.valueOf(this.f26658h));
                    } else {
                        m24809f();
                    }
                } else {
                    m24809f();
                }
            } else {
                m24809f();
            }
            this.f26661k = false;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m24809f() {
        BeiZiLocation beiZiLocationMo24712b;
        if (AbstractC6593t3.m24553a() == null || (beiZiLocationMo24712b = AbstractC6593t3.m24553a().mo24712b()) == null) {
            return;
        }
        this.f26655e = beiZiLocationMo24712b.getLongitude();
        this.f26656f = beiZiLocationMo24712b.getLatitude();
        this.f26657g = beiZiLocationMo24712b.getType();
        this.f26658h = beiZiLocationMo24712b.getTime();
    }

    /* JADX INFO: renamed from: b */
    public int m24810b() {
        return this.f26666p;
    }

    /* JADX INFO: renamed from: c */
    public EnumC6386m7 m24811c() {
        EnumC6386m7 enumC6386m7 = this.f26652b;
        EnumC6386m7 enumC6386m72 = EnumC6386m7.ISP_OTHER;
        if (enumC6386m7 == enumC6386m72) {
            EnvInfo envInfo = this.f26659i;
            if (envInfo != null) {
                String isp = envInfo.getIsp();
                if ("0".equals(isp)) {
                    this.f26652b = EnumC6386m7.ISP_UNKNOWN;
                } else if ("1".equals(isp)) {
                    this.f26652b = EnumC6386m7.ISP_CN_MOBILE;
                } else if ("2".equals(isp)) {
                    this.f26652b = EnumC6386m7.ISP_CN_UNICOM;
                } else if ("3".equals(isp)) {
                    this.f26652b = EnumC6386m7.ISP_CN_TEL;
                }
            } else if (enumC6386m7 == enumC6386m72) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) C6076b4.m20076j().f23185u.getSystemService("phone");
                    if (telephonyManager != null && 5 == telephonyManager.getSimState()) {
                        String simOperator = telephonyManager.getSimOperator();
                        if (simOperator == null) {
                            this.f26652b = EnumC6386m7.ISP_UNKNOWN;
                        } else if (simOperator.equals("46000") || simOperator.equals("46002") || simOperator.equals("46007")) {
                            this.f26652b = EnumC6386m7.ISP_CN_MOBILE;
                        } else if (simOperator.equals("46001")) {
                            this.f26652b = EnumC6386m7.ISP_CN_UNICOM;
                        } else if (simOperator.equals("46003")) {
                            this.f26652b = EnumC6386m7.ISP_CN_TEL;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return this.f26652b;
    }

    /* JADX INFO: renamed from: e */
    public EnumC6430n7 m24812e() {
        EnumC6430n7 enumC6430n7 = this.f26651a;
        EnumC6430n7 enumC6430n72 = EnumC6430n7.NET_OTHER;
        if (enumC6430n7 == enumC6430n72) {
            EnvInfo envInfo = this.f26659i;
            if (envInfo != null) {
                String net = envInfo.getNet();
                if ("1".equals(net)) {
                    this.f26651a = EnumC6430n7.NET_3G;
                } else if ("2".equals(net)) {
                    this.f26651a = EnumC6430n7.NET_4G;
                } else if ("3".equals(net)) {
                    this.f26651a = EnumC6430n7.NET_5G;
                } else if ("4".equals(net)) {
                    this.f26651a = EnumC6430n7.NET_WIFI;
                } else if ("5".equals(net)) {
                    this.f26651a = enumC6430n72;
                } else if ("6".equals(net)) {
                    this.f26651a = EnumC6430n7.NET_2G;
                }
            } else {
                this.f26651a = AbstractC6671vp.m25123a(C6076b4.m20076j().f23185u);
            }
        }
        return this.f26651a;
    }

    /* JADX INFO: renamed from: g */
    public void m24813g() {
        Location lastKnownLocation;
        try {
            if (TextUtils.isEmpty(this.f26655e) && TextUtils.isEmpty(this.f26656f) && !this.f26661k) {
                if (this.f26662l) {
                    m24808d();
                    return;
                }
                this.f26661k = true;
                if (AbstractC6593t3.m24553a() != null && !AbstractC6593t3.m24553a().mo24713c()) {
                    m24809f();
                    return;
                }
                Context contextM20093g = C6076b4.m20076j().m20093g();
                boolean z = contextM20093g.checkCallingOrSelfPermission(C12995g.f54646g) == 0;
                boolean z2 = contextM20093g.checkCallingOrSelfPermission(C12995g.f54647h) == 0;
                if (!z && !z2) {
                    m24809f();
                    return;
                }
                LocationManager locationManager = (LocationManager) contextM20093g.getSystemService("location");
                if (locationManager == null) {
                    this.f26661k = false;
                    m24809f();
                    return;
                }
                Location location = null;
                if (this.f26663m) {
                    String bestProvider = locationManager.getBestProvider(new Criteria(), true);
                    if (!TextUtils.isEmpty(bestProvider)) {
                        lastKnownLocation = locationManager.getLastKnownLocation(bestProvider);
                    } else if (z) {
                        lastKnownLocation = locationManager.getLastKnownLocation(GeocodeSearch.GPS);
                    } else if (z2) {
                        lastKnownLocation = locationManager.getLastKnownLocation("network");
                    }
                    location = lastKnownLocation;
                } else {
                    Iterator<String> it = locationManager.getProviders(true).iterator();
                    while (it.hasNext()) {
                        Location lastKnownLocation2 = locationManager.getLastKnownLocation(it.next());
                        if (lastKnownLocation2 != null && (location == null || (lastKnownLocation2.getTime() > 0 && location.getTime() > 0 && lastKnownLocation2.getTime() > location.getTime()))) {
                            location = lastKnownLocation2;
                        }
                    }
                    this.f26661k = false;
                }
                if (location == null) {
                    m24809f();
                    return;
                }
                this.f26655e = String.valueOf(location.getLongitude());
                this.f26656f = String.valueOf(location.getLatitude());
                this.f26658h = location.getTime();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
