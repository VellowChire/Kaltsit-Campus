package com.autonavi.aps.amapapi;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import com.amap.api.col.p0933l.C3944ff;
import com.amap.api.col.p0933l.C3946fh;
import com.amap.api.col.p0933l.C3948fj;
import com.amap.api.col.p0933l.C3957fs;
import com.amap.api.col.p0933l.C3987gv;
import com.amap.api.col.p0933l.C4021ib;
import com.amap.api.col.p0933l.C4089kp;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.aps.amapapi.filters.C5606a;
import com.autonavi.aps.amapapi.model.C5607a;
import com.autonavi.aps.amapapi.restruct.C5609b;
import com.autonavi.aps.amapapi.restruct.C5611d;
import com.autonavi.aps.amapapi.restruct.C5612e;
import com.autonavi.aps.amapapi.restruct.C5613f;
import com.autonavi.aps.amapapi.restruct.C5614g;
import com.autonavi.aps.amapapi.restruct.C5616i;
import com.autonavi.aps.amapapi.security.C5617a;
import com.autonavi.aps.amapapi.storage.C5618a;
import com.autonavi.aps.amapapi.trans.C5621a;
import com.autonavi.aps.amapapi.trans.C5623c;
import com.autonavi.aps.amapapi.trans.C5624d;
import com.autonavi.aps.amapapi.trans.C5625e;
import com.autonavi.aps.amapapi.trans.C5626f;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5631e;
import com.autonavi.aps.amapapi.utils.C5633g;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.b */
/* JADX INFO: compiled from: Aps.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public final class C5602b {

    /* JADX INFO: renamed from: C */
    static int f20486C = -1;

    /* JADX INFO: renamed from: M */
    private static boolean f20489M = false;

    /* JADX INFO: renamed from: H */
    boolean f20495H;

    /* JADX INFO: renamed from: P */
    private Handler f20502P;

    /* JADX INFO: renamed from: Q */
    private C5614g f20503Q;

    /* JADX INFO: renamed from: R */
    private String f20504R;

    /* JADX INFO: renamed from: T */
    private C5603c f20505T;

    /* JADX INFO: renamed from: F */
    public static String[] f20487F = {C12995g.f54647h, C12995g.f54646g};

    /* JADX INFO: renamed from: G */
    public static String f20488G = "android.permission.ACCESS_BACKGROUND_LOCATION";

    /* JADX INFO: renamed from: S */
    private static volatile boolean f20490S = false;

    /* JADX INFO: renamed from: a */
    Context f20506a = null;

    /* JADX INFO: renamed from: b */
    ConnectivityManager f20507b = null;

    /* JADX INFO: renamed from: c */
    C5616i f20508c = null;

    /* JADX INFO: renamed from: d */
    C5612e f20509d = null;

    /* JADX INFO: renamed from: e */
    C5618a f20510e = null;

    /* JADX INFO: renamed from: f */
    C5625e f20511f = null;

    /* JADX INFO: renamed from: g */
    ArrayList<C4089kp> f20512g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    a f20513h = null;

    /* JADX INFO: renamed from: i */
    AMapLocationClientOption f20514i = new AMapLocationClientOption();

    /* JADX INFO: renamed from: j */
    C5607a f20515j = null;

    /* JADX INFO: renamed from: k */
    long f20516k = 0;

    /* JADX INFO: renamed from: K */
    private int f20498K = 0;

    /* JADX INFO: renamed from: l */
    C5626f f20517l = null;

    /* JADX INFO: renamed from: m */
    boolean f20518m = false;

    /* JADX INFO: renamed from: L */
    private String f20499L = null;

    /* JADX INFO: renamed from: n */
    C5623c f20519n = null;

    /* JADX INFO: renamed from: o */
    StringBuilder f20520o = new StringBuilder();

    /* JADX INFO: renamed from: p */
    boolean f20521p = true;

    /* JADX INFO: renamed from: q */
    boolean f20522q = true;

    /* JADX INFO: renamed from: r */
    AMapLocationClientOption.GeoLanguage f20523r = AMapLocationClientOption.GeoLanguage.DEFAULT;

    /* JADX INFO: renamed from: s */
    boolean f20524s = true;

    /* JADX INFO: renamed from: t */
    boolean f20525t = false;

    /* JADX INFO: renamed from: u */
    WifiInfo f20526u = null;

    /* JADX INFO: renamed from: v */
    boolean f20527v = true;

    /* JADX INFO: renamed from: N */
    private String f20500N = null;

    /* JADX INFO: renamed from: w */
    StringBuilder f20528w = null;

    /* JADX INFO: renamed from: x */
    boolean f20529x = false;

    /* JADX INFO: renamed from: y */
    public boolean f20530y = false;

    /* JADX INFO: renamed from: z */
    int f20531z = 12;

    /* JADX INFO: renamed from: O */
    private boolean f20501O = true;

    /* JADX INFO: renamed from: A */
    C5609b f20491A = null;

    /* JADX INFO: renamed from: B */
    boolean f20492B = false;

    /* JADX INFO: renamed from: D */
    C5606a f20493D = null;

    /* JADX INFO: renamed from: E */
    String f20494E = null;

    /* JADX INFO: renamed from: I */
    IntentFilter f20496I = null;

    /* JADX INFO: renamed from: J */
    LocationManager f20497J = null;

    public C5602b(boolean z) {
        this.f20495H = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m17278a(Handler handler) {
        this.f20502P = handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m17277a(Context context) {
        try {
            if (this.f20506a != null) {
                return;
            }
            this.f20493D = new C5606a();
            Context applicationContext = context.getApplicationContext();
            this.f20506a = applicationContext;
            C5635i.m17764b(applicationContext);
            if (this.f20508c == null) {
                this.f20508c = new C5616i(this.f20506a, (WifiManager) C5635i.m17742a(this.f20506a, UtilityImpl.NET_TYPE_WIFI), this.f20502P);
            }
            if (this.f20509d == null) {
                this.f20509d = new C5612e(this.f20506a, this.f20502P);
            }
            this.f20503Q = new C5614g(context, this.f20502P);
            if (this.f20510e == null) {
                this.f20510e = new C5618a();
            }
            if (this.f20511f == null) {
                this.f20511f = new C5625e();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            C5628b.m17647a(th, "Aps", "initBase");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17276a() {
        C5612e c5612e = this.f20509d;
        if (c5612e != null) {
            c5612e.m17425b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17282b() {
        this.f20519n = C5623c.m17573a(this.f20506a);
        m17261i();
        if (this.f20507b == null) {
            this.f20507b = (ConnectivityManager) C5635i.m17742a(this.f20506a, "connectivity");
        }
        if (this.f20517l == null) {
            this.f20517l = new C5626f();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m17261i() {
        if (this.f20519n != null) {
            try {
                if (this.f20514i == null) {
                    this.f20514i = new AMapLocationClientOption();
                }
                this.f20519n.m17577a(this.f20514i.getHttpTimeOut(), this.f20514i.getLocationProtocol().equals(AMapLocationClientOption.AMapLocationProtocol.HTTPS), m17262j());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.autonavi.aps.amapapi.b$1, reason: invalid class name */
    /* JADX INFO: compiled from: Aps.java */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f20532a;

        static {
            int[] iArr = new int[AMapLocationClientOption.GeoLanguage.values().length];
            f20532a = iArr;
            try {
                iArr[AMapLocationClientOption.GeoLanguage.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20532a[AMapLocationClientOption.GeoLanguage.ZH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20532a[AMapLocationClientOption.GeoLanguage.EN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private int m17262j() {
        int i;
        if (this.f20514i.getGeoLanguage() == null || (i = AnonymousClass1.f20532a[this.f20514i.getGeoLanguage().ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m17285c() {
        if (this.f20491A == null) {
            this.f20491A = new C5609b(this.f20506a);
        }
        m17264l();
        this.f20508c.m17489b(false);
        this.f20512g = this.f20508c.m17493e();
        this.f20509d.m17424a(false, m17268p());
        this.f20510e.m17531a(this.f20506a);
        m17257b(this.f20506a);
        this.f20530y = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m17280a(AMapLocationClientOption aMapLocationClientOption) {
        this.f20514i = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.f20514i = new AMapLocationClientOption();
        }
        C5616i c5616i = this.f20508c;
        if (c5616i != null) {
            this.f20514i.isWifiActiveScan();
            c5616i.m17487a(this.f20514i.isWifiScan(), this.f20514i.isMockEnable(), AMapLocationClientOption.isOpenAlwaysScanWifi(), aMapLocationClientOption.getScanWifiInterval());
        }
        m17261i();
        C5618a c5618a = this.f20510e;
        if (c5618a != null) {
            c5618a.m17532a(this.f20514i);
        }
        C5625e c5625e = this.f20511f;
        if (c5625e != null) {
            c5625e.m17596a(this.f20514i);
        }
        m17263k();
    }

    /* JADX INFO: renamed from: k */
    private void m17263k() {
        boolean zIsNeedAddress;
        boolean z;
        boolean zIsOffset;
        AMapLocationClientOption.GeoLanguage geoLanguage = AMapLocationClientOption.GeoLanguage.DEFAULT;
        boolean zIsLocationCacheEnable = true;
        try {
            geoLanguage = this.f20514i.getGeoLanguage();
            zIsNeedAddress = this.f20514i.isNeedAddress();
            try {
                zIsOffset = this.f20514i.isOffset();
            } catch (Throwable unused) {
                z = true;
            }
        } catch (Throwable unused2) {
            zIsNeedAddress = true;
            z = true;
        }
        try {
            zIsLocationCacheEnable = this.f20514i.isLocationCacheEnable();
            this.f20525t = this.f20514i.isOnceLocationLatest();
            this.f20492B = this.f20514i.isSensorEnable();
            if (zIsOffset != this.f20522q || zIsNeedAddress != this.f20521p || zIsLocationCacheEnable != this.f20524s || geoLanguage != this.f20523r) {
                m17270r();
            }
        } catch (Throwable unused3) {
            z = zIsLocationCacheEnable;
            zIsLocationCacheEnable = zIsOffset;
            boolean z2 = z;
            zIsOffset = zIsLocationCacheEnable;
            zIsLocationCacheEnable = z2;
        }
        this.f20522q = zIsOffset;
        this.f20521p = zIsNeedAddress;
        this.f20524s = zIsLocationCacheEnable;
        this.f20523r = geoLanguage;
    }

    /* JADX INFO: renamed from: d */
    public final void m17286d() {
        if (this.f20520o.length() > 0) {
            StringBuilder sb = this.f20520o;
            sb.delete(0, sb.length());
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m17272a(C5601a c5601a) throws Throwable {
        C5609b c5609b;
        m17286d();
        c5601a.m17245e("conitue");
        if (this.f20506a == null) {
            c5601a.m17247f("#0101");
            this.f20520o.append("context is null#0101");
            return m17252a(1, this.f20520o.toString());
        }
        int i = this.f20498K + 1;
        this.f20498K = i;
        if (i == 1) {
            m17267o();
        }
        if (m17255a(this.f20516k) && C5635i.m17752a(this.f20515j)) {
            if (this.f20524s && C5627a.m17609a(this.f20515j.getTime())) {
                this.f20515j.setLocationType(2);
            }
            return this.f20515j;
        }
        C5609b c5609b2 = this.f20491A;
        if (c5609b2 != null) {
            if (this.f20492B) {
                c5609b2.m17383a();
            } else {
                c5609b2.m17384b();
            }
        }
        try {
            this.f20508c.m17489b(this.f20514i.isOnceLocationLatest() || !this.f20514i.isOnceLocation());
            this.f20512g = this.f20508c.m17493e();
        } catch (Throwable th) {
            C5628b.m17647a(th, "Aps", "getLocation getScanResultsParam");
        }
        try {
            this.f20509d.m17424a(false, m17268p());
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "Aps", "getLocation getCgiListParam");
        }
        String strM17258c = m17258c(c5601a);
        this.f20500N = strM17258c;
        if (TextUtils.isEmpty(strM17258c)) {
            return m17252a(this.f20531z, this.f20520o.toString());
        }
        this.f20528w = m17254a(this.f20528w);
        if (this.f20508c.m17502n()) {
            C5607a c5607aM17252a = m17252a(15, "networkLocation has been mocked!#1502");
            c5601a.m17247f("#1502");
            c5607aM17252a.setMock(true);
            c5607aM17252a.setTrustedLevel(4);
            return c5607aM17252a;
        }
        C5607a c5607aM17529a = this.f20510e.m17529a(this.f20509d, m17266n(), this.f20515j, this.f20508c, this.f20528w, this.f20500N, this.f20506a, false);
        if (C5635i.m17752a(c5607aM17529a)) {
            c5607aM17529a.setTrustedLevel(2);
            m17260d(c5607aM17529a);
        } else {
            c5607aM17529a = m17256b(true, c5601a);
            if (C5635i.m17752a(c5607aM17529a)) {
                c5607aM17529a.m17346e(AtomString.ATOM_new);
                this.f20510e.m17534a(this.f20528w.toString());
                this.f20510e.m17533a(this.f20509d.m17428e());
                m17260d(c5607aM17529a);
            } else {
                C5607a c5607aM17529a2 = this.f20510e.m17529a(this.f20509d, false, this.f20515j, this.f20508c, this.f20528w, this.f20500N, this.f20506a, true);
                if (C5635i.m17752a(c5607aM17529a2)) {
                    c5601a.m17247f("#0001");
                    c5607aM17529a2.setTrustedLevel(2);
                    m17260d(c5607aM17529a2);
                    c5607aM17529a = c5607aM17529a2;
                }
            }
        }
        try {
            if (this.f20508c != null && c5607aM17529a != null) {
                long jM17472b = C5616i.m17472b();
                if (jM17472b <= 15) {
                    c5607aM17529a.setTrustedLevel(1);
                } else if (jM17472b <= 120) {
                    c5607aM17529a.setTrustedLevel(2);
                } else if (jM17472b <= 600) {
                    c5607aM17529a.setTrustedLevel(3);
                } else {
                    c5607aM17529a.setTrustedLevel(4);
                }
            }
        } catch (Throwable unused) {
        }
        this.f20510e.m17535a(this.f20500N, this.f20528w, c5607aM17529a, this.f20506a, true);
        C5635i.m17752a(c5607aM17529a);
        StringBuilder sb = this.f20528w;
        sb.delete(0, sb.length());
        if (c5607aM17529a != null) {
            if (this.f20492B && (c5609b = this.f20491A) != null) {
                c5607aM17529a.setAltitude(c5609b.m17385c());
                c5607aM17529a.setBearing(this.f20491A.m17386d());
                c5607aM17529a.setSpeed((float) this.f20491A.m17387e());
            } else {
                c5607aM17529a.setAltitude(0.0d);
                c5607aM17529a.setBearing(0.0f);
                c5607aM17529a.setSpeed(0.0f);
            }
        }
        m17260d(c5607aM17529a);
        return this.f20515j;
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m17273a(C5607a c5607a) {
        this.f20493D.m17330a(this.f20524s);
        return this.f20493D.m17328a(c5607a);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: e */
    public final void m17287e() {
        a aVar;
        this.f20494E = null;
        this.f20529x = false;
        this.f20530y = false;
        C5618a c5618a = this.f20510e;
        if (c5618a != null) {
            c5618a.m17536b(this.f20506a);
        }
        C5606a c5606a = this.f20493D;
        if (c5606a != null) {
            c5606a.m17329a();
        }
        if (this.f20511f != null) {
            this.f20511f = null;
        }
        C5614g c5614g = this.f20503Q;
        if (c5614g != null) {
            c5614g.m17465a(this.f20495H);
        }
        try {
            Context context = this.f20506a;
            if (context != null && (aVar = this.f20513h) != null) {
                context.unregisterReceiver(aVar);
            }
        } finally {
            try {
            } finally {
            }
        }
        C5612e c5612e = this.f20509d;
        if (c5612e != null) {
            c5612e.m17423a(this.f20495H);
        }
        C5616i c5616i = this.f20508c;
        if (c5616i != null) {
            c5616i.m17491c(this.f20495H);
        }
        ArrayList<C4089kp> arrayList = this.f20512g;
        if (arrayList != null) {
            arrayList.clear();
        }
        C5609b c5609b = this.f20491A;
        if (c5609b != null) {
            c5609b.m17388f();
        }
        this.f20515j = null;
        this.f20506a = null;
        this.f20528w = null;
        this.f20497J = null;
    }

    /* JADX INFO: renamed from: l */
    private void m17264l() {
        try {
            if (this.f20513h == null) {
                this.f20513h = new a();
            }
            if (this.f20496I == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.f20496I = intentFilter;
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                this.f20496I.addAction("android.net.wifi.SCAN_RESULTS");
            }
            this.f20506a.registerReceiver(this.f20513h, this.f20496I);
        } catch (Throwable th) {
            C5628b.m17647a(th, "Aps", "initBroadcastListener");
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m17255a(long j) {
        if (!this.f20501O) {
            this.f20501O = true;
            return false;
        }
        if (C5635i.m17762b() - j < 800) {
            return (C5635i.m17752a(this.f20515j) ? C5635i.m17741a() - this.f20515j.getTime() : 0L) <= 10000;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private String m17258c(C5601a c5601a) {
        int iM17431h = this.f20509d.m17431h();
        C5611d c5611dM17428e = this.f20509d.m17428e();
        C5611d c5611dM17429f = this.f20509d.m17429f();
        ArrayList<C4089kp> arrayList = this.f20512g;
        boolean z = arrayList == null || arrayList.isEmpty();
        String string = "";
        if (c5611dM17428e == null && c5611dM17429f == null && z) {
            if (this.f20507b == null) {
                this.f20507b = (ConnectivityManager) C5635i.m17742a(this.f20506a, "connectivity");
            }
            if (C5635i.m17771c() >= 31) {
                if (C5635i.m17748a(this.f20506a) && !this.f20508c.m17500l()) {
                    this.f20531z = 18;
                    this.f20520o.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1802");
                    C5633g.m17710a((String) null, 2132);
                    c5601a.m17247f("#1802");
                    return "";
                }
            } else if (C5635i.m17748a(this.f20506a) && !this.f20508c.m17499k()) {
                this.f20531z = 18;
                this.f20520o.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1801");
                C5633g.m17710a((String) null, 2132);
                c5601a.m17247f("#1801");
                return "";
            }
            if (C5635i.m17771c() >= 28) {
                if (this.f20497J == null) {
                    this.f20497J = (LocationManager) this.f20506a.getApplicationContext().getSystemService("location");
                }
                if (!((Boolean) C5631e.m17685a(this.f20497J, "isLocationEnabled", new Object[0])).booleanValue()) {
                    this.f20531z = 12;
                    this.f20520o.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                    c5601a.m17247f("#1206");
                    C5633g.m17710a((String) null, 2121);
                    return "";
                }
            }
            if (!C5635i.m17781e(this.f20506a)) {
                this.f20531z = 12;
                this.f20520o.append("定位权限被禁用,请授予应用定位权限#1201");
                c5601a.m17247f("#1201");
                C5633g.m17710a((String) null, 2121);
                return "";
            }
            if (C5635i.m17771c() >= 24 && C5635i.m17771c() < 28 && Settings.Secure.getInt(this.f20506a.getContentResolver(), "location_mode", 0) == 0) {
                this.f20531z = 12;
                c5601a.m17247f("#1206");
                this.f20520o.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                C5633g.m17710a((String) null, 2121);
                return "";
            }
            String strM17434k = this.f20509d.m17434k();
            String strM17492d = this.f20508c.m17492d();
            if (this.f20508c.m17488a(this.f20507b) && strM17492d != null) {
                this.f20531z = 12;
                c5601a.m17247f("#1202");
                this.f20520o.append("获取基站与获取WIFI的权限都被禁用，请在安全软件中打开应用的定位权限#1202");
                C5633g.m17710a((String) null, 2121);
                return "";
            }
            if (strM17434k != null) {
                this.f20531z = 12;
                if (!this.f20508c.m17499k()) {
                    c5601a.m17247f("#1204");
                    this.f20520o.append("WIFI开关关闭，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限或者打开WIFI开关#1204");
                } else {
                    c5601a.m17247f("#1205");
                    this.f20520o.append("获取的WIFI列表为空，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限#1205");
                }
                C5633g.m17710a((String) null, 2121);
                return "";
            }
            if (!this.f20508c.m17499k() && !this.f20509d.m17437n()) {
                this.f20531z = 19;
                c5601a.m17247f("#1901");
                this.f20520o.append("没有检查到SIM卡，并且WIFI开关关闭，请打开WIFI开关或者插入SIM卡#1901");
                C5633g.m17710a((String) null, 2133);
                return "";
            }
            if (!this.f20508c.m17499k()) {
                c5601a.m17247f("#1301");
                this.f20520o.append("获取到的基站为空，并且关闭了WIFI开关，请您打开WIFI开关再发起定位#1301");
            } else {
                c5601a.m17247f("#1302");
                if (this.f20508c.m17490c() != null) {
                    this.f20520o.append("获取到的基站和WIFI信息均为空，请检查是否授予APP定位权限");
                    if (!C5635i.m17783f(this.f20506a)) {
                        this.f20520o.append("或后台运行没有后台定位权限");
                    }
                    this.f20520o.append("#1302");
                } else {
                    this.f20520o.append("获取到的基站和WIFI信息均为空，请移动到有WIFI的区域，若确定当前区域有WIFI，请检查是否授予APP定位权限");
                    if (!C5635i.m17783f(this.f20506a)) {
                        this.f20520o.append("或后台运行没有后台定位权限");
                    }
                    this.f20520o.append("#1302");
                }
            }
            this.f20531z = 13;
            C5633g.m17710a((String) null, 2131);
            return "";
        }
        WifiInfo wifiInfoM17501m = this.f20508c.m17501m();
        this.f20526u = wifiInfoM17501m;
        this.f20527v = C5616i.m17471a(wifiInfoM17501m);
        String str = "cgiwifi";
        if (iM17431h == 0) {
            boolean z2 = !this.f20512g.isEmpty() || this.f20527v;
            boolean z3 = c5611dM17429f != null;
            if (!z3) {
                if (this.f20527v && this.f20512g.isEmpty()) {
                    this.f20531z = 2;
                    c5601a.m17247f("#0201");
                    this.f20520o.append("当前基站为伪基站，并且WIFI权限被禁用，请在安全软件中打开应用的定位权限#0201");
                    C5633g.m17710a((String) null, 2021);
                    return "";
                }
                if (this.f20512g.size() == 1) {
                    this.f20531z = 2;
                    if (!this.f20527v) {
                        c5601a.m17247f("#0202");
                        this.f20520o.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                        C5633g.m17710a((String) null, GLMapStaticValue.MAP_PARAMETERNAME_CLEAR_INDOORBUILDING_LAST);
                        return "";
                    }
                    if (this.f20512g.get(0).f7634h) {
                        c5601a.m17247f("#0202");
                        this.f20520o.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                        C5633g.m17710a((String) null, 2021);
                        return "";
                    }
                }
            }
            String str2 = String.format(Locale.US, "#%s#", "network");
            if (z3) {
                StringBuilder sb = new StringBuilder();
                sb.append(c5611dM17429f.m17393b());
                if (this.f20512g.isEmpty() && !this.f20527v) {
                    str = "cgi";
                }
                sb.append("network");
                sb.append("#");
                sb.append(str);
                string = sb.toString();
            } else if (z2) {
                string = str2 + UtilityImpl.NET_TYPE_WIFI;
            } else {
                this.f20531z = 2;
                if (!this.f20508c.m17499k()) {
                    c5601a.m17247f("#0203");
                    this.f20520o.append("当前基站为伪基站,并且关闭了WIFI开关，请在设置中打开WIFI开关#0203");
                } else {
                    c5601a.m17247f("#0204");
                    this.f20520o.append("当前基站为伪基站,并且没有搜索到WIFI，请移动到WIFI比较丰富的区域#0204");
                }
                C5633g.m17710a((String) null, GLMapStaticValue.MAP_PARAMETERNAME_CLEAR_INDOORBUILDING_LAST);
            }
        } else if (iM17431h != 1) {
            if (iM17431h != 2) {
                this.f20531z = 11;
                C5633g.m17710a((String) null, 2111);
                c5601a.m17247f("#1101");
                this.f20520o.append("get cgi failure#1101");
            } else if (c5611dM17428e != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(c5611dM17428e.f20618a);
                sb2.append("#");
                sb2.append(c5611dM17428e.f20619b);
                sb2.append("#");
                sb2.append(c5611dM17428e.f20625h);
                sb2.append("#");
                sb2.append(c5611dM17428e.f20626i);
                sb2.append("#");
                sb2.append(c5611dM17428e.f20627j);
                sb2.append("#");
                sb2.append("network");
                sb2.append("#");
                if (this.f20512g.isEmpty() && !this.f20527v) {
                    str = "cgi";
                }
                sb2.append(str);
                string = sb2.toString();
            }
        } else if (c5611dM17428e != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(c5611dM17428e.f20618a);
            sb3.append("#");
            sb3.append(c5611dM17428e.f20619b);
            sb3.append("#");
            sb3.append(c5611dM17428e.f20620c);
            sb3.append("#");
            sb3.append(c5611dM17428e.f20621d);
            sb3.append("#");
            sb3.append("network");
            sb3.append("#");
            if (this.f20512g.isEmpty() && !this.f20527v) {
                str = "cgi";
            }
            sb3.append(str);
            string = sb3.toString();
        }
        if (TextUtils.isEmpty(string)) {
            return string;
        }
        if (!string.startsWith("#")) {
            string = "#" + string;
        }
        return C5635i.m17780e() + string;
    }

    /* JADX INFO: renamed from: a */
    private StringBuilder m17254a(StringBuilder sb) {
        if (sb == null) {
            sb = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        sb.append(this.f20509d.m17436m());
        sb.append(this.f20508c.m17503o());
        return sb;
    }

    /* JADX INFO: renamed from: m */
    private byte[] m17265m() throws Throwable {
        if (this.f20517l == null) {
            this.f20517l = new C5626f();
        }
        if (this.f20514i == null) {
            this.f20514i = new AMapLocationClientOption();
        }
        this.f20517l.m17602a(this.f20506a, this.f20514i.isNeedAddress(), this.f20514i.isOffset(), this.f20509d, this.f20508c, this.f20507b, this.f20494E, this.f20503Q);
        return this.f20517l.m17603a();
    }

    /* JADX INFO: renamed from: com.autonavi.aps.amapapi.b$a */
    /* JADX INFO: compiled from: Aps.java */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C5616i c5616i;
            C5616i c5616i2;
            if (context == null || intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                    C5616i c5616i3 = C5602b.this.f20508c;
                    if (c5616i3 != null) {
                        c5616i3.m17497i();
                    }
                    try {
                        if (intent.getExtras() == null || !intent.getExtras().getBoolean("resultsUpdated", true) || (c5616i2 = C5602b.this.f20508c) == null) {
                            return;
                        }
                        c5616i2.m17496h();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                if (!action.equals("android.net.wifi.WIFI_STATE_CHANGED") || (c5616i = C5602b.this.f20508c) == null) {
                    return;
                }
                c5616i.m17498j();
            } catch (Throwable th) {
                C5628b.m17647a(th, "Aps", "onReceive");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private C5607a m17253a(C5607a c5607a, C4021ib c4021ib, C5601a c5601a) {
        if (c4021ib != null) {
            try {
                byte[] bArr = c4021ib.f7381a;
                if (bArr != null && bArr.length != 0) {
                    C5625e c5625e = new C5625e();
                    String str = new String(c4021ib.f7381a, "UTF-8");
                    if (str.contains("\"status\":\"0\"")) {
                        C5607a c5607aM17595a = c5625e.m17595a(str, this.f20506a, c4021ib, c5601a);
                        c5607aM17595a.m17352h(this.f20528w.toString());
                        return c5607aM17595a;
                    }
                    if (!str.contains("</body></html>")) {
                        return null;
                    }
                    c5607a.setErrorCode(5);
                    C5616i c5616i = this.f20508c;
                    if (c5616i != null && c5616i.m17488a(this.f20507b)) {
                        c5601a.m17247f("#0501");
                        this.f20520o.append("您连接的是一个需要登录的网络，请确认已经登入网络#0501");
                        C5633g.m17710a((String) null, 2051);
                    } else {
                        c5601a.m17247f("#0502");
                        this.f20520o.append("请求可能被劫持了#0502");
                        C5633g.m17710a((String) null, 2052);
                    }
                    c5607a.setLocationDetail(this.f20520o.toString());
                    return c5607a;
                }
            } catch (Throwable th) {
                c5607a.setErrorCode(4);
                C5628b.m17647a(th, "Aps", "checkResponseEntity");
                c5601a.m17247f("#0403");
                this.f20520o.append("check response exception ex is" + th.getMessage() + "#0403");
                c5607a.setLocationDetail(this.f20520o.toString());
                return c5607a;
            }
        }
        c5607a.setErrorCode(4);
        this.f20520o.append("网络异常,请求异常#0403");
        c5601a.m17247f("#0403");
        c5607a.m17352h(this.f20528w.toString());
        c5607a.setLocationDetail(this.f20520o.toString());
        if (c4021ib != null) {
            C5633g.m17710a(c4021ib.f7384d, 2041);
        }
        return c5607a;
    }

    /* JADX INFO: renamed from: c */
    private static void m17259c(C5607a c5607a) {
        if (c5607a.getErrorCode() == 0 && c5607a.getLocationType() == 0) {
            if ("-5".equals(c5607a.m17343d()) || "1".equals(c5607a.m17343d()) || "2".equals(c5607a.m17343d()) || AgooConstants.ACK_PACK_NOBIND.equals(c5607a.m17343d()) || AgooConstants.REPORT_NOT_ENCRYPT.equals(c5607a.m17343d()) || BiddingConst.ADN_ID.OTHER.equals(c5607a.m17343d())) {
                c5607a.setLocationType(5);
            } else {
                c5607a.setLocationType(6);
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    private C5607a m17256b(boolean z, C5601a c5601a) {
        String str;
        try {
            if (TextUtils.isEmpty(this.f20504R)) {
                this.f20504R = C3957fs.m4539b(C3948fj.m4391a(this.f20506a) + SymbolExpUtil.SYMBOL_COMMA + C3948fj.m4411h(this.f20506a));
            }
            StringBuilder sb = this.f20520o;
            sb.append("#id:");
            sb.append(this.f20504R);
        } catch (Throwable unused) {
        }
        C5607a c5607a = new C5607a("");
        try {
            byte[] bArrM17265m = m17265m();
            long jM17762b = C5635i.m17762b();
            this.f20516k = jM17762b;
            c5601a.m17233a(jM17762b);
            try {
                C5628b.m17657c(this.f20506a);
                C5624d c5624dM17575a = this.f20519n.m17575a(this.f20506a, bArrM17265m, C5628b.m17643a(), C5628b.m17653b(), z);
                c5624dM17575a.getURL();
                String ipv6url = c5624dM17575a.getIPV6URL();
                C3946fh.m4302a(this.f20506a);
                boolean z2 = !TextUtils.isEmpty(ipv6url) && ipv6url.contains("dualstack");
                int i = C5621a.f20732a;
                if (C3946fh.m4317a() && C3946fh.m4332c() && z2) {
                    i = C5621a.f20733b;
                }
                String strM17565a = C3946fh.m4328b() ? null : C5621a.m17552a(this.f20506a).m17565a(c5624dM17575a, i);
                c5601a.m17234a(i == C5621a.f20733b ? "v6" : "v4");
                C4021ib c4021ibM17574a = this.f20519n.m17574a(c5624dM17575a);
                long jM17762b2 = C5635i.m17762b();
                if (!TextUtils.isEmpty(strM17565a)) {
                    if (!c4021ibM17574a.f7386f) {
                        C5621a.m17552a(this.f20506a).m17567a(true, i);
                    } else {
                        C5621a.m17552a(this.f20506a).m17567a(false, i);
                        C5621a.m17552a(this.f20506a).m17566a(i);
                    }
                }
                if (c4021ibM17574a != null && !TextUtils.isEmpty(strM17565a)) {
                    if (!c4021ibM17574a.f7386f) {
                        c5601a.m17237b(strM17565a);
                        c5601a.m17240c("SUCCESS");
                    } else {
                        c5601a.m17237b(strM17565a);
                        c5601a.m17240c("FAIL");
                        c5601a.m17243d("SUCCESS");
                    }
                } else {
                    c5601a.m17243d("SUCCESS");
                }
                C5603c c5603c = this.f20505T;
                if (c5603c != null) {
                    c5603c.m17310d();
                }
                c5601a.m17236b(jM17762b2);
                if (c4021ibM17574a != null) {
                    if (!TextUtils.isEmpty(c4021ibM17574a.f7383c)) {
                        this.f20520o.append("#csid:" + c4021ibM17574a.f7383c);
                    }
                    str = c4021ibM17574a.f7384d;
                    c5607a.m17352h(this.f20528w.toString());
                } else {
                    str = "";
                }
                C5607a c5607aM17253a = m17253a(c5607a, c4021ibM17574a, c5601a);
                if (c5607aM17253a != null) {
                    return c5607aM17253a;
                }
                byte[] bArrM17511b = C5617a.m17511b(c4021ibM17574a.f7381a);
                if (bArrM17511b == null) {
                    c5607a.setErrorCode(5);
                    c5601a.m17247f("#0503");
                    this.f20520o.append("解密数据失败#0503");
                    c5607a.setLocationDetail(this.f20520o.toString());
                    C5633g.m17710a(str, 2053);
                    return c5607a;
                }
                C5607a c5607aM17593a = this.f20511f.m17593a(c5607a, bArrM17511b, c5601a);
                if (!C5635i.m17752a(c5607aM17593a)) {
                    String strM17338b = c5607aM17593a.m17338b();
                    this.f20499L = strM17338b;
                    if (!TextUtils.isEmpty(strM17338b)) {
                        C5633g.m17710a(str, 2062);
                    } else {
                        C5633g.m17710a(str, 2061);
                    }
                    c5607aM17593a.setErrorCode(6);
                    c5601a.m17247f("#0601");
                    StringBuilder sb2 = this.f20520o;
                    StringBuilder sb3 = new StringBuilder("location faile retype:");
                    sb3.append(c5607aM17593a.m17343d());
                    sb3.append(" rdesc:");
                    sb3.append(TextUtils.isEmpty(this.f20499L) ? "" : this.f20499L);
                    sb3.append("#0601");
                    sb2.append(sb3.toString());
                    c5607aM17593a.m17352h(this.f20528w.toString());
                    c5607aM17593a.setLocationDetail(this.f20520o.toString());
                    return c5607aM17593a;
                }
                m17259c(c5607aM17593a);
                c5607aM17593a.setOffset(this.f20522q);
                c5607aM17593a.m17337a(this.f20521p);
                c5607aM17593a.m17348f(String.valueOf(this.f20523r));
                c5607aM17593a.m17346e(AtomString.ATOM_new);
                c5607aM17593a.setLocationDetail(this.f20520o.toString());
                this.f20494E = c5607aM17593a.m17333a();
                return c5607aM17593a;
            } catch (Throwable th) {
                C5635i.m17762b();
                c5601a.m17243d("FAIL");
                C5621a.m17552a(this.f20506a).m17567a(false, C5621a.f20732a);
                C5628b.m17647a(th, "Aps", "getApsLoc req");
                C5633g.m17713a("/mobile/binary", th);
                if (!C5635i.m17777d(this.f20506a)) {
                    c5601a.m17247f("#0401");
                    this.f20520o.append("网络异常，未连接到网络，请连接网络#0401");
                } else if (th instanceof C3944ff) {
                    C3944ff c3944ff = th;
                    if (c3944ff.m4271a().contains("网络异常状态码")) {
                        c5601a.m17247f("#0404");
                        StringBuilder sb4 = this.f20520o;
                        sb4.append("网络异常，状态码错误#0404");
                        sb4.append(c3944ff.m4279f());
                    } else if (c3944ff.m4279f() == 23 || Math.abs((C5635i.m17762b() - this.f20516k) - this.f20514i.getHttpTimeOut()) < 500) {
                        c5601a.m17247f("#0402");
                        this.f20520o.append("网络异常，连接超时#0402");
                    } else {
                        c5601a.m17247f("#0403," + th.getMessage());
                        this.f20520o.append("网络异常,请求异常#0403");
                    }
                } else {
                    c5601a.m17247f("#0403," + th.getMessage());
                    this.f20520o.append("网络异常,请求异常#0403");
                }
                C5607a c5607aM17252a = m17252a(4, this.f20520o.toString());
                c5607aM17252a.m17352h(this.f20528w.toString());
                return c5607aM17252a;
            }
        } catch (Throwable th2) {
            c5601a.m17247f("#0301");
            this.f20520o.append("get parames error:" + th2.getMessage() + "#0301");
            C5633g.m17710a((String) null, 2031);
            C5607a c5607aM17252a2 = m17252a(3, this.f20520o.toString());
            c5607aM17252a2.m17352h(this.f20528w.toString());
            return c5607aM17252a2;
        }
    }

    /* JADX INFO: renamed from: n */
    private boolean m17266n() {
        return this.f20516k == 0 || C5635i.m17762b() - this.f20516k > 20000;
    }

    /* JADX INFO: renamed from: b */
    private void m17257b(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(C3957fs.m4543c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.f20518m = true;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: o */
    private void m17267o() {
        C5616i c5616i = this.f20508c;
        if (c5616i == null) {
            return;
        }
        c5616i.m17486a(this.f20518m);
    }

    /* JADX INFO: renamed from: f */
    public final void m17288f() {
        C5603c c5603c = this.f20505T;
        if (c5603c != null) {
            c5603c.m17310d();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17283b(C5601a c5601a) {
        try {
            if (this.f20529x) {
                return;
            }
            m17269q();
            if (this.f20525t) {
                m17264l();
            }
            this.f20508c.m17489b(this.f20525t);
            this.f20512g = this.f20508c.m17493e();
            this.f20509d.m17424a(true, m17268p());
            String strM17258c = m17258c(c5601a);
            this.f20500N = strM17258c;
            if (!TextUtils.isEmpty(strM17258c)) {
                this.f20528w = m17254a(this.f20528w);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "Aps", "initFirstLocateParam");
        }
        this.f20529x = true;
    }

    /* JADX INFO: renamed from: p */
    private boolean m17268p() {
        ArrayList<C4089kp> arrayListM17493e = this.f20508c.m17493e();
        this.f20512g = arrayListM17493e;
        return arrayListM17493e == null || arrayListM17493e.size() <= 0;
    }

    /* JADX INFO: renamed from: q */
    private void m17269q() {
        if (this.f20500N != null) {
            this.f20500N = null;
        }
        StringBuilder sb = this.f20528w;
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m17274a(boolean z) {
        if (this.f20508c.m17502n()) {
            return m17252a(15, "networkLocation has been mocked!#1502");
        }
        if (TextUtils.isEmpty(this.f20500N)) {
            return m17252a(this.f20531z, this.f20520o.toString());
        }
        C5607a c5607aM17528a = this.f20510e.m17528a(this.f20506a, this.f20500N, this.f20528w, true, z);
        if (C5635i.m17752a(c5607aM17528a)) {
            m17260d(c5607aM17528a);
        }
        return c5607aM17528a;
    }

    /* JADX INFO: renamed from: d */
    private void m17260d(C5607a c5607a) {
        if (c5607a != null) {
            this.f20515j = c5607a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m17275a(boolean z, C5601a c5601a) {
        if (z) {
            c5601a.m17245e("statics");
        } else {
            c5601a.m17245e(AtomString.ATOM_EXT_first);
        }
        if (this.f20506a == null) {
            c5601a.m17247f("#0101");
            this.f20520o.append("context is null#0101");
            C5633g.m17710a((String) null, GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE);
            return m17252a(1, this.f20520o.toString());
        }
        if (this.f20508c.m17502n()) {
            c5601a.m17247f("#1502");
            return m17252a(15, "networkLocation has been mocked!#1502");
        }
        m17282b();
        if (TextUtils.isEmpty(this.f20500N)) {
            return m17252a(this.f20531z, this.f20520o.toString());
        }
        C5607a c5607aM17256b = m17256b(z, c5601a);
        if (C5635i.m17752a(c5607aM17256b) && !f20490S) {
            this.f20510e.m17534a(this.f20528w.toString());
            this.f20510e.m17533a(this.f20509d.m17428e());
            m17260d(c5607aM17256b);
        }
        f20490S = true;
        return c5607aM17256b;
    }

    /* JADX INFO: renamed from: b */
    public final void m17284b(C5607a c5607a) {
        if (C5635i.m17752a(c5607a)) {
            this.f20510e.m17535a(this.f20500N, this.f20528w, c5607a, this.f20506a, true);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m17289g() {
        try {
            if (this.f20506a == null) {
                return;
            }
            if (this.f20505T == null) {
                this.f20505T = new C5603c(this.f20506a);
            }
            this.f20505T.m17307a(this.f20509d, this.f20508c, this.f20502P);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "as", "stc");
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m17290h() {
        C5603c c5603c = this.f20505T;
        if (c5603c != null) {
            c5603c.m17305a();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m17270r() {
        try {
            C5618a c5618a = this.f20510e;
            if (c5618a != null) {
                c5618a.m17530a();
            }
            m17260d(null);
            this.f20501O = false;
            C5606a c5606a = this.f20493D;
            if (c5606a != null) {
                c5606a.m17329a();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "Aps", "cleanCache");
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m17271a(double d, double d2) {
        try {
            String strM17576a = this.f20519n.m17576a(this.f20506a, d, d2);
            if (!strM17576a.contains("\"status\":\"1\"")) {
                return null;
            }
            C5607a c5607aM17594a = this.f20511f.m17594a(strM17576a);
            c5607aM17594a.setLatitude(d);
            c5607aM17594a.setLongitude(d2);
            return c5607aM17594a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17279a(AMapLocation aMapLocation) {
        if (aMapLocation.getErrorCode() != 0) {
            return;
        }
        C5613f c5613f = new C5613f();
        c5613f.f20661a = aMapLocation.getLocationType();
        c5613f.f20664d = aMapLocation.getTime();
        c5613f.f20665e = (int) aMapLocation.getAccuracy();
        c5613f.f20662b = aMapLocation.getLatitude();
        c5613f.f20663c = aMapLocation.getLongitude();
        if (aMapLocation.getLocationType() == 1) {
            this.f20503Q.m17464a(c5613f);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17281a(C5607a c5607a, int i) {
        if (c5607a != null && c5607a.getErrorCode() == 0) {
            C5613f c5613f = new C5613f();
            c5613f.f20664d = c5607a.getTime();
            c5613f.f20665e = (int) c5607a.getAccuracy();
            c5613f.f20662b = c5607a.getLatitude();
            c5613f.f20663c = c5607a.getLongitude();
            c5613f.f20661a = i;
            c5613f.f20667g = Integer.parseInt(c5607a.m17343d());
            c5613f.f20668h = c5607a.m17356l();
            this.f20503Q.m17466b(c5613f);
        }
    }

    /* JADX INFO: renamed from: a */
    private static C5607a m17252a(int i, String str) {
        C5607a c5607a = new C5607a("");
        c5607a.setErrorCode(i);
        c5607a.setLocationDetail(str);
        if (i == 15) {
            C5633g.m17710a((String) null, 2151);
        }
        return c5607a;
    }
}
