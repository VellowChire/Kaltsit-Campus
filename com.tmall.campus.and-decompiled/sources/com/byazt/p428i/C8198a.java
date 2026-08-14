package com.byazt.p428i;

import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.byazt.p356et.C7703w;
import com.byazt.p384gb.C7955i;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.i.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 73, 63})
public class C8198a {

    /* JADX INFO: renamed from: a */
    public static final String f35821a = "a";

    /* JADX INFO: renamed from: mj */
    public static long f35822mj = -1;

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f35823vf;

    /* JADX INFO: renamed from: y */
    public static volatile C8198a f35824y;

    /* JADX INFO: renamed from: w */
    public long f35828w;

    /* JADX INFO: renamed from: t */
    public final C8209z f35827t = C8209z.m37256vf();

    /* JADX INFO: renamed from: dt */
    public final AtomicInteger f35825dt = new AtomicInteger();

    /* JADX INFO: renamed from: i */
    public final vf f35826i = new vf(C7955i.m35419vf());

    /* JADX INFO: renamed from: vf */
    public static C8198a m37235vf() {
        if (f35824y == null) {
            synchronized (C8198a.class) {
                try {
                    if (f35824y == null) {
                        f35824y = new C8198a();
                    }
                } finally {
                }
            }
        }
        return f35824y;
    }

    private C8198a() {
    }

    /* JADX INFO: renamed from: a */
    public void m37236a() {
        try {
            C8763vf.m40739t(f35821a, "startSampling: mSamplingCounter = " + this.f35825dt);
            if (this.f35825dt.getAndIncrement() == 0) {
                this.f35826i.m37241vf();
                this.f35828w = SystemClock.uptimeMillis();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public void m37238t() {
        try {
            C8763vf.m40739t(f35821a, "stopSampling: mSamplingCounter = " + this.f35825dt);
            if (this.f35825dt.decrementAndGet() == 0) {
                this.f35826i.m37240a();
                m37237mj();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    public static long m37233dt() {
        return TrafficStats.getTotalRxBytes() - TrafficStats.getMobileRxBytes();
    }

    /* JADX INFO: renamed from: i */
    public static void m37234i() {
        f35823vf = C7703w.m33475a(C9018t.m42238k());
    }

    /* JADX INFO: renamed from: w */
    public void m37239w() {
        long mobileRxBytes;
        try {
            m37234i();
            if (f35823vf) {
                mobileRxBytes = m37233dt();
            } else {
                mobileRxBytes = TrafficStats.getMobileRxBytes();
            }
            long j = f35822mj;
            long j2 = mobileRxBytes - j;
            if (j >= 0) {
                synchronized (this) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    this.f35827t.m37258vf(j2, jUptimeMillis - this.f35828w);
                    this.f35828w = jUptimeMillis;
                }
            }
            f35822mj = mobileRxBytes;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m37237mj() {
        m37239w();
        f35822mj = -1L;
    }

    /* JADX INFO: renamed from: com.byazt.i.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 73, 108})
    public class vf extends Handler {
        public vf(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            C8198a.this.m37239w();
            sendEmptyMessageDelayed(1, 1000L);
        }

        /* JADX INFO: renamed from: vf */
        public void m37241vf() {
            sendEmptyMessage(1);
        }

        /* JADX INFO: renamed from: a */
        public void m37240a() {
            removeMessages(1);
        }
    }
}
