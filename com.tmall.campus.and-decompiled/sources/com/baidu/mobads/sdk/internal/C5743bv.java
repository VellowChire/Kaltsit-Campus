package com.baidu.mobads.sdk.internal;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bv */
/* JADX INFO: loaded from: classes2.dex */
public class C5743bv {

    /* JADX INFO: renamed from: a */
    public static final String f21345a = "logger";

    /* JADX INFO: renamed from: b */
    public static final int f21346b = 2;

    /* JADX INFO: renamed from: c */
    public static final int f21347c = 3;

    /* JADX INFO: renamed from: d */
    public static final int f21348d = 4;

    /* JADX INFO: renamed from: e */
    public static final int f21349e = 5;

    /* JADX INFO: renamed from: f */
    public static final int f21350f = 6;

    /* JADX INFO: renamed from: g */
    public static final int f21351g = 7;

    /* JADX INFO: renamed from: h */
    public static final int f21352h = -1;

    /* JADX INFO: renamed from: i */
    private static volatile C5743bv f21353i;

    /* JADX INFO: renamed from: a */
    public boolean m18299a(String str, int i) {
        return true;
    }

    private C5743bv() {
    }

    /* JADX INFO: renamed from: a */
    public static C5743bv m18291a() {
        if (f21353i == null) {
            synchronized (C5743bv.class) {
                try {
                    if (f21353i == null) {
                        f21353i = new C5743bv();
                    }
                } finally {
                }
            }
        }
        return f21353i;
    }

    /* JADX INFO: renamed from: a */
    public boolean m18298a(int i) {
        return m18299a(f21345a, i);
    }

    /* JADX INFO: renamed from: e */
    private String m18292e(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(obj);
            sb.append(' ');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m18297a(Object... objArr) {
        if (m18298a(3)) {
            m18293a(m18292e(objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18293a(String str) {
        m18294a(f21345a, str);
    }

    /* JADX INFO: renamed from: a */
    public void m18294a(String str, String str2) {
        if (m18298a(3)) {
            try {
                C5719az.m18112h(str).mo18134c(str2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18296a(Throwable th) {
        m18295a("", th);
    }

    /* JADX INFO: renamed from: a */
    public void m18295a(String str, Throwable th) {
        if (m18298a(3)) {
            try {
                C5719az.m18112h(f21345a).mo18132b(th, str);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18300b(String str) {
        if (m18298a(5)) {
            try {
                C5719az.m18091c().mo18142e(str);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18304b(Object... objArr) {
        if (m18298a(5)) {
            m18300b(m18292e(objArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18302b(String str, Throwable th) {
        if (m18298a(5)) {
            try {
                C5719az.m18091c().mo18140d(th, str);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18303b(Throwable th) {
        m18302b("", th);
    }

    /* JADX INFO: renamed from: c */
    public void m18308c(Object... objArr) {
        if (m18298a(6)) {
            m18305c(m18292e(objArr));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18305c(String str) {
        if (m18298a(6)) {
            try {
                C5719az.m18091c().mo18146f(str);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18307c(Throwable th) {
        m18306c("", th);
    }

    /* JADX INFO: renamed from: c */
    public void m18306c(String str, Throwable th) {
        if (m18298a(6)) {
            try {
                C5719az.m18091c().mo18144e(th, str);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18309d(String str) {
        m18301b(f21345a, str);
    }

    /* JADX INFO: renamed from: b */
    public void m18301b(String str, String str2) {
        if (m18298a(4)) {
            try {
                C5719az.m18091c().mo18137c(str, str2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18311d(Object... objArr) {
        if (m18298a(4)) {
            m18309d(m18292e(objArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18310d(String str, Throwable th) {
        if (m18298a(4)) {
            try {
                C5719az.m18091c().mo18136c(th, str);
            } catch (Exception unused) {
            }
        }
    }
}
