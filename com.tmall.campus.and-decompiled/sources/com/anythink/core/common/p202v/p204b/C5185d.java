package com.anythink.core.common.p202v.p204b;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.anythink.core.common.v.b.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5185d {

    /* JADX INFO: renamed from: a */
    public static final int f17604a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f17605b = 2;

    /* JADX INFO: renamed from: c */
    public static final int f17606c = 3;

    /* JADX INFO: renamed from: d */
    public static final int f17607d = 4;

    /* JADX INFO: renamed from: e */
    public static final int f17608e = 5;

    /* JADX INFO: renamed from: f */
    public static final int f17609f = 6;

    /* JADX INFO: renamed from: g */
    public static final int f17610g = 7;

    /* JADX INFO: renamed from: h */
    public static final int f17611h = 8;

    /* JADX INFO: renamed from: i */
    public static final int f17612i = 9;

    /* JADX INFO: renamed from: j */
    public static final int f17613j = 10;

    /* JADX INFO: renamed from: k */
    public static final int f17614k = 11;

    /* JADX INFO: renamed from: l */
    public static final int f17615l = 12;

    /* JADX INFO: renamed from: m */
    public static final int f17616m = 13;

    /* JADX INFO: renamed from: n */
    public static final int f17617n = 14;

    /* JADX INFO: renamed from: o */
    public static final int f17618o = 15;

    /* JADX INFO: renamed from: p */
    public static final int f17619p = 16;

    /* JADX INFO: renamed from: q */
    public static final int f17620q = 17;

    /* JADX INFO: renamed from: r */
    public static final int f17621r = 18;

    /* JADX INFO: renamed from: s */
    private static volatile C5185d f17622s;

    /* JADX INFO: renamed from: t */
    private final C5184c f17623t = new C5184c();

    /* JADX INFO: renamed from: d */
    private static void m14397d() {
    }

    private C5185d() {
    }

    /* JADX INFO: renamed from: a */
    public static C5185d m14395a() {
        if (f17622s == null) {
            synchronized (C5185d.class) {
                try {
                    if (f17622s == null) {
                        f17622s = new C5185d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17622s;
    }

    /* JADX INFO: renamed from: a */
    public final void m14403a(AbstractRunnableC5187f abstractRunnableC5187f, int i) {
        try {
            this.f17623t.m14393a(abstractRunnableC5187f, i);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14405a(Runnable runnable, int i) {
        m14407a(runnable, 0L, i);
    }

    /* JADX INFO: renamed from: e */
    private void m14398e(Runnable runnable) {
        m14411c(runnable);
    }

    /* JADX INFO: renamed from: c */
    public final void m14411c(Runnable runnable) {
        if (m14399e()) {
            m14409b(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14406a(Runnable runnable, long j) {
        m14407a(runnable, j, 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m14407a(final Runnable runnable, final long j, int i) {
        if (runnable != null) {
            AbstractRunnableC5187f abstractRunnableC5187f = new AbstractRunnableC5187f() { // from class: com.anythink.core.common.v.b.d.1
                @Override // com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f
                /* JADX INFO: renamed from: a */
                public final void mo11641a() {
                    long j2 = j;
                    if (j2 > 0) {
                        try {
                            Thread.sleep(j2);
                        } catch (InterruptedException unused) {
                        }
                    }
                    runnable.run();
                }
            };
            abstractRunnableC5187f.m14417a(Long.valueOf(System.currentTimeMillis() / 1000).intValue());
            m14403a(abstractRunnableC5187f, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m14412d(final Runnable runnable) {
        if (TextUtils.equals(Thread.currentThread().getName(), C5184c.m14388b(6))) {
            runnable.run();
        } else if (runnable != null) {
            AbstractRunnableC5187f abstractRunnableC5187f = new AbstractRunnableC5187f() { // from class: com.anythink.core.common.v.b.d.2
                @Override // com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f
                /* JADX INFO: renamed from: a */
                public final void mo11641a() {
                    runnable.run();
                }
            };
            abstractRunnableC5187f.m14417a(Long.valueOf(System.currentTimeMillis() / 1000).intValue());
            m14403a(abstractRunnableC5187f, 6);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m14396b(Runnable runnable, long j) {
        m14407a(runnable, j, 2);
    }

    /* JADX INFO: renamed from: a */
    public final Handler m14402a(int i) {
        return this.f17623t.m14391a(i);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m14399e() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: b */
    public final Executor m14408b() {
        C5184c c5184c = this.f17623t;
        if (c5184c != null) {
            return c5184c.m14392a();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final ExecutorService m14410c() {
        C5184c c5184c = this.f17623t;
        if (c5184c != null) {
            return c5184c.m14394b();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m14404a(Runnable runnable) {
        m14407a(runnable, 0L, 2);
    }

    /* JADX INFO: renamed from: b */
    public final void m14409b(Runnable runnable) {
        m14407a(runnable, 0L, 13);
    }

    /* JADX INFO: renamed from: f */
    private void m14400f(Runnable runnable) {
        m14407a(runnable, 0L, 2);
    }

    /* JADX INFO: renamed from: g */
    private void m14401g(Runnable runnable) {
        m14407a(runnable, 0L, 2);
    }
}
