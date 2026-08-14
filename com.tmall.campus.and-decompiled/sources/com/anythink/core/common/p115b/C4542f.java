package com.anythink.core.common.p115b;

import android.content.Context;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.varbto.utils.api.MediationUtilsManager;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.b.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4542f {

    /* JADX INFO: renamed from: a */
    public static final int f11121a = 2;

    /* JADX INFO: renamed from: b */
    public static final int f11122b = 7;

    /* JADX INFO: renamed from: c */
    public static final int f11123c = 2;

    /* JADX INFO: renamed from: d */
    public static final int f11124d = 0;

    /* JADX INFO: renamed from: e */
    public static final int f11125e = 1;

    /* JADX INFO: renamed from: f */
    public static final int f11126f = 2;

    /* JADX INFO: renamed from: g */
    public static final int f11127g = 3;

    /* JADX INFO: renamed from: h */
    public static final int f11128h = 4;

    /* JADX INFO: renamed from: i */
    public static final int f11129i = 5;

    /* JADX INFO: renamed from: j */
    private static final String f11130j = "AnrDynamicManager";

    /* JADX INFO: renamed from: k */
    private static volatile C4542f f11131k = null;

    /* JADX INFO: renamed from: m */
    private static final int f11132m = 2;

    /* JADX INFO: renamed from: n */
    private static final int f11133n = 1;

    /* JADX INFO: renamed from: o */
    private static final int f11134o = 1;

    /* JADX INFO: renamed from: p */
    private static final int f11135p = 2;

    /* JADX INFO: renamed from: q */
    private static final int f11136q = 3;

    /* JADX INFO: renamed from: r */
    private static final int f11137r = 4;

    /* JADX INFO: renamed from: s */
    private static final int f11138s = 2;

    /* JADX INFO: renamed from: t */
    private static final int f11139t = 0;

    /* JADX INFO: renamed from: u */
    private static final int f11140u = 1;

    /* JADX INFO: renamed from: x */
    private String f11144x;

    /* JADX INFO: renamed from: v */
    private ConcurrentHashMap<String, Integer> f11142v = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: w */
    private ConcurrentHashMap<String, String> f11143w = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: l */
    private volatile boolean f11141l = false;

    /* JADX INFO: renamed from: a */
    public static C4542f m7982a() {
        if (f11131k == null) {
            synchronized (C4542f.class) {
                try {
                    if (f11131k == null) {
                        f11131k = new C4542f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11131k;
    }

    private C4542f() {
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7986b() {
        C5263b c5263bM8004t = m8004t();
        return c5263bM8004t != null && c5263bM8004t.m15225aT() == 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m7987c() {
        C5263b c5263bM8004t = m8004t();
        if (c5263bM8004t == null) {
            return 2;
        }
        return c5263bM8004t.m15225aT();
    }

    /* JADX INFO: renamed from: k */
    private static int m7995k() {
        C5263b c5263bM8004t = m8004t();
        if (c5263bM8004t == null) {
            return 2;
        }
        return c5263bM8004t.m15226aU();
    }

    /* JADX INFO: renamed from: l */
    private static C4538b m7996l() {
        C5263b c5263bM8004t = m8004t();
        if (c5263bM8004t == null) {
            return null;
        }
        return c5263bM8004t.m15227aV();
    }

    /* JADX INFO: renamed from: m */
    private static List<C4537a> m7997m() {
        C5263b c5263bM8004t = m8004t();
        if (c5263bM8004t == null) {
            return null;
        }
        return c5263bM8004t.m15228aW();
    }

    /* JADX INFO: renamed from: n */
    private static int m7998n() {
        C4537a c4537aM7990d = m7990d();
        if (c4537aM7990d != null) {
            return c4537aM7990d.m7941b();
        }
        return 0;
    }

    /* JADX INFO: renamed from: o */
    private static int m7999o() {
        C4537a c4537aM7990d = m7990d();
        if (c4537aM7990d != null) {
            return c4537aM7990d.m7942c();
        }
        return 1;
    }

    /* JADX INFO: renamed from: d */
    public static C4537a m7990d() {
        List<C4537a> listM7997m;
        C4537a c4537aM7981a;
        if (!m7986b() || (listM7997m = m7997m()) == null || listM7997m.isEmpty()) {
            return null;
        }
        C4569s c4569sM8182b = C4569s.m8182b();
        int iM8281ad = c4569sM8182b.m8281ad();
        C4538b c4538bM7996l = m7996l();
        boolean z = c4538bM7996l != null && iM8281ad > c4538bM7996l.m7949b();
        int iM7995k = m7995k();
        int iM8283af = c4569sM8182b.m8283af();
        boolean zM8284ag = c4569sM8182b.m8284ag();
        if (z && iM7995k == 3) {
            return m7984b(listM7997m);
        }
        if (z && iM7995k == 2) {
            return m7980a(listM7997m);
        }
        if (zM8284ag) {
            c4537aM7981a = m7980a(listM7997m);
        } else {
            c4537aM7981a = m7981a(listM7997m, iM8283af);
        }
        if (c4537aM7981a == null) {
            return null;
        }
        return c4537aM7981a;
    }

    /* JADX INFO: renamed from: a */
    private static C4537a m7981a(List<C4537a> list, int i) {
        for (C4537a c4537a : list) {
            int[] iArrM7940a = c4537a.m7940a();
            if (iArrM7940a != null && iArrM7940a.length >= 2 && i >= iArrM7940a[0] && i <= iArrM7940a[1]) {
                return c4537a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static C4537a m7980a(List<C4537a> list) {
        int i;
        C4537a c4537a = null;
        int i2 = Integer.MAX_VALUE;
        for (C4537a c4537a2 : list) {
            int[] iArrM7940a = c4537a2.m7940a();
            if (iArrM7940a != null && iArrM7940a.length >= 2 && ((i = iArrM7940a[0]) > 0 || iArrM7940a[1] > 0)) {
                if (i < i2) {
                    c4537a = c4537a2;
                    i2 = i;
                }
            }
        }
        return c4537a;
    }

    /* JADX INFO: renamed from: b */
    private static C4537a m7984b(List<C4537a> list) {
        for (C4537a c4537a : list) {
            int[] iArrM7940a = c4537a.m7940a();
            if (iArrM7940a != null && iArrM7940a.length >= 2 && iArrM7940a[0] == 0 && iArrM7940a[1] == 0) {
                return c4537a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    private static int m8000p() {
        C4538b c4538bM7996l = m7996l();
        if (c4538bM7996l == null) {
            return 7;
        }
        return c4538bM7996l.m7948a();
    }

    /* JADX INFO: renamed from: q */
    private static int m8001q() {
        C4538b c4538bM7996l = m7996l();
        if (c4538bM7996l == null) {
            return 2;
        }
        return c4538bM7996l.m7949b();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8010e() {
        return this.f11141l;
    }

    /* JADX INFO: renamed from: f */
    public final void m8011f() {
        if (!m7986b()) {
            this.f11141l = false;
            try {
                C4569s c4569sM8182b = C4569s.m8182b();
                Context contextM8317g = c4569sM8182b != null ? c4569sM8182b.m8317g() : null;
                if (contextM8317g != null) {
                    MediationUtilsManager.getInstance(contextM8317g).stopMonitoring();
                    return;
                }
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        int iM8281ad = C4569s.m8182b().m8281ad();
        C4538b c4538bM7996l = m7996l();
        if (c4538bM7996l == null) {
            this.f11141l = false;
            return;
        }
        if (iM8281ad <= c4538bM7996l.m7949b()) {
            this.f11141l = false;
            return;
        }
        int iM7995k = m7995k();
        if (iM7995k == 1) {
            this.f11141l = false;
            return;
        }
        if (iM7995k == 2) {
            this.f11141l = false;
            return;
        }
        if (iM7995k == 3) {
            this.f11141l = false;
        } else if (iM7995k == 4) {
            this.f11141l = true;
        } else {
            this.f11141l = false;
        }
    }

    /* JADX INFO: renamed from: r */
    private void m8002r() {
        this.f11141l = false;
    }

    /* JADX INFO: renamed from: s */
    private void m8003s() {
        this.f11141l = false;
    }

    /* JADX INFO: renamed from: g */
    public static int m7992g() {
        return C4569s.m8182b().m8281ad();
    }

    /* JADX INFO: renamed from: h */
    public static int m7993h() {
        return C4569s.m8182b().m8282ae();
    }

    /* JADX INFO: renamed from: i */
    public static int m7994i() {
        return C4569s.m8182b().m8283af();
    }

    /* JADX INFO: renamed from: j */
    public final String m8012j() {
        this.f11144x = "";
        C4537a c4537aM7990d = m7990d();
        if (c4537aM7990d != null) {
            this.f11144x = c4537aM7990d.m7943d();
        }
        return this.f11144x;
    }

    /* JADX INFO: renamed from: b */
    private int m7983b(String str) {
        Integer num = this.f11142v.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final String m8008a(String str) {
        String str2 = this.f11143w.get(str);
        return str2 != null ? str2 : "";
    }

    /* JADX INFO: renamed from: a */
    public final int m8006a(String str, C5273l c5273l) {
        this.f11143w.put(str, "");
        if (this.f11141l) {
            this.f11142v.put(str, 3);
            return 3;
        }
        C4540d c4540dM8009b = m8009b(c5273l);
        if (c4540dM8009b != null && c4540dM8009b.m7972b() != null) {
            this.f11143w.put(str, c4540dM8009b.m7972b().m7967i());
        }
        return this.f11142v.getOrDefault(str, 0).intValue();
    }

    /* JADX INFO: renamed from: a */
    public final C4539c m8007a(C5273l c5273l) {
        C4540d c4540dM8009b = m8009b(c5273l);
        if (c4540dM8009b != null) {
            return c4540dM8009b.m7972b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C4540d m8009b(C5273l c5273l) {
        List<C4540d> listM15700bh;
        C4540d c4540dM7985b;
        if (c5273l == null) {
            return null;
        }
        String strM15725i = c5273l.m15725i();
        boolean z = false;
        this.f11142v.put(strM15725i, 0);
        if (!m7986b() || (listM15700bh = c5273l.m15700bh()) == null || listM15700bh.isEmpty()) {
            return null;
        }
        C4569s c4569sM8182b = C4569s.m8182b();
        int iM8281ad = c4569sM8182b.m8281ad();
        C4538b c4538bM7996l = m7996l();
        if (c4538bM7996l != null && iM8281ad > c4538bM7996l.m7949b()) {
            z = true;
        }
        int iM7995k = m7995k();
        int iM8283af = c4569sM8182b.m8283af();
        boolean zM8284ag = c4569sM8182b.m8284ag();
        if (z && iM7995k == 3) {
            this.f11142v.put(strM15725i, 2);
            return m7991d(listM15700bh);
        }
        if (z && iM7995k == 2) {
            this.f11142v.put(strM15725i, 1);
            return m7988c(listM15700bh);
        }
        if (zM8284ag) {
            c4540dM7985b = m7988c(listM15700bh);
        } else {
            c4540dM7985b = m7985b(listM15700bh, iM8283af);
        }
        if (c4540dM7985b == null) {
            return null;
        }
        this.f11142v.put(strM15725i, Integer.valueOf(zM8284ag ? 4 : 5));
        return c4540dM7985b;
    }

    /* JADX INFO: renamed from: b */
    private static C4540d m7985b(List<C4540d> list, int i) {
        for (C4540d c4540d : list) {
            int[] iArrM7971a = c4540d.m7971a();
            if (iArrM7971a != null && iArrM7971a.length >= 2 && i >= iArrM7971a[0] && i <= iArrM7971a[1]) {
                return c4540d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static C4540d m7988c(List<C4540d> list) {
        int i;
        C4540d c4540d = null;
        int i2 = Integer.MAX_VALUE;
        for (C4540d c4540d2 : list) {
            int[] iArrM7971a = c4540d2.m7971a();
            if (iArrM7971a != null && iArrM7971a.length >= 2 && ((i = iArrM7971a[0]) > 0 || iArrM7971a[1] > 0)) {
                if (i < i2) {
                    c4540d = c4540d2;
                    i2 = i;
                }
            }
        }
        return c4540d;
    }

    /* JADX INFO: renamed from: d */
    private static C4540d m7991d(List<C4540d> list) {
        for (C4540d c4540d : list) {
            int[] iArrM7971a = c4540d.m7971a();
            if (iArrM7971a != null && iArrM7971a.length >= 2 && iArrM7971a[0] == 0 && iArrM7971a[1] == 0) {
                return c4540d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static C5273l m7989c(String str) {
        C4569s c4569sM8182b = C4569s.m8182b();
        if (c4569sM8182b.m8317g() == null) {
            return null;
        }
        return C5275n.m15745a(c4569sM8182b.m8317g()).m15749a(str);
    }

    /* JADX INFO: renamed from: t */
    private static C5263b m8004t() {
        C4569s c4569sM8182b = C4569s.m8182b();
        if (c4569sM8182b.m8317g() == null) {
            return null;
        }
        return C5265d.m15352a(c4569sM8182b.m8317g()).m15374b(c4569sM8182b.m8334p());
    }

    /* JADX INFO: renamed from: u */
    private static void m8005u() {
        try {
            C4569s c4569sM8182b = C4569s.m8182b();
            Context contextM8317g = c4569sM8182b != null ? c4569sM8182b.m8317g() : null;
            if (contextM8317g != null) {
                MediationUtilsManager.getInstance(contextM8317g).stopMonitoring();
            }
        } catch (Throwable unused) {
        }
    }
}
