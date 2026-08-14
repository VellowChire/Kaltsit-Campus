package com.huawei.hms.hatool;

import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.hatool.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12617c {
    /* JADX INFO: renamed from: a */
    public static void m56713a(String str, String str2, long j) {
        C12641k c12641kM56721h = m56721h(str, str2);
        if (c12641kM56721h != null) {
            c12641kM56721h.m56858a(j);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56714a(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        if (c12641kM56721h != null) {
            return c12641kM56721h.m56862a();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m56715b(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        if (c12641kM56721h != null) {
            return c12641kM56721h.m56870d();
        }
        return 7;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m56716c(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        if (c12641kM56721h != null) {
            return c12641kM56721h.m56879g();
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static String m56717d(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        return c12641kM56721h != null ? c12641kM56721h.m56876f() : "";
    }

    /* JADX INFO: renamed from: e */
    public static boolean m56718e(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        if (c12641kM56721h != null) {
            return c12641kM56721h.m56881i();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static String m56719f(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        return c12641kM56721h != null ? c12641kM56721h.m56880h() : "";
    }

    /* JADX INFO: renamed from: g */
    public static String m56720g(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        return c12641kM56721h != null ? c12641kM56721h.m56886n() : "";
    }

    /* JADX INFO: renamed from: h */
    public static C12641k m56721h(String str, String str2) {
        C12647m c12647mM56833a = C12635i.m56831c().m56833a(str);
        if (c12647mM56833a == null) {
            return null;
        }
        if (!"alltype".equals(str2)) {
            return c12647mM56833a.m56930a(str2);
        }
        C12641k c12641kM56930a = c12647mM56833a.m56930a("oper");
        return c12641kM56930a == null ? c12647mM56833a.m56930a("maint") : c12641kM56930a;
    }

    /* JADX INFO: renamed from: i */
    public static Map<String, String> m56722i(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        if (c12641kM56721h != null) {
            return c12641kM56721h.m56883k();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static long m56723j(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        if (c12641kM56721h != null) {
            return c12641kM56721h.m56884l();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public static int m56724k(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        if (c12641kM56721h != null) {
            return c12641kM56721h.m56863b();
        }
        return 10;
    }

    /* JADX INFO: renamed from: l */
    public static String m56725l(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        return c12641kM56721h != null ? c12641kM56721h.m56887o() : "";
    }

    /* JADX INFO: renamed from: m */
    public static String m56726m(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        return c12641kM56721h != null ? c12641kM56721h.m56889q() : "";
    }

    /* JADX INFO: renamed from: n */
    public static String m56727n(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        return c12641kM56721h != null ? c12641kM56721h.m56885m() : "";
    }

    /* JADX INFO: renamed from: o */
    public static String m56728o(String str, String str2) {
        C12641k c12641kM56721h = m56721h(str, str2);
        return c12641kM56721h != null ? c12641kM56721h.m56888p() : "";
    }
}
