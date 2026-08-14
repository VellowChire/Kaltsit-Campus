package com.autonavi.aps.amapapi.restruct;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.p0933l.C4089kp;
import com.autonavi.aps.amapapi.C5603c;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5631e;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.i */
/* JADX INFO: compiled from: WifiManagerWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5616i {

    /* JADX INFO: renamed from: d */
    static long f20678d;

    /* JADX INFO: renamed from: e */
    static long f20679e;

    /* JADX INFO: renamed from: f */
    static long f20680f;

    /* JADX INFO: renamed from: g */
    public static long f20681g;

    /* JADX INFO: renamed from: h */
    static long f20682h;

    /* JADX INFO: renamed from: E */
    private C5603c f20689E;

    /* JADX INFO: renamed from: a */
    WifiManager f20690a;

    /* JADX INFO: renamed from: i */
    Context f20693i;

    /* JADX INFO: renamed from: t */
    C5615h f20704t;

    /* JADX INFO: renamed from: w */
    public static HashMap<String, Long> f20683w = new HashMap<>(36);

    /* JADX INFO: renamed from: x */
    public static long f20684x = 0;

    /* JADX INFO: renamed from: y */
    static int f20685y = 0;

    /* JADX INFO: renamed from: A */
    public static long f20677A = 0;

    /* JADX INFO: renamed from: b */
    ArrayList<C4089kp> f20691b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    ArrayList<C4089kp> f20692c = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    boolean f20694j = false;

    /* JADX INFO: renamed from: k */
    StringBuilder f20695k = null;

    /* JADX INFO: renamed from: l */
    boolean f20696l = true;

    /* JADX INFO: renamed from: m */
    boolean f20697m = true;

    /* JADX INFO: renamed from: n */
    boolean f20698n = true;

    /* JADX INFO: renamed from: C */
    private volatile WifiInfo f20687C = null;

    /* JADX INFO: renamed from: o */
    String f20699o = null;

    /* JADX INFO: renamed from: p */
    TreeMap<Integer, C4089kp> f20700p = null;

    /* JADX INFO: renamed from: q */
    public boolean f20701q = true;

    /* JADX INFO: renamed from: r */
    public boolean f20702r = true;

    /* JADX INFO: renamed from: s */
    public boolean f20703s = false;

    /* JADX INFO: renamed from: u */
    String f20705u = "";

    /* JADX INFO: renamed from: v */
    long f20706v = 0;

    /* JADX INFO: renamed from: z */
    ConnectivityManager f20707z = null;

    /* JADX INFO: renamed from: D */
    private long f20688D = 30000;

    /* JADX INFO: renamed from: B */
    volatile boolean f20686B = false;

    public C5616i(Context context, WifiManager wifiManager, Handler handler) {
        this.f20690a = wifiManager;
        this.f20693i = context;
        C5615h c5615h = new C5615h(context, "wifiAgee", handler);
        this.f20704t = c5615h;
        c5615h.m17368a();
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C4089kp> m17484a() {
        if (!this.f20703s) {
            return this.f20692c;
        }
        m17489b(true);
        return this.f20692c;
    }

    /* JADX INFO: renamed from: r */
    private List<C4089kp> m17475r() {
        List<ScanResult> scanResults;
        if (this.f20690a != null) {
            try {
                if (C5635i.m17774c(this.f20693i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                    scanResults = this.f20690a.getScanResults();
                } else {
                    C5628b.m17647a(new Exception("gst_n_aws"), "OPENSDK_WMW", "gsr_n_aws");
                    scanResults = null;
                }
                HashMap<String, Long> map = new HashMap<>(36);
                if (scanResults != null) {
                    for (ScanResult scanResult : scanResults) {
                        map.put(scanResult.BSSID, Long.valueOf(scanResult.timestamp));
                    }
                }
                if (f20683w.isEmpty() || !f20683w.equals(map)) {
                    f20683w = map;
                    f20684x = C5635i.m17762b();
                }
                this.f20699o = null;
                ArrayList arrayList = new ArrayList();
                this.f20705u = "";
                this.f20687C = m17501m();
                if (m17471a(this.f20687C)) {
                    this.f20705u = this.f20687C.getBSSID();
                }
                if (scanResults != null && scanResults.size() > 0) {
                    int size = scanResults.size();
                    for (int i = 0; i < size; i++) {
                        ScanResult scanResult2 = scanResults.get(i);
                        C4089kp c4089kp = new C4089kp(!TextUtils.isEmpty(this.f20705u) && this.f20705u.equals(scanResult2.BSSID));
                        c4089kp.f7628b = scanResult2.SSID;
                        c4089kp.f7630d = scanResult2.frequency;
                        c4089kp.f7631e = scanResult2.timestamp;
                        c4089kp.f7627a = C4089kp.m5375a(scanResult2.BSSID);
                        c4089kp.f7629c = (short) scanResult2.level;
                        short sElapsedRealtime = (short) ((SystemClock.elapsedRealtime() - (scanResult2.timestamp / 1000)) / 1000);
                        c4089kp.f7633g = sElapsedRealtime;
                        if (sElapsedRealtime < 0) {
                            c4089kp.f7633g = (short) 0;
                        }
                        c4089kp.f7632f = C5635i.m17762b();
                        arrayList.add(c4089kp);
                    }
                }
                this.f20704t.m17371a((List) arrayList);
                return arrayList;
            } catch (SecurityException e) {
                this.f20699o = e.getMessage();
            } catch (Throwable th) {
                this.f20699o = null;
                C5628b.m17647a(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static long m17472b() {
        return ((C5635i.m17762b() - f20684x) / 1000) + 1;
    }

    /* JADX INFO: renamed from: c */
    public final WifiInfo m17490c() {
        try {
            if (this.f20690a == null) {
                return null;
            }
            if (!C5635i.m17774c(this.f20693i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                C5628b.m17647a(new Exception("gci_n_aws"), "OPENSDK_WMW", "gci_n_aws");
                return null;
            }
            return this.f20690a.getConnectionInfo();
        } catch (Throwable th) {
            C5628b.m17647a(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    private int m17476s() {
        WifiManager wifiManager = this.f20690a;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 4;
    }

    /* JADX INFO: renamed from: t */
    private boolean m17477t() {
        long jM17762b = C5635i.m17762b() - f20678d;
        if (jM17762b < 4900) {
            return false;
        }
        if (m17478u() && jM17762b < 9900) {
            return false;
        }
        if (f20685y > 1) {
            long jM17633n = this.f20688D;
            if (jM17633n == 30000) {
                jM17633n = C5627a.m17633n() != -1 ? C5627a.m17633n() : 30000L;
            }
            if (Build.VERSION.SDK_INT >= 28 && jM17762b < jM17633n) {
                return false;
            }
        }
        if (this.f20690a != null) {
            f20678d = C5635i.m17762b();
            int i = f20685y;
            if (i < 2) {
                f20685y = i + 1;
            }
            if (C5635i.m17774c(this.f20693i, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF")) {
                return this.f20690a.startScan();
            }
            C5628b.m17647a(new Exception("n_cws"), "OPENSDK_WMW", "wfs_n_cws");
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m17488a(ConnectivityManager connectivityManager) {
        try {
            if (C5635i.m17740a(connectivityManager.getActiveNetworkInfo()) == 1) {
                return m17471a(m17490c());
            }
            return false;
        } catch (Throwable th) {
            C5628b.m17647a(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m17478u() {
        if (this.f20707z == null) {
            this.f20707z = (ConnectivityManager) C5635i.m17742a(this.f20693i, "connectivity");
        }
        return m17488a(this.f20707z);
    }

    /* JADX INFO: renamed from: v */
    private boolean m17479v() {
        if (this.f20690a == null) {
            return false;
        }
        return C5635i.m17785g(this.f20693i);
    }

    /* JADX INFO: renamed from: a */
    public final void m17486a(boolean z) {
        Context context = this.f20693i;
        if (!C5627a.m17632m() || !this.f20698n || this.f20690a == null || context == null || !z || C5635i.m17771c() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) C5631e.m17687a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, (Class<?>[]) new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                C5631e.m17687a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, (Class<?>[]) new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17471a(WifiInfo wifiInfo) {
        return (wifiInfo == null || TextUtils.isEmpty(wifiInfo.getSSID()) || !C5635i.m17753a(wifiInfo.getBSSID())) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final String m17492d() {
        return this.f20699o;
    }

    /* JADX INFO: renamed from: d */
    private void m17473d(boolean z) {
        ArrayList<C4089kp> arrayList = this.f20691b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (C5635i.m17762b() - f20681g > C12930bg.f54279s) {
            m17495g();
        }
        if (this.f20700p == null) {
            this.f20700p = new TreeMap<>(Collections.reverseOrder());
        }
        this.f20700p.clear();
        if (this.f20703s && z) {
            try {
                this.f20692c.clear();
            } catch (Throwable unused) {
            }
        }
        int size = this.f20691b.size();
        this.f20706v = 0L;
        for (int i = 0; i < size; i++) {
            C4089kp c4089kp = this.f20691b.get(i);
            if (c4089kp.f7634h) {
                this.f20706v = c4089kp.f7632f;
            }
            if (C5635i.m17753a(C4089kp.m5376a(c4089kp.f7627a)) && (size <= 20 || m17470a(c4089kp.f7629c))) {
                if (this.f20703s && z) {
                    this.f20692c.add(c4089kp);
                }
                if (!TextUtils.isEmpty(c4089kp.f7628b)) {
                    if (!"<unknown ssid>".equals(c4089kp.f7628b)) {
                        c4089kp.f7628b = String.valueOf(i);
                    }
                } else {
                    c4089kp.f7628b = "unkwn";
                }
                this.f20700p.put(Integer.valueOf((c4089kp.f7629c * 25) + i), c4089kp);
            }
        }
        this.f20691b.clear();
        Iterator<C4089kp> it = this.f20700p.values().iterator();
        while (it.hasNext()) {
            this.f20691b.add(it.next());
        }
        this.f20700p.clear();
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList<C4089kp> m17493e() {
        if (this.f20691b == null) {
            return null;
        }
        ArrayList<C4089kp> arrayList = new ArrayList<>();
        if (!this.f20691b.isEmpty()) {
            arrayList.addAll(this.f20691b);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m17489b(boolean z) {
        if (z) {
            m17480w();
        } else {
            m17481x();
        }
        boolean z2 = false;
        if (this.f20686B) {
            this.f20686B = false;
            m17483z();
        }
        m17482y();
        if (C5635i.m17762b() - f20681g > 20000) {
            this.f20691b.clear();
        }
        f20679e = C5635i.m17762b();
        if (this.f20691b.isEmpty()) {
            f20681g = C5635i.m17762b();
            List<C4089kp> listM17475r = m17475r();
            if (listM17475r != null) {
                this.f20691b.addAll(listM17475r);
                z2 = true;
            }
        }
        m17473d(z2);
    }

    /* JADX INFO: renamed from: f */
    public final void m17494f() {
        try {
            this.f20703s = true;
            List<C4089kp> listM17475r = m17475r();
            if (listM17475r != null) {
                this.f20691b.clear();
                this.f20691b.addAll(listM17475r);
            }
            m17473d(true);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    private void m17480w() {
        if (m17469B()) {
            long jM17762b = C5635i.m17762b();
            if (jM17762b - f20679e >= 10000) {
                this.f20691b.clear();
                f20682h = f20681g;
            }
            m17481x();
            if (jM17762b - f20679e >= 10000) {
                for (int i = 20; i > 0 && f20681g == f20682h; i--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17487a(boolean z, boolean z2, boolean z3, long j) {
        this.f20696l = z;
        this.f20697m = z2;
        this.f20698n = z3;
        if (j < 10000) {
            this.f20688D = 10000L;
        } else {
            this.f20688D = j;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m17495g() {
        this.f20687C = null;
        this.f20691b.clear();
    }

    /* JADX INFO: renamed from: x */
    private void m17481x() {
        if (m17469B()) {
            try {
                if (m17477t()) {
                    f20680f = C5635i.m17762b();
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "WifiManager", "wifiScan");
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private void m17482y() {
        List<C4089kp> listM17475r;
        if (f20682h != f20681g) {
            try {
                listM17475r = m17475r();
            } catch (Throwable th) {
                C5628b.m17647a(th, "WifiManager", "updateScanResult");
                listM17475r = null;
            }
            f20682h = f20681g;
            if (listM17475r != null) {
                this.f20691b.clear();
                this.f20691b.addAll(listM17475r);
            } else {
                this.f20691b.clear();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17485a(C5603c c5603c) {
        this.f20689E = c5603c;
    }

    /* JADX INFO: renamed from: h */
    public final void m17496h() {
        f20677A = System.currentTimeMillis();
        C5603c c5603c = this.f20689E;
        if (c5603c != null) {
            c5603c.m17308b();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m17497i() {
        if (this.f20690a != null && C5635i.m17762b() - f20681g > 4900) {
            f20681g = C5635i.m17762b();
        }
    }

    /* JADX INFO: renamed from: z */
    private void m17483z() {
        int iM17476s;
        try {
            if (this.f20690a == null) {
                return;
            }
            try {
                iM17476s = m17476s();
            } catch (Throwable th) {
                C5628b.m17647a(th, "OPENSDK_WMW", "cwsc");
                iM17476s = 4;
            }
            if (this.f20691b == null) {
                this.f20691b = new ArrayList<>();
            }
            if (iM17476s == 0 || iM17476s == 1 || iM17476s == 4) {
                m17495g();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m17498j() {
        if (this.f20690a == null) {
            return;
        }
        this.f20686B = true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m17470a(int i) {
        try {
            return WifiManager.calculateSignalLevel(i, 20) > 0;
        } catch (ArithmeticException e) {
            C5628b.m17647a(e, "Aps", "wifiSigFine");
            return true;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m17499k() {
        return this.f20701q;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m17500l() {
        return this.f20702r;
    }

    /* JADX INFO: renamed from: A */
    private void m17468A() {
        try {
            if (C5635i.m17774c(this.f20693i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                this.f20702r = this.f20690a.isWifiEnabled();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: B */
    private boolean m17469B() {
        this.f20701q = m17479v();
        m17468A();
        if (!this.f20701q || !this.f20696l) {
            return false;
        }
        if (f20680f != 0) {
            if (C5635i.m17762b() - f20680f < 4900 || C5635i.m17762b() - f20681g < 1500) {
                return false;
            }
            C5635i.m17762b();
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final WifiInfo m17501m() {
        this.f20687C = m17490c();
        return this.f20687C;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m17502n() {
        return this.f20694j;
    }

    /* JADX INFO: renamed from: o */
    public final String m17503o() {
        String str;
        StringBuilder sb = this.f20695k;
        int i = 0;
        if (sb == null) {
            this.f20695k = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        this.f20694j = false;
        int size = this.f20691b.size();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i >= size) {
                break;
            }
            String strM5376a = C4089kp.m5376a(this.f20691b.get(i).f7627a);
            if (!this.f20697m && !"<unknown ssid>".equals(this.f20691b.get(i).f7628b)) {
                z = true;
            }
            if (!TextUtils.isEmpty(this.f20705u) && this.f20705u.equals(strM5376a)) {
                str = "access";
            } else {
                z3 = z2;
                str = "nb";
            }
            this.f20695k.append(String.format(Locale.US, "#%s,%s", strM5376a, str));
            i++;
            z2 = z3;
        }
        if (this.f20691b.size() == 0) {
            z = true;
        }
        if (!this.f20697m && !z) {
            this.f20694j = true;
        }
        if (!z2 && !TextUtils.isEmpty(this.f20705u)) {
            StringBuilder sb2 = this.f20695k;
            sb2.append("#");
            sb2.append(this.f20705u);
            this.f20695k.append(",access");
        }
        return this.f20695k.toString();
    }

    /* JADX INFO: renamed from: c */
    public final void m17491c(boolean z) {
        m17495g();
        this.f20691b.clear();
        this.f20704t.m17372a(z);
    }

    /* JADX INFO: renamed from: p */
    public static String m17474p() {
        return String.valueOf(C5635i.m17762b() - f20681g);
    }

    /* JADX INFO: renamed from: q */
    public final long m17504q() {
        return this.f20706v;
    }
}
