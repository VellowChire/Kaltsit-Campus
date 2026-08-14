package p007cj.mobile.p013jt.common.net.monitor;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import java.util.ArrayList;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2313f1;
import p007cj.mobile.p013jt.common.utils.C2345r0;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.monitor.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2184c {

    /* JADX INFO: renamed from: f */
    public static C2184c f3078f;

    /* JADX INFO: renamed from: a */
    public final TelephonyManager f3079a;

    /* JADX INFO: renamed from: b */
    public final Context f3080b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f3081c;

    /* JADX INFO: renamed from: d */
    public int f3082d;

    /* JADX INFO: renamed from: e */
    public final ConnectivityManager f3083e;

    public C2184c(Context context) {
        this.f3079a = null;
        this.f3080b = null;
        this.f3081c = new ArrayList();
        this.f3082d = 1;
        context = context == null ? JuTuiAdSdk.getAppContext() : context;
        Context applicationContext = context.getApplicationContext();
        this.f3080b = applicationContext;
        this.f3079a = (TelephonyManager) context.getSystemService("phone");
        m1364c();
        this.f3082d = m1363a();
        this.f3083e = (ConnectivityManager) applicationContext.getSystemService("connectivity");
    }

    /* JADX INFO: renamed from: a */
    public static C2184c m1361a(Context context) {
        if (f3078f == null) {
            synchronized (C2184c.class) {
                try {
                    if (f3078f == null) {
                        f3078f = new C2184c(context);
                    }
                } finally {
                }
            }
        }
        return f3078f;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1362b() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManagerM1544a = C2345r0.m1544a();
            if (connectivityManagerM1544a == null || (activeNetworkInfo = connectivityManagerM1544a.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isAvailable();
        } catch (Exception e) {
            C2168a.m1339b("NetStateUtil", "isNetActiveAndAvailable error: " + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1364c() {
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        this.f3080b.registerReceiver(new C2182a(this), intentFilter);
    }

    /* JADX INFO: renamed from: a */
    public final int m1363a() {
        NetworkInfo activeNetworkInfo;
        NetworkInfo activeNetworkInfo2;
        if (!m1362b()) {
            return 1;
        }
        try {
            ConnectivityManager connectivityManagerM1544a = C2345r0.m1544a();
            if (connectivityManagerM1544a != null && (activeNetworkInfo2 = connectivityManagerM1544a.getActiveNetworkInfo()) != null) {
                if (activeNetworkInfo2.getType() == 1) {
                    return 5;
                }
            }
        } catch (Exception e) {
            C2168a.m1339b("NetStateUtil", "isWIFI error: " + e.getMessage());
        }
        int subtype = 0;
        try {
            if (C2313f1.m1481a() < 30) {
                subtype = this.f3079a.getNetworkType();
            } else if (this.f3083e.getNetworkInfo(0) != null && (activeNetworkInfo = this.f3083e.getActiveNetworkInfo()) != null) {
                subtype = activeNetworkInfo.getSubtype();
            }
        } catch (Exception unused) {
        }
        if (subtype != 3 && subtype != 5 && subtype != 6) {
            switch (subtype) {
                case 12:
                    break;
                case 13:
                    return 4;
                case 14:
                case 15:
                    return 3;
                default:
                    return 2;
            }
        }
        return 3;
    }

    public C2184c() throws C2183b {
        this.f3079a = null;
        this.f3080b = null;
        this.f3081c = new ArrayList();
        this.f3082d = 1;
        synchronized (this) {
            try {
                if (f3078f != null) {
                    this.f3082d = m1363a();
                } else {
                    throw new C2183b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
