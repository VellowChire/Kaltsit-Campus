package com.byazt.p311ct;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.byazt.p311ct.C7421a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ct.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 447, 73})
public final class C7423i {

    /* JADX INFO: renamed from: a */
    public static Handler f31252a;

    /* JADX INFO: renamed from: vf */
    public static HandlerThread f31253vf;

    /* JADX INFO: renamed from: fo */
    public volatile int f31255fo;

    /* JADX INFO: renamed from: g */
    public long f31256g;

    /* JADX INFO: renamed from: t */
    public final C7422dt f31260t;

    /* JADX INFO: renamed from: y */
    public volatile boolean f31262y;

    /* JADX INFO: renamed from: z */
    public volatile int f31263z;

    /* JADX INFO: renamed from: dt */
    public C7426w f31254dt = new C7426w();

    /* JADX INFO: renamed from: i */
    public C7426w f31257i = new C7426w();

    /* JADX INFO: renamed from: w */
    public C7426w f31261w = new C7426w();

    /* JADX INFO: renamed from: mj */
    public final Object f31259mj = new Object();

    /* JADX INFO: renamed from: l */
    public final Runnable f31258l = new Runnable() { // from class: com.byazt.ct.i.1
        @Override // java.lang.Runnable
        public void run() {
            float f;
            if (C7423i.this.f31262y) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (C7423i.this.f31256g == 0) {
                    f = 0.016f;
                } else {
                    f = (jUptimeMillis - C7423i.this.f31256g) / 1000.0f;
                    if (f > 0.033333335f) {
                        f = 0.033333335f;
                    }
                }
                C7423i.this.f31256g = jUptimeMillis;
                C7423i.this.f31260t.m31264vf(C7423i.this.f31255fo, C7423i.this.f31263z);
                C7423i.this.f31260t.update(f);
                C7423i.this.f31260t.m31265vf(C7423i.this.f31254dt);
                synchronized (C7423i.this.f31259mj) {
                    C7426w c7426w = C7423i.this.f31257i;
                    C7423i c7423i = C7423i.this;
                    c7423i.f31257i = c7423i.f31254dt;
                    C7423i.this.f31254dt = c7426w;
                }
                if (C7423i.this.f31262y) {
                    C7423i.m31278y().postDelayed(this, 16L);
                }
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static synchronized Handler m31278y() {
        try {
            if (f31253vf == null) {
                HandlerThread handlerThread = new HandlerThread("ugen-particle-physics", 10);
                f31253vf = handlerThread;
                handlerThread.start();
                f31252a = new Handler(f31253vf.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f31252a;
    }

    public C7423i(C7421a c7421a) {
        this.f31260t = new C7422dt(c7421a);
    }

    /* JADX INFO: renamed from: vf */
    public void m31285vf(int i, int i2) {
        this.f31255fo = i;
        this.f31263z = i2;
    }

    /* JADX INFO: renamed from: vf */
    public C7426w m31284vf() {
        C7426w c7426w;
        synchronized (this.f31259mj) {
            C7426w c7426w2 = this.f31261w;
            c7426w = this.f31257i;
            this.f31261w = c7426w;
            this.f31257i = c7426w2;
        }
        return c7426w;
    }

    /* JADX INFO: renamed from: a */
    public C7421a m31280a() {
        return this.f31260t.m31263a();
    }

    /* JADX INFO: renamed from: t */
    public C7421a.dt[] m31283t() {
        return this.f31260t.m31266vf();
    }

    /* JADX INFO: renamed from: dt */
    public void m31281dt() {
        if (this.f31262y) {
            return;
        }
        this.f31262y = true;
        this.f31256g = 0L;
        m31278y().post(this.f31258l);
    }

    /* JADX INFO: renamed from: i */
    public void m31282i() {
        this.f31262y = false;
        m31278y().removeCallbacks(this.f31258l);
    }

    /* JADX INFO: renamed from: w */
    public void m31286w() {
        m31282i();
        synchronized (this.f31259mj) {
            this.f31254dt = new C7426w();
            this.f31257i = new C7426w();
            this.f31261w = new C7426w();
        }
    }
}
