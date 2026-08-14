package com.amap.api.col.p0933l;

import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.p0933l.AbstractC4020ia;
import com.amap.api.maps.AMapException;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: renamed from: com.amap.api.col.3l.ht */
/* JADX INFO: compiled from: BaseNetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4012ht {

    /* JADX INFO: renamed from: a */
    public static int f7249a = 0;

    /* JADX INFO: renamed from: b */
    public static String f7250b = "";

    /* JADX INFO: renamed from: c */
    public static HashMap<String, String> f7251c;

    /* JADX INFO: renamed from: d */
    public static HashMap<String, String> f7252d;

    /* JADX INFO: renamed from: e */
    public static HashMap<String, String> f7253e;

    /* JADX INFO: renamed from: f */
    public static C4012ht f7254f;

    /* JADX INFO: renamed from: com.amap.api.col.3l.ht$a */
    /* JADX INFO: compiled from: BaseNetManager.java */
    public interface a {
    }

    public C4012ht() {
        C3946fh.m4336e();
    }

    /* JADX INFO: renamed from: a */
    public static C4012ht m4964a() {
        if (f7254f == null) {
            f7254f = new C4012ht();
        }
        return f7254f;
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static C4021ib m4972d(AbstractC4020ia abstractC4020ia, boolean z) throws C3944ff {
        byte[] bArr;
        m4973d(abstractC4020ia);
        abstractC4020ia.setHttpProtocol(z ? AbstractC4020ia.c.HTTPS : AbstractC4020ia.c.HTTP);
        C4021ib c4021ibM4967a = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (m4969b(abstractC4020ia)) {
            boolean zM4971c = m4971c(abstractC4020ia);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                c4021ibM4967a = m4967a(abstractC4020ia, m4965a(abstractC4020ia, zM4971c), m4970c(abstractC4020ia, zM4971c));
            } catch (C3944ff e) {
                if ((e.m4279f() == 21 && abstractC4020ia.getDegradeAbility() == AbstractC4020ia.a.INTERRUPT_IO) || !zM4971c) {
                    throw e;
                }
                z2 = true;
            }
        }
        return (c4021ibM4967a == null || (bArr = c4021ibM4967a.f7381a) == null || bArr.length <= 0) ? m4967a(abstractC4020ia, m4968b(abstractC4020ia, z2), m4963a(abstractC4020ia, jElapsedRealtime)) : c4021ibM4967a;
    }

    /* JADX INFO: renamed from: a */
    public static C4021ib m4966a(AbstractC4020ia abstractC4020ia) throws C3944ff {
        return m4972d(abstractC4020ia, abstractC4020ia.isHttps());
    }

    /* JADX INFO: renamed from: a */
    public static C4021ib m4967a(AbstractC4020ia abstractC4020ia, AbstractC4020ia.b bVar, int i) throws C3944ff {
        try {
            m4973d(abstractC4020ia);
            abstractC4020ia.setDegradeType(bVar);
            abstractC4020ia.setReal_max_timeout(i);
            return new C4016hx().m5025c(abstractC4020ia);
        } catch (C3944ff e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new C3944ff(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4020ia.b m4965a(AbstractC4020ia abstractC4020ia, boolean z) {
        if (abstractC4020ia.getDegradeAbility() == AbstractC4020ia.a.FIX) {
            return AbstractC4020ia.b.FIX_NONDEGRADE;
        }
        if (abstractC4020ia.getDegradeAbility() == AbstractC4020ia.a.SINGLE) {
            return AbstractC4020ia.b.NEVER_GRADE;
        }
        return z ? AbstractC4020ia.b.FIRST_NONDEGRADE : AbstractC4020ia.b.NEVER_GRADE;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC4020ia.b m4968b(AbstractC4020ia abstractC4020ia, boolean z) {
        return abstractC4020ia.getDegradeAbility() == AbstractC4020ia.a.FIX ? z ? AbstractC4020ia.b.FIX_DEGRADE_BYERROR : AbstractC4020ia.b.FIX_DEGRADE_ONLY : z ? AbstractC4020ia.b.DEGRADE_BYERROR : AbstractC4020ia.b.DEGRADE_ONLY;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4969b(AbstractC4020ia abstractC4020ia) throws C3944ff {
        m4973d(abstractC4020ia);
        try {
            String ipv6url = abstractC4020ia.getIPV6URL();
            if (TextUtils.isEmpty(ipv6url)) {
                return false;
            }
            String host = new URL(ipv6url).getHost();
            if (!TextUtils.isEmpty(abstractC4020ia.getIPDNSName())) {
                host = abstractC4020ia.getIPDNSName();
            }
            return C3946fh.m4342g(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4971c(AbstractC4020ia abstractC4020ia) throws C3944ff {
        m4973d(abstractC4020ia);
        try {
            if (!m4969b(abstractC4020ia)) {
                return true;
            }
            if (abstractC4020ia.getURL().equals(abstractC4020ia.getIPV6URL()) || abstractC4020ia.getDegradeAbility() == AbstractC4020ia.a.SINGLE) {
                return false;
            }
            if (!C3946fh.f6701h) {
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static int m4970c(AbstractC4020ia abstractC4020ia, boolean z) {
        try {
            m4973d(abstractC4020ia);
            int conntectionTimeout = abstractC4020ia.getConntectionTimeout();
            int i = C3946fh.f6698e;
            if (abstractC4020ia.getDegradeAbility() != AbstractC4020ia.a.FIX) {
                if (abstractC4020ia.getDegradeAbility() != AbstractC4020ia.a.SINGLE && conntectionTimeout >= i && z) {
                    return i;
                }
            }
            return conntectionTimeout;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m4963a(AbstractC4020ia abstractC4020ia, long j) {
        try {
            m4973d(abstractC4020ia);
            long jElapsedRealtime = 0;
            if (j != 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            }
            int conntectionTimeout = abstractC4020ia.getConntectionTimeout();
            if (abstractC4020ia.getDegradeAbility() != AbstractC4020ia.a.FIX && abstractC4020ia.getDegradeAbility() != AbstractC4020ia.a.SINGLE) {
                long j2 = conntectionTimeout;
                if (jElapsedRealtime < j2) {
                    long j3 = j2 - jElapsedRealtime;
                    if (j3 >= 1000) {
                        return (int) j3;
                    }
                }
                return Math.min(1000, abstractC4020ia.getConntectionTimeout());
            }
            return conntectionTimeout;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m4973d(AbstractC4020ia abstractC4020ia) throws C3944ff {
        if (abstractC4020ia == null) {
            throw new C3944ff("requeust is null");
        }
        if (abstractC4020ia.getURL() == null || "".equals(abstractC4020ia.getURL())) {
            throw new C3944ff("request url is empty");
        }
    }
}
