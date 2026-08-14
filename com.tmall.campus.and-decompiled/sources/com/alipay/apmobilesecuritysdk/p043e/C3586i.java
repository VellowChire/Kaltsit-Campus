package com.alipay.apmobilesecuritysdk.p043e;

import android.content.Context;
import com.alipay.sdk.p048m.p092z.C3799a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.e.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3586i {

    /* JADX INFO: renamed from: a */
    public static String f4804a = "";

    /* JADX INFO: renamed from: b */
    public static String f4805b = "";

    /* JADX INFO: renamed from: c */
    public static String f4806c = "";

    /* JADX INFO: renamed from: d */
    public static String f4807d = "";

    /* JADX INFO: renamed from: e */
    public static String f4808e = "";

    /* JADX INFO: renamed from: f */
    public static Map<String, String> f4809f = new HashMap();

    /* JADX INFO: renamed from: a */
    public static synchronized String m2296a(String str) {
        String str2 = "apdidTokenCache" + str;
        if (f4809f.containsKey(str2)) {
            String str3 = f4809f.get(str2);
            if (C3799a.m3149b(str3)) {
                return str3;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2297a() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2298a(C3579b c3579b) {
        if (c3579b != null) {
            f4804a = c3579b.f4790a;
            f4805b = c3579b.f4791b;
            f4806c = c3579b.f4792c;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2299a(C3580c c3580c) {
        if (c3580c != null) {
            f4804a = c3580c.f4793a;
            f4805b = c3580c.f4794b;
            f4807d = c3580c.f4796d;
            f4808e = c3580c.f4797e;
            f4806c = c3580c.f4795c;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2300a(String str, String str2) {
        try {
            String str3 = "apdidTokenCache" + str;
            if (f4809f.containsKey(str3)) {
                f4809f.remove(str3);
            }
            f4809f.put(str3, str2);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m2301a(Context context, String str) {
        long jM2279a;
        try {
            jM2279a = C3585h.m2279a(context);
        } catch (Throwable unused) {
        }
        if (jM2279a < 0) {
            jM2279a = 86400000;
        }
        try {
            if (Math.abs(System.currentTimeMillis() - C3585h.m2295h(context, str)) < jM2279a) {
                return true;
            }
        } finally {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m2302b() {
        return f4804a;
    }

    /* JADX INFO: renamed from: b */
    public static void m2303b(String str) {
        f4804a = str;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized String m2304c() {
        return f4805b;
    }

    /* JADX INFO: renamed from: c */
    public static void m2305c(String str) {
        f4805b = str;
    }

    /* JADX INFO: renamed from: d */
    public static synchronized String m2306d() {
        return f4807d;
    }

    /* JADX INFO: renamed from: d */
    public static void m2307d(String str) {
        f4806c = str;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized String m2308e() {
        return f4808e;
    }

    /* JADX INFO: renamed from: e */
    public static void m2309e(String str) {
        f4807d = str;
    }

    /* JADX INFO: renamed from: f */
    public static synchronized String m2310f() {
        return f4806c;
    }

    /* JADX INFO: renamed from: f */
    public static void m2311f(String str) {
        f4808e = str;
    }

    /* JADX INFO: renamed from: g */
    public static synchronized C3580c m2312g() {
        return new C3580c(f4804a, f4805b, f4806c, f4807d, f4808e);
    }

    /* JADX INFO: renamed from: h */
    public static void m2313h() {
        f4809f.clear();
        f4804a = "";
        f4805b = "";
        f4807d = "";
        f4808e = "";
        f4806c = "";
    }
}
