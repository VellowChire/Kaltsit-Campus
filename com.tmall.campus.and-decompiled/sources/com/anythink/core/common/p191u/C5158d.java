package com.anythink.core.common.p191u;

import android.text.TextUtils;
import com.anythink.core.common.p121h.C4637bi;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4679u;
import com.anythink.core.common.p121h.C4682x;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.u.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5158d {

    /* JADX INFO: renamed from: a */
    private static final String f17373a = "d";

    /* JADX INFO: renamed from: b */
    private static volatile C5158d f17374b;

    /* JADX INFO: renamed from: c */
    private long f17375c = 0;

    /* JADX INFO: renamed from: d */
    private long f17376d = 0;

    /* JADX INFO: renamed from: e */
    private final Map<String, Long> f17377e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    private final Map<String, C4637bi> f17378f = new ConcurrentHashMap();

    private C5158d() {
    }

    /* JADX INFO: renamed from: a */
    public static C5158d m14036a() {
        if (f17374b == null) {
            synchronized (C5158d.class) {
                try {
                    if (f17374b == null) {
                        f17374b = new C5158d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17374b;
    }

    /* JADX INFO: renamed from: a */
    public final void m14051a(int i, C4672n c4672n) {
        if (m14043c(c4672n)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 4) {
            if (i != 6) {
                return;
            }
            c4672n.m10315o(jCurrentTimeMillis);
        } else {
            if (!m14045d(c4672n)) {
                this.f17375c = jCurrentTimeMillis;
            }
            c4672n.m10310n(jCurrentTimeMillis);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14052a(C4679u c4679u, C4672n c4672n) {
        if (m14043c(c4672n)) {
            return;
        }
        String str = c4679u.f13533c;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!str.equals("1004634") || m14045d(c4672n)) {
            return;
        }
        this.f17376d = jCurrentTimeMillis;
        this.f17377e.put(c4672n.m9532aO(), Long.valueOf(jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: b */
    public final long m14053b() {
        long j = this.f17376d;
        if (j != 0) {
            long j2 = this.f17375c;
            if (j2 != 0) {
                return j2 - j;
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public final long m14050a(C4672n c4672n) {
        if (TextUtils.isEmpty(c4672n.m9532aO())) {
            return 0L;
        }
        long jM10240b = c4672n.m10240b();
        Long l = this.f17377e.get(c4672n.m9532aO());
        if (l == null || l.longValue() == 0 || jM10240b == 0) {
            return 0L;
        }
        return jM10240b - l.longValue();
    }

    /* JADX INFO: renamed from: b */
    public static long m14039b(C4672n c4672n) {
        return c4672n.m10247c() - c4672n.m10240b();
    }

    /* JADX INFO: renamed from: c */
    private static boolean m14043c(C4672n c4672n) {
        return c4672n == null || TextUtils.isEmpty(c4672n.m9532aO()) || TextUtils.isEmpty(c4672n.m10357z());
    }

    /* JADX INFO: renamed from: d */
    private static boolean m14045d(C4672n c4672n) {
        try {
            String strM9534aQ = c4672n.m9534aQ();
            if (TextUtils.isEmpty(strM9534aQ)) {
                return false;
            }
            return strM9534aQ.equals("0");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private static boolean m14047e(C4672n c4672n) {
        return c4672n.m10173Y() == 66;
    }

    /* JADX INFO: renamed from: a */
    private static String m14037a(C4682x c4682x) {
        return c4682x.f13647f + "_ " + c4682x.f13646e;
    }

    /* JADX INFO: renamed from: a */
    private C4637bi m14035a(String str) {
        C4637bi c4637bi = this.f17378f.get(str);
        if (c4637bi == null) {
            synchronized (this.f17378f) {
                if (c4637bi == null) {
                    try {
                        c4637bi = new C4637bi();
                        this.f17378f.put(str, c4637bi);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return c4637bi;
    }

    /* JADX INFO: renamed from: a */
    private void m14038a(String str, long j) {
        m14035a(str).f12709a = j;
    }

    /* JADX INFO: renamed from: b */
    private void m14041b(String str, long j) {
        m14035a(str).f12710b = j;
    }

    /* JADX INFO: renamed from: c */
    private void m14042c(String str, long j) {
        m14035a(str).f12711c = j;
    }

    /* JADX INFO: renamed from: d */
    private void m14044d(String str, long j) {
        m14035a(str).f12712d = j;
    }

    /* JADX INFO: renamed from: e */
    private void m14046e(String str, long j) {
        m14035a(str).f12713e = j;
    }

    /* JADX INFO: renamed from: f */
    private void m14048f(String str, long j) {
        m14035a(str).f12714f = j;
    }

    /* JADX INFO: renamed from: g */
    private void m14049g(String str, long j) {
        m14035a(str).f12715g = j;
    }

    /* JADX INFO: renamed from: b */
    private void m14040b(String str) {
        this.f17378f.remove(str);
    }
}
