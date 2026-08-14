package com.anythink.core.p102a;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4664f;
import com.anythink.core.common.p121h.C4665g;
import com.anythink.core.common.p121h.C4669k;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.p215e.C5273l;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4441c {

    /* JADX INFO: renamed from: d */
    private static volatile C4441c f10340d;

    /* JADX INFO: renamed from: a */
    final String f10341a = C4441c.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    ConcurrentHashMap<String, C4665g> f10342b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    ConcurrentHashMap<String, C4665g> f10343c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static C4441c m7356a() {
        if (f10340d == null) {
            synchronized (C4441c.class) {
                try {
                    if (f10340d == null) {
                        f10340d = new C4441c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10340d;
    }

    /* JADX INFO: renamed from: a */
    public static int m7355a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return C4440b.f10309n;
        }
        int iM7332a = C4440b.m7315a(context).m7332a(str);
        int i = C4440b.f10309n;
        return iM7332a != i ? iM7332a : i;
    }

    /* JADX INFO: renamed from: a */
    public final int m7367a(Context context, String str, C5273l c5273l) {
        if (context == null || c5273l == null || TextUtils.isEmpty(str)) {
            return C4440b.f10309n;
        }
        int iM15633aC = c5273l.m15633aC();
        long jM15634aD = c5273l.m15634aD();
        int iM7331a = C4440b.m7315a(context).m7331a(iM15633aC, jM15634aD, str);
        if (iM7331a != C4440b.f10309n) {
            return iM7331a;
        }
        if (C4569s.m8182b().m8348x() || !m7361a(context, iM15633aC, jM15634aD, C4570t.b.f11858d, m7358a(str, ""), this.f10342b, str, 0)) {
            return C4440b.f10309n;
        }
        return 8;
    }

    /* JADX INFO: renamed from: b */
    public static void m7364b(Context context, String str, C5273l c5273l) {
        if (context == null || c5273l == null || TextUtils.isEmpty(str)) {
            return;
        }
        C4440b.m7315a(context).m7337a(c5273l.m15633aC(), c5273l.m15634aD(), str, c5273l.m15668ao());
    }

    /* JADX INFO: renamed from: a */
    public final int m7366a(Context context, C4652bx c4652bx, String str, int i) {
        if (context == null || c4652bx == null || TextUtils.isEmpty(str)) {
            return C4440b.f10309n;
        }
        int iM9734bv = c4652bx.m9734bv();
        long jM9735bw = c4652bx.m9735bw();
        String strM9576G = c4652bx.m9576G();
        String strM7358a = m7358a(str, strM9576G);
        int iM7330a = C4440b.m7315a(context).m7330a(iM9734bv, jM9735bw, c4652bx.m9795n(), strM9576G, String.valueOf(i));
        if (iM7330a != C4440b.f10309n) {
            return iM7330a;
        }
        if (C4569s.m8182b().m8348x() || !m7361a(context, iM9734bv, jM9735bw, C4570t.b.f11858d, strM7358a, this.f10343c, strM9576G, 1)) {
            return C4440b.f10309n;
        }
        return 18;
    }

    /* JADX INFO: renamed from: a */
    public static void m7360a(Context context, C4652bx c4652bx, String str) {
        if (context == null || c4652bx == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            C4440b.m7315a(context).m7344d(c4652bx);
        }
        int iM9734bv = c4652bx.m9734bv();
        long jM9735bw = c4652bx.m9735bw();
        String strM9576G = c4652bx.m9576G();
        C4440b.m7315a(context).m7342b(iM9734bv, jM9735bw, c4652bx.m9795n(), strM9576G, String.valueOf(c4652bx.m9726bn()));
    }

    /* JADX INFO: renamed from: a */
    private static String m7358a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str + "_" + str2;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7361a(Context context, int i, long j, String str, String str2, ConcurrentHashMap<String, C4665g> concurrentHashMap, String str3, int i2) {
        ConcurrentHashMap<String, C4664f> concurrentHashMap2;
        C4664f c4664f;
        int i3;
        C4664f c4664f2;
        if (i > 0 && j > 0 && concurrentHashMap != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            C4665g c4665g = concurrentHashMap.get(str2);
            if (c4665g == null) {
                c4665g = new C4665g();
                String strM14317c = C5173ad.m14317c(context, str, str2, "");
                if (!TextUtils.isEmpty(strM14317c)) {
                    c4665g.m10014a(strM14317c);
                }
                concurrentHashMap.put(str2, c4665g);
            }
            int i4 = c4665g.f13250a;
            long j2 = c4665g.f13251b;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i2 != 0) {
                if (i2 == 1 && (concurrentHashMap2 = C4440b.m7315a(C4569s.m8182b().m8317g()).f10317f) != null && !TextUtils.isEmpty(str3) && (c4664f = concurrentHashMap2.get(str3)) != null && jCurrentTimeMillis - j2 <= j && jCurrentTimeMillis - c4664f.m10008i() <= j) {
                    i3 = c4664f.f13234a;
                    i4 += i3;
                }
                if (i4 < i) {
                }
            } else {
                ConcurrentHashMap<String, C4664f> concurrentHashMap3 = C4440b.m7315a(C4569s.m8182b().m8317g()).f10314c;
                if (concurrentHashMap3 != null && !TextUtils.isEmpty(str3) && (c4664f2 = concurrentHashMap3.get(str3)) != null && jCurrentTimeMillis - j2 <= j && jCurrentTimeMillis - c4664f2.m10008i() <= j) {
                    i3 = c4664f2.f13234a;
                    i4 += i3;
                }
                if (i4 < i && System.currentTimeMillis() - j2 <= j) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static void m7359a(Context context, int i, long j, String str, String str2, ConcurrentHashMap<String, C4665g> concurrentHashMap) {
        if (i <= 0 || j <= 0 || concurrentHashMap == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        C4665g c4665g = concurrentHashMap.get(str2);
        if (c4665g == null) {
            String strM14317c = C5173ad.m14317c(context, str, str2, "");
            C4665g c4665g2 = new C4665g();
            if (!TextUtils.isEmpty(strM14317c)) {
                c4665g2.m10014a(strM14317c);
            }
            concurrentHashMap.put(str2, c4665g2);
            c4665g = c4665g2;
        }
        if (System.currentTimeMillis() - c4665g.f13251b > j) {
            c4665g.f13251b = System.currentTimeMillis();
            c4665g.f13250a = 0;
        }
        c4665g.f13250a++;
        C5173ad.m14315b(context, str, str2, c4665g.toString());
    }

    /* JADX INFO: renamed from: b */
    public static void m7363b(Context context, C4652bx c4652bx, String str) {
        if (context == null || c4652bx == null || TextUtils.isEmpty(str)) {
            return;
        }
        C4440b.m7315a(context).m7339a(c4652bx);
    }

    /* JADX INFO: renamed from: a */
    public static C4669k m7357a(Context context, C4652bx c4652bx) {
        if (context == null || c4652bx == null) {
            return null;
        }
        return C4440b.m7315a(context).m7341b(c4652bx);
    }

    /* JADX INFO: renamed from: b */
    public static void m7362b(Context context, C4652bx c4652bx) {
        if (context == null || c4652bx == null) {
            return;
        }
        C4440b.m7315a(context).m7343c(c4652bx);
    }

    /* JADX INFO: renamed from: c */
    private static void m7365c(Context context, C4652bx c4652bx, String str) {
        if (context == null || c4652bx == null || TextUtils.isEmpty(str)) {
            return;
        }
        C4440b.m7315a(context).m7344d(c4652bx);
    }
}
