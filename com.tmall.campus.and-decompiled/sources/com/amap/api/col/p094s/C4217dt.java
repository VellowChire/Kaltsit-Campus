package com.amap.api.col.p094s;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.amap.api.col.p094s.AbstractC4218du;
import com.amap.api.maps.AMapException;

/* JADX INFO: renamed from: com.amap.api.col.s.dt */
/* JADX INFO: compiled from: NetManger.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4217dt extends C4212do {

    /* JADX INFO: renamed from: f */
    public static C4217dt f8841f;

    /* JADX INFO: renamed from: g */
    public Handler f8842g;

    /* JADX INFO: renamed from: b */
    public static C4217dt m6488b() {
        return m6489c();
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C4217dt m6489c() {
        try {
        } finally {
        }
        if (f8841f == null) {
            f8841f = new C4217dt();
        }
        return f8841f;
    }

    public C4217dt() {
        try {
            if (Looper.myLooper() == null) {
                this.f8842g = new a(Looper.getMainLooper(), (byte) 0);
            } else {
                this.f8842g = new a();
            }
        } catch (Throwable th) {
            C4198da.m6321c(th, "NetManger", "NetManger1");
            th.printStackTrace();
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static C4219dv m6490d(AbstractC4218du abstractC4218du, boolean z) throws C4160bq {
        byte[] bArr;
        C4212do.m6422d(abstractC4218du);
        abstractC4218du.m6498a(z ? AbstractC4218du.c.HTTPS : AbstractC4218du.c.HTTP);
        C4219dv c4219dvM6487a = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (C4212do.m6418b(abstractC4218du)) {
            boolean zM6420c = C4212do.m6420c(abstractC4218du);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                c4219dvM6487a = m6487a(abstractC4218du, C4212do.m6414a(abstractC4218du, zM6420c), C4212do.m6419c(abstractC4218du, zM6420c));
            } catch (C4160bq e) {
                if ((e.m5912f() == 21 && abstractC4218du.m6506o() == AbstractC4218du.a.INTERRUPT_IO) || !zM6420c) {
                    throw e;
                }
                z2 = true;
            }
        }
        return (c4219dvM6487a == null || (bArr = c4219dvM6487a.f8874a) == null || bArr.length <= 0) ? m6487a(abstractC4218du, C4212do.m6417b(abstractC4218du, z2), C4212do.m6412a(abstractC4218du, jElapsedRealtime)) : c4219dvM6487a;
    }

    /* JADX INFO: renamed from: e */
    public static C4219dv m6491e(AbstractC4218du abstractC4218du) throws C4160bq {
        return m6490d(abstractC4218du, abstractC4218du.m6509r());
    }

    /* JADX INFO: renamed from: a */
    public static C4219dv m6487a(AbstractC4218du abstractC4218du, AbstractC4218du.b bVar, int i) throws C4160bq {
        try {
            C4212do.m6422d(abstractC4218du);
            abstractC4218du.m6497a(bVar);
            abstractC4218du.m6500c(i);
            return new C4215dr().m6459a(abstractC4218du);
        } catch (C4160bq e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new C4160bq(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dt$a */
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
