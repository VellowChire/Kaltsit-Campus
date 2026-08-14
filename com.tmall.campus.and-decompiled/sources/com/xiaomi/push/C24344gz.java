package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24340gv;
import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.XMPushService;
import java.util.Hashtable;

/* JADX INFO: renamed from: com.xiaomi.push.gz */
/* JADX INFO: loaded from: classes8.dex */
public class C24344gz {

    /* JADX INFO: renamed from: a */
    public static final int f76875a = EnumC24287ew.PING_RTT.m84774a();

    /* JADX INFO: renamed from: com.xiaomi.push.gz$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static Hashtable<Integer, Long> f76876a = new Hashtable<>();
    }

    /* JADX INFO: renamed from: a */
    public static void m85100a() {
        m85102a(0, f76875a);
    }

    /* JADX INFO: renamed from: a */
    public static void m85101a(int i) {
        C24288ex c24288exM85089a = C24342gx.m85088a().m85089a();
        c24288exM85089a.m84777a(EnumC24287ew.CHANNEL_STATS_COUNTER.m84774a());
        c24288exM85089a.m84789c(i);
        C24342gx.m85088a().m85095a(c24288exM85089a);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m85102a(int i, int i2) {
        try {
            if (i2 < 16777215) {
                a.f76876a.put(Integer.valueOf((i << 24) | i2), Long.valueOf(System.currentTimeMillis()));
            } else {
                AbstractC24090b.m83718d("stats key should less than 16777215");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85103a(int i, int i2, int i3, String str, int i4) {
        C24288ex c24288exM85089a = C24342gx.m85088a().m85089a();
        c24288exM85089a.m84776a((byte) i);
        c24288exM85089a.m84777a(i2);
        c24288exM85089a.m84784b(i3);
        c24288exM85089a.m84785b(str);
        c24288exM85089a.m84789c(i4);
        C24342gx.m85088a().m85095a(c24288exM85089a);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m85104a(int i, int i2, String str, int i3) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i4 = (i << 24) | i2;
            if (a.f76876a.containsKey(Integer.valueOf(i4))) {
                C24288ex c24288exM85089a = C24342gx.m85088a().m85089a();
                c24288exM85089a.m84777a(i2);
                c24288exM85089a.m84784b((int) (jCurrentTimeMillis - a.f76876a.get(Integer.valueOf(i4)).longValue()));
                c24288exM85089a.m84785b(str);
                if (i3 > -1) {
                    c24288exM85089a.m84789c(i3);
                }
                C24342gx.m85088a().m85095a(c24288exM85089a);
                a.f76876a.remove(Integer.valueOf(i2));
            } else {
                AbstractC24090b.m83718d("stats key not found");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85105a(XMPushService xMPushService, C24462aw.b bVar) {
        new C24337gs(xMPushService, bVar).m85074a();
    }

    /* JADX INFO: renamed from: a */
    public static void m85106a(String str, int i, Exception exc) {
        C24288ex c24288exM85089a = C24342gx.m85088a().m85089a();
        if (i > 0) {
            c24288exM85089a.m84777a(EnumC24287ew.GSLB_REQUEST_SUCCESS.m84774a());
            c24288exM85089a.m84785b(str);
            c24288exM85089a.m84784b(i);
            C24342gx.m85088a().m85095a(c24288exM85089a);
            return;
        }
        try {
            C24340gv.a aVarM85078a = C24340gv.m85078a(exc);
            c24288exM85089a.m84777a(aVarM85078a.f76854a.m84774a());
            c24288exM85089a.m84790c(aVarM85078a.f76855a);
            c24288exM85089a.m84785b(str);
            C24342gx.m85088a().m85095a(c24288exM85089a);
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85107a(String str, Exception exc) {
        try {
            C24340gv.a aVarM85080b = C24340gv.m85080b(exc);
            C24288ex c24288exM85089a = C24342gx.m85088a().m85089a();
            c24288exM85089a.m84777a(aVarM85080b.f76854a.m84774a());
            c24288exM85089a.m84790c(aVarM85080b.f76855a);
            c24288exM85089a.m84785b(str);
            C24342gx.m85088a().m85095a(c24288exM85089a);
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m85108a() {
        C24289ey c24289eyM85091a = C24342gx.m85088a().m85091a();
        if (c24289eyM85091a != null) {
            return C24388ip.m85766a(c24289eyM85091a);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m85109b() {
        m85104a(0, f76875a, null, -1);
    }

    /* JADX INFO: renamed from: b */
    public static void m85110b(String str, Exception exc) {
        try {
            C24340gv.a aVarM85082d = C24340gv.m85082d(exc);
            C24288ex c24288exM85089a = C24342gx.m85088a().m85089a();
            c24288exM85089a.m84777a(aVarM85082d.f76854a.m84774a());
            c24288exM85089a.m84790c(aVarM85082d.f76855a);
            c24288exM85089a.m84785b(str);
            C24342gx.m85088a().m85095a(c24288exM85089a);
        } catch (NullPointerException unused) {
        }
    }
}
