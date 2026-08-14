package com.amap.api.col.p0933l;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.amap.api.col.p0933l.AbstractC4020ia;
import com.amap.api.col.p0933l.ThreadFactoryC4045iz;
import com.amap.api.maps.AMapException;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.hz */
/* JADX INFO: compiled from: NetManger.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4018hz extends C4012ht {

    /* JADX INFO: renamed from: f */
    public static C4018hz f7336f;

    /* JADX INFO: renamed from: g */
    public C4047ja f7337g;

    /* JADX INFO: renamed from: h */
    public Handler f7338h;

    /* JADX INFO: renamed from: b */
    public static C4018hz m5050b() {
        return m5048a(true);
    }

    /* JADX INFO: renamed from: c */
    public static C4018hz m5052c() {
        return m5048a(false);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4018hz m5048a(boolean z) {
        try {
            C4018hz c4018hz = f7336f;
            if (c4018hz == null) {
                f7336f = new C4018hz(z);
            } else if (z && c4018hz.f7337g == null) {
                c4018hz.f7337g = C4047ja.m5150a(new ThreadFactoryC4045iz.a().m5137a("amap-netmanger-threadpool-%d").m5139b());
            }
        } finally {
        }
        return f7336f;
    }

    public C4018hz(boolean z) {
        if (z) {
            try {
                this.f7337g = C4047ja.m5150a(new ThreadFactoryC4045iz.a().m5137a("amap-netmanger-threadpool-%d").m5139b());
            } catch (Throwable th) {
                C3987gv.m4789b(th, "NetManger", "NetManger1");
                th.printStackTrace();
                return;
            }
        }
        if (Looper.myLooper() == null) {
            this.f7338h = new a(Looper.getMainLooper(), (byte) 0);
        } else {
            this.f7338h = new a();
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static Map<String, String> m5053d(AbstractC4020ia abstractC4020ia, boolean z) throws C3944ff {
        C4012ht.m4973d(abstractC4020ia);
        abstractC4020ia.setHttpProtocol(z ? AbstractC4020ia.c.HTTPS : AbstractC4020ia.c.HTTP);
        Map<String, String> mapM5049a = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (C4012ht.m4969b(abstractC4020ia)) {
            boolean zM4971c = C4012ht.m4971c(abstractC4020ia);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                mapM5049a = m5049a(abstractC4020ia, C4012ht.m4965a(abstractC4020ia, zM4971c), C4012ht.m4970c(abstractC4020ia, zM4971c));
            } catch (C3944ff e) {
                if (!zM4971c) {
                    throw e;
                }
                z2 = true;
            }
        }
        return mapM5049a == null ? m5049a(abstractC4020ia, C4012ht.m4968b(abstractC4020ia, z2), C4012ht.m4963a(abstractC4020ia, jElapsedRealtime)) : mapM5049a;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m5049a(AbstractC4020ia abstractC4020ia, AbstractC4020ia.b bVar, int i) throws C3944ff {
        try {
            C4012ht.m4973d(abstractC4020ia);
            abstractC4020ia.setDegradeType(bVar);
            abstractC4020ia.setReal_max_timeout(i);
            return new C4016hx().m5015a(abstractC4020ia);
        } catch (C3944ff e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new C3944ff(AMapException.ERROR_UNKNOWN);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public static C4021ib m5055e(AbstractC4020ia abstractC4020ia, boolean z) throws C3944ff {
        byte[] bArr;
        C4012ht.m4973d(abstractC4020ia);
        abstractC4020ia.setHttpProtocol(z ? AbstractC4020ia.c.HTTPS : AbstractC4020ia.c.HTTP);
        C4021ib c4021ibM5051b = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (C4012ht.m4969b(abstractC4020ia)) {
            boolean zM4971c = C4012ht.m4971c(abstractC4020ia);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                c4021ibM5051b = m5051b(abstractC4020ia, C4012ht.m4965a(abstractC4020ia, zM4971c), C4012ht.m4970c(abstractC4020ia, zM4971c));
            } catch (C3944ff e) {
                if ((e.m4279f() == 21 && abstractC4020ia.getDegradeAbility() == AbstractC4020ia.a.INTERRUPT_IO) || !zM4971c) {
                    throw e;
                }
                z2 = true;
            }
        }
        return (c4021ibM5051b == null || (bArr = c4021ibM5051b.f7381a) == null || bArr.length <= 0) ? m5051b(abstractC4020ia, C4012ht.m4968b(abstractC4020ia, z2), C4012ht.m4963a(abstractC4020ia, jElapsedRealtime)) : c4021ibM5051b;
    }

    /* JADX INFO: renamed from: e */
    public static C4021ib m5054e(AbstractC4020ia abstractC4020ia) throws C3944ff {
        return m5055e(abstractC4020ia, abstractC4020ia.isHttps());
    }

    /* JADX INFO: renamed from: b */
    public static C4021ib m5051b(AbstractC4020ia abstractC4020ia, AbstractC4020ia.b bVar, int i) throws C3944ff {
        try {
            C4012ht.m4973d(abstractC4020ia);
            abstractC4020ia.setDegradeType(bVar);
            abstractC4020ia.setReal_max_timeout(i);
            return new C4016hx().m5022b(abstractC4020ia);
        } catch (C3944ff e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new C3944ff(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hz$a */
    /* JADX INFO: compiled from: NetManger.java */
    public static class a extends Handler {
        public /* synthetic */ a(Looper looper, byte b) {
            this(looper);
        }

        public a(Looper looper) {
            super(looper);
        }

        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                int i = message.what;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
