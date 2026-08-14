package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import com.huawei.hms.common.PackageConstants;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2323j {

    /* JADX INFO: renamed from: b */
    public static volatile C2323j f3283b = null;

    /* JADX INFO: renamed from: c */
    public static String f3284c = "";

    /* JADX INFO: renamed from: a */
    public final Context f3285a;

    public C2323j(Context context) {
        this.f3285a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m1509a(Context context) {
        if (f3283b == null) {
            synchronized (C2323j.class) {
                try {
                    if (f3283b == null) {
                        f3283b = new C2323j(C2317h.m1491a(context));
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C2323j m1510b() {
        return f3283b;
    }

    /* JADX INFO: renamed from: a */
    public static String m1508a() {
        if (C2313f1.m1484b()) {
            if (!C2310e1.m1476a(C2313f1.f3260l)) {
                return C2313f1.f3260l;
            }
            String strM1496b = C2317h.m1496b(JuTuiAdSdk.getAppContext(), PackageConstants.SERVICES_PACKAGE_APPMARKET);
            C2313f1.f3260l = strM1496b;
            return strM1496b;
        }
        if (!C2313f1.m1486c()) {
            return "";
        }
        if (!C2310e1.m1476a(C2313f1.f3261m)) {
            return C2313f1.f3261m;
        }
        String strM1496b2 = C2317h.m1496b(JuTuiAdSdk.getAppContext(), "com.bbk.appstore");
        C2313f1.f3261m = strM1496b2;
        return strM1496b2;
    }
}
