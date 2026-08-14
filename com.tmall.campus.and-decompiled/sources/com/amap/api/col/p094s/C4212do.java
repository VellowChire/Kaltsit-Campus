package com.amap.api.col.p094s;

import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.p094s.AbstractC4218du;
import com.amap.api.maps.AMapException;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: renamed from: com.amap.api.col.s.do */
/* JADX INFO: compiled from: BaseNetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4212do {

    /* JADX INFO: renamed from: a */
    public static int f8758a = 0;

    /* JADX INFO: renamed from: b */
    public static String f8759b = "";

    /* JADX INFO: renamed from: c */
    public static HashMap<String, String> f8760c;

    /* JADX INFO: renamed from: d */
    public static HashMap<String, String> f8761d;

    /* JADX INFO: renamed from: e */
    public static HashMap<String, String> f8762e;

    /* JADX INFO: renamed from: f */
    public static C4212do f8763f;

    /* JADX INFO: renamed from: com.amap.api.col.s.do$a */
    /* JADX INFO: compiled from: BaseNetManager.java */
    public interface a {
    }

    public C4212do() {
        C4162bs.m5962d();
    }

    /* JADX INFO: renamed from: a */
    public static C4212do m6413a() {
        if (f8763f == null) {
            f8763f = new C4212do();
        }
        return f8763f;
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    private static C4219dv m6421d(AbstractC4218du abstractC4218du, boolean z) throws C4160bq {
        byte[] bArr;
        m6422d(abstractC4218du);
        abstractC4218du.m6498a(z ? AbstractC4218du.c.HTTPS : AbstractC4218du.c.HTTP);
        C4219dv c4219dvM6416a = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (m6418b(abstractC4218du)) {
            boolean zM6420c = m6420c(abstractC4218du);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                c4219dvM6416a = m6416a(abstractC4218du, m6414a(abstractC4218du, zM6420c), m6419c(abstractC4218du, zM6420c));
            } catch (C4160bq e) {
                if ((e.m5912f() == 21 && abstractC4218du.m6506o() == AbstractC4218du.a.INTERRUPT_IO) || !zM6420c) {
                    throw e;
                }
                z2 = true;
            }
        }
        return (c4219dvM6416a == null || (bArr = c4219dvM6416a.f8874a) == null || bArr.length <= 0) ? m6416a(abstractC4218du, m6417b(abstractC4218du, z2), m6412a(abstractC4218du, jElapsedRealtime)) : c4219dvM6416a;
    }

    /* JADX INFO: renamed from: a */
    public static C4219dv m6415a(AbstractC4218du abstractC4218du) throws C4160bq {
        return m6421d(abstractC4218du, abstractC4218du.m6509r());
    }

    /* JADX INFO: renamed from: a */
    private static C4219dv m6416a(AbstractC4218du abstractC4218du, AbstractC4218du.b bVar, int i) throws C4160bq {
        try {
            m6422d(abstractC4218du);
            abstractC4218du.m6497a(bVar);
            abstractC4218du.m6500c(i);
            return new C4215dr().m6464b(abstractC4218du);
        } catch (C4160bq e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new C4160bq(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4218du.b m6414a(AbstractC4218du abstractC4218du, boolean z) {
        if (abstractC4218du.m6506o() == AbstractC4218du.a.FIX) {
            return AbstractC4218du.b.FIX_NONDEGRADE;
        }
        if (abstractC4218du.m6506o() == AbstractC4218du.a.SINGLE) {
            return AbstractC4218du.b.NEVER_GRADE;
        }
        return z ? AbstractC4218du.b.FIRST_NONDEGRADE : AbstractC4218du.b.NEVER_GRADE;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC4218du.b m6417b(AbstractC4218du abstractC4218du, boolean z) {
        return abstractC4218du.m6506o() == AbstractC4218du.a.FIX ? z ? AbstractC4218du.b.FIX_DEGRADE_BYERROR : AbstractC4218du.b.FIX_DEGRADE_ONLY : z ? AbstractC4218du.b.DEGRADE_BYERROR : AbstractC4218du.b.DEGRADE_ONLY;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6418b(AbstractC4218du abstractC4218du) throws C4160bq {
        m6422d(abstractC4218du);
        try {
            String strMo5979a = abstractC4218du.mo5979a();
            if (TextUtils.isEmpty(strMo5979a)) {
                return false;
            }
            String host = new URL(strMo5979a).getHost();
            if (!TextUtils.isEmpty(abstractC4218du.mo5982i())) {
                host = abstractC4218du.mo5982i();
            }
            return C4162bs.m5971g(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6420c(AbstractC4218du abstractC4218du) throws C4160bq {
        m6422d(abstractC4218du);
        try {
            if (!m6418b(abstractC4218du)) {
                return true;
            }
            if (abstractC4218du.mo5711h().equals(abstractC4218du.mo5979a()) || abstractC4218du.m6506o() == AbstractC4218du.a.SINGLE) {
                return false;
            }
            if (!C4162bs.f8341h) {
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static int m6419c(AbstractC4218du abstractC4218du, boolean z) {
        try {
            m6422d(abstractC4218du);
            int iM6504m = abstractC4218du.m6504m();
            int i = C4162bs.f8338e;
            if (abstractC4218du.m6506o() != AbstractC4218du.a.FIX) {
                if (abstractC4218du.m6506o() != AbstractC4218du.a.SINGLE && iM6504m >= i && z) {
                    return i;
                }
            }
            return iM6504m;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m6412a(AbstractC4218du abstractC4218du, long j) {
        try {
            m6422d(abstractC4218du);
            long jElapsedRealtime = 0;
            if (j != 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            }
            int iM6504m = abstractC4218du.m6504m();
            if (abstractC4218du.m6506o() != AbstractC4218du.a.FIX && abstractC4218du.m6506o() != AbstractC4218du.a.SINGLE) {
                long j2 = iM6504m;
                if (jElapsedRealtime < j2) {
                    long j3 = j2 - jElapsedRealtime;
                    if (j3 >= 1000) {
                        return (int) j3;
                    }
                }
                return Math.min(1000, abstractC4218du.m6504m());
            }
            return iM6504m;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m6422d(AbstractC4218du abstractC4218du) throws C4160bq {
        if (abstractC4218du == null) {
            throw new C4160bq("requeust is null");
        }
        if (abstractC4218du.mo5711h() == null || "".equals(abstractC4218du.mo5711h())) {
            throw new C4160bq("request url is empty");
        }
    }
}
