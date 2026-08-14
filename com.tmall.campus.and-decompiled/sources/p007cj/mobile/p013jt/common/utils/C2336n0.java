package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationManager;
import android.os.Looper;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.Iterator;
import p007cj.mobile.p013jt.common.cryptor.C2148d;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.AdSettings;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiLocation;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2336n0 {

    /* JADX INFO: renamed from: e */
    public static volatile C2336n0 f3309e;

    /* JADX INFO: renamed from: a */
    public LocationManager f3310a;

    /* JADX INFO: renamed from: b */
    public String f3311b;

    /* JADX INFO: renamed from: c */
    public String f3312c;

    /* JADX INFO: renamed from: d */
    public final C2330l0 f3313d = new C2330l0(this);

    public C2336n0() {
        JuTuiLocation juTuiLocation = AdSettings.f3488m;
        this.f3311b = juTuiLocation == null ? m1537c() : juTuiLocation.getLatitude();
        this.f3312c = juTuiLocation == null ? m1538d() : juTuiLocation.getLatitude();
    }

    /* JADX INFO: renamed from: a */
    public static String m1534a() {
        return C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_country_code");
    }

    /* JADX INFO: renamed from: b */
    public static C2336n0 m1536b() {
        if (f3309e == null) {
            synchronized (C2336n0.class) {
                try {
                    if (f3309e == null) {
                        f3309e = new C2336n0();
                    }
                } finally {
                }
            }
        }
        return f3309e;
    }

    /* JADX INFO: renamed from: c */
    public static String m1537c() {
        return C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_latitude_encode"));
    }

    /* JADX INFO: renamed from: d */
    public static String m1538d() {
        return C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_longitude_encode"));
    }

    /* JADX INFO: renamed from: e */
    public final void m1539e() {
        try {
            if (JuTuiAdSdk.getAppContext() != null && AdSettings.f3480e && AdSettings.f3488m == null) {
                Context appContext = JuTuiAdSdk.getAppContext();
                if (appContext.checkCallingOrSelfPermission(C12995g.f54647h) == 0 && appContext.checkCallingOrSelfPermission(C12995g.f54646g) == 0) {
                    if (System.currentTimeMillis() - appContext.getSharedPreferences("jutui_sp", 0).getLong("last_check_location", 0L) >= 86400000 || C2310e1.m1476a(this.f3311b) || C2310e1.m1476a(this.f3311b)) {
                        C2168a.m1335a("start requestUserLocation");
                        if (this.f3310a == null) {
                            this.f3310a = (LocationManager) appContext.getSystemService("location");
                        }
                        Iterator<String> it = this.f3310a.getProviders(true).iterator();
                        Location location = null;
                        while (it.hasNext()) {
                            Location lastKnownLocation = this.f3310a.getLastKnownLocation(it.next());
                            if (lastKnownLocation != null && (location == null || (lastKnownLocation.getTime() > 0 && location.getTime() > 0 && lastKnownLocation.getTime() > location.getTime()))) {
                                location = lastKnownLocation;
                            }
                        }
                        if (location == null) {
                            if (C2313f1.m1481a() < 23) {
                                this.f3310a.requestSingleUpdate("network", this.f3313d, (Looper) null);
                                return;
                            } else {
                                if (appContext.checkCallingOrSelfPermission(C12995g.f54646g) == 0 || appContext.checkCallingOrSelfPermission(C12995g.f54647h) == 0) {
                                    this.f3310a.requestSingleUpdate("network", this.f3313d, (Looper) null);
                                    return;
                                }
                                return;
                            }
                        }
                        this.f3311b = String.valueOf(location.getLatitude());
                        String strValueOf = String.valueOf(location.getLongitude());
                        this.f3312c = strValueOf;
                        m1535a(this.f3311b, strValueOf);
                        Context appContext2 = JuTuiAdSdk.getAppContext();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        SharedPreferences.Editor editorEdit = appContext2.getSharedPreferences("jutui_sp", 0).edit();
                        editorEdit.putLong("last_check_location", jCurrentTimeMillis);
                        editorEdit.commit();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1535a(String str, String str2) {
        Context appContext = JuTuiAdSdk.getAppContext();
        String strM1316b = C2148d.m1316b(str);
        SharedPreferences.Editor editorEdit = appContext.getSharedPreferences("jutui_sp", 0).edit();
        editorEdit.putString("last_latitude_encode", strM1316b);
        editorEdit.commit();
        Context appContext2 = JuTuiAdSdk.getAppContext();
        String strM1316b2 = C2148d.m1316b(str2);
        SharedPreferences.Editor editorEdit2 = appContext2.getSharedPreferences("jutui_sp", 0).edit();
        editorEdit2.putString("last_longitude_encode", strM1316b2);
        editorEdit2.commit();
        int i = C2340p.f3319b;
        C2340p c2340p = AbstractC2338o.f3314a;
        c2340p.f3322a.execute(new RunnableC2333m0(str, str2));
    }
}
