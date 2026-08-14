package com.xiaomi.push.service;

import android.os.SystemClock;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: com.xiaomi.push.service.h */
/* JADX INFO: loaded from: classes8.dex */
public class C24506h {

    /* JADX INFO: renamed from: a */
    public static long f78091a;

    /* JADX INFO: renamed from: b */
    public static long f78092b;

    /* JADX INFO: renamed from: a */
    public final a f78093a;

    /* JADX INFO: renamed from: a */
    public final c f78094a;

    /* JADX INFO: renamed from: com.xiaomi.push.service.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final c f78095a;

        public a(c cVar) {
            this.f78095a = cVar;
        }

        public void finalize() throws Throwable {
            try {
                synchronized (this.f78095a) {
                    this.f78095a.f78102c = true;
                    this.f78095a.notify();
                }
            } finally {
                super.finalize();
            }
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.h$b */
    public static abstract class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public int f78096a;

        public b(int i) {
            this.f78096a = i;
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.h$c */
    public static final class c extends Thread {

        /* JADX INFO: renamed from: b */
        public boolean f78101b;

        /* JADX INFO: renamed from: c */
        public boolean f78102c;

        /* JADX INFO: renamed from: a */
        public volatile long f78097a = 0;

        /* JADX INFO: renamed from: a */
        public volatile boolean f78099a = false;

        /* JADX INFO: renamed from: b */
        public long f78100b = 50;

        /* JADX INFO: renamed from: a */
        public a f78098a = new a();

        /* JADX INFO: renamed from: com.xiaomi.push.service.h$c$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public int f78103a;

            /* JADX INFO: renamed from: a */
            public d[] f78104a;

            /* JADX INFO: renamed from: b */
            public int f78105b;

            /* JADX INFO: renamed from: c */
            public int f78106c;

            public a() {
                this.f78103a = 256;
                this.f78104a = new d[256];
                this.f78105b = 0;
                this.f78106c = 0;
            }

            /* JADX INFO: renamed from: a */
            public final int m86260a(d dVar) {
                int i = 0;
                while (true) {
                    d[] dVarArr = this.f78104a;
                    if (i >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i] == dVar) {
                        return i;
                    }
                    i++;
                }
            }

            /* JADX INFO: renamed from: a */
            public d m86261a() {
                return this.f78104a[0];
            }

            /* JADX INFO: renamed from: a */
            public void m86262a() {
                this.f78104a = new d[this.f78103a];
                this.f78105b = 0;
            }

            /* JADX INFO: renamed from: a */
            public void m86263a(int i) {
                for (int i2 = 0; i2 < this.f78105b; i2++) {
                    d dVar = this.f78104a[i2];
                    if (dVar.f78107a == i) {
                        dVar.m86273a();
                    }
                }
                m86268b();
            }

            /* JADX INFO: renamed from: a */
            public void m86264a(int i, b bVar) {
                for (int i2 = 0; i2 < this.f78105b; i2++) {
                    d dVar = this.f78104a[i2];
                    if (dVar.f78109a == bVar) {
                        dVar.m86273a();
                    }
                }
                m86268b();
            }

            /* JADX INFO: renamed from: a */
            public void m86265a(d dVar) {
                d[] dVarArr = this.f78104a;
                int length = dVarArr.length;
                int i = this.f78105b;
                if (length == i) {
                    d[] dVarArr2 = new d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f78104a = dVarArr2;
                }
                d[] dVarArr3 = this.f78104a;
                int i2 = this.f78105b;
                this.f78105b = i2 + 1;
                dVarArr3[i2] = dVar;
                m86270c();
            }

            /* JADX INFO: renamed from: a */
            public boolean m86266a() {
                return this.f78105b == 0;
            }

            /* JADX INFO: renamed from: a */
            public boolean m86267a(int i) {
                for (int i2 = 0; i2 < this.f78105b; i2++) {
                    if (this.f78104a[i2].f78107a == i) {
                        return true;
                    }
                }
                return false;
            }

            /* JADX INFO: renamed from: b */
            public void m86268b() {
                int i = 0;
                while (i < this.f78105b) {
                    if (this.f78104a[i].f78111a) {
                        this.f78106c++;
                        m86269b(i);
                        i--;
                    }
                    i++;
                }
            }

            /* JADX INFO: renamed from: b */
            public void m86269b(int i) {
                int i2;
                if (i < 0 || i >= (i2 = this.f78105b)) {
                    return;
                }
                d[] dVarArr = this.f78104a;
                int i3 = i2 - 1;
                this.f78105b = i3;
                dVarArr[i] = dVarArr[i3];
                dVarArr[i3] = null;
                m86271c(i);
            }

            /* JADX INFO: renamed from: c */
            public final void m86270c() {
                int i = this.f78105b;
                int i2 = i - 1;
                int i3 = (i - 2) / 2;
                while (true) {
                    d[] dVarArr = this.f78104a;
                    d dVar = dVarArr[i2];
                    long j = dVar.f78108a;
                    d dVar2 = dVarArr[i3];
                    if (j >= dVar2.f78108a) {
                        return;
                    }
                    dVarArr[i2] = dVar2;
                    dVarArr[i3] = dVar;
                    i2 = i3;
                    i3 = (i3 - 1) / 2;
                }
            }

            /* JADX INFO: renamed from: c */
            public final void m86271c(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.f78105b;
                    if (i2 >= i3 || i3 <= 0) {
                        return;
                    }
                    int i4 = i2 + 1;
                    if (i4 < i3) {
                        d[] dVarArr = this.f78104a;
                        if (dVarArr[i4].f78108a < dVarArr[i2].f78108a) {
                            i2 = i4;
                        }
                    }
                    d[] dVarArr2 = this.f78104a;
                    d dVar = dVarArr2[i];
                    long j = dVar.f78108a;
                    d dVar2 = dVarArr2[i2];
                    if (j < dVar2.f78108a) {
                        return;
                    }
                    dVarArr2[i] = dVar2;
                    dVarArr2[i2] = dVar;
                    int i5 = i2;
                    i2 = (i2 * 2) + 1;
                    i = i5;
                }
            }
        }

        public c(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m86256a() {
            this.f78101b = true;
            this.f78098a.m86262a();
            notify();
        }

        /* JADX INFO: renamed from: a */
        public final void m86257a(d dVar) {
            this.f78098a.m86265a(dVar);
            notify();
        }

        /* JADX INFO: renamed from: a */
        public boolean m86258a() {
            return this.f78099a && SystemClock.uptimeMillis() - this.f78097a > 600000;
        }

        /* JADX WARN: Code restructure failed: missing block: B:56:0x0096, code lost:
        
            r10.f78097a = android.os.SystemClock.uptimeMillis();
            r10.f78099a = true;
            r2.f78109a.run();
            r10.f78099a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00a7, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00a8, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00a9, code lost:
        
            r10.f78101b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00ac, code lost:
        
            throw r1;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            while (true) {
                synchronized (this) {
                    try {
                        if (this.f78101b) {
                            return;
                        }
                        if (!this.f78098a.m86266a()) {
                            long jM86242a = C24506h.m86242a();
                            d dVarM86261a = this.f78098a.m86261a();
                            synchronized (dVarM86261a.f78110a) {
                                try {
                                    if (dVarM86261a.f78111a) {
                                        this.f78098a.m86269b(0);
                                    } else {
                                        long j = dVarM86261a.f78108a - jM86242a;
                                        if (j > 0) {
                                            long j2 = this.f78100b;
                                            if (j > j2) {
                                                j = j2;
                                            }
                                            long j3 = j2 + 50;
                                            this.f78100b = j3;
                                            if (j3 > 500) {
                                                this.f78100b = 500L;
                                            }
                                            wait(j);
                                        } else {
                                            this.f78100b = 50L;
                                            synchronized (dVarM86261a.f78110a) {
                                                try {
                                                    int iM86260a = this.f78098a.m86261a().f78108a != dVarM86261a.f78108a ? this.f78098a.m86260a(dVarM86261a) : 0;
                                                    if (dVarM86261a.f78111a) {
                                                        a aVar = this.f78098a;
                                                        aVar.m86269b(aVar.m86260a(dVarM86261a));
                                                    } else {
                                                        dVarM86261a.m86272a(dVarM86261a.f78108a);
                                                        this.f78098a.m86269b(iM86260a);
                                                        dVarM86261a.f78108a = 0L;
                                                    }
                                                } finally {
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                        } else if (this.f78102c) {
                            return;
                        } else {
                            try {
                                wait();
                            } catch (InterruptedException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.h$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public int f78107a;

        /* JADX INFO: renamed from: a */
        public long f78108a;

        /* JADX INFO: renamed from: a */
        public b f78109a;

        /* JADX INFO: renamed from: a */
        public final Object f78110a = new Object();

        /* JADX INFO: renamed from: a */
        public boolean f78111a;

        /* JADX INFO: renamed from: b */
        public long f78112b;

        /* JADX INFO: renamed from: a */
        public void m86272a(long j) {
            synchronized (this.f78110a) {
                this.f78112b = j;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m86273a() {
            boolean z;
            synchronized (this.f78110a) {
                try {
                    z = !this.f78111a && this.f78108a > 0;
                    this.f78111a = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }
    }

    static {
        long jElapsedRealtime = SystemClock.elapsedRealtime() > 0 ? SystemClock.elapsedRealtime() : 0L;
        f78091a = jElapsedRealtime;
        f78092b = jElapsedRealtime;
    }

    public C24506h(String str) {
        this(str, false);
    }

    public C24506h(String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        c cVar = new c(str, z);
        this.f78094a = cVar;
        this.f78093a = new a(cVar);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized long m86242a() {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = f78092b;
            if (jElapsedRealtime > j) {
                f78091a += jElapsedRealtime - j;
            }
            f78092b = jElapsedRealtime;
        } catch (Throwable th) {
            throw th;
        }
        return f78091a;
    }

    /* JADX INFO: renamed from: a */
    public void m86243a() {
        AbstractC24090b.m83710a("quit. finalizer:" + this.f78093a);
        this.f78094a.m86256a();
    }

    /* JADX INFO: renamed from: a */
    public void m86244a(int i) {
        synchronized (this.f78094a) {
            this.f78094a.f78098a.m86263a(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86245a(int i, b bVar) {
        synchronized (this.f78094a) {
            this.f78094a.f78098a.m86264a(i, bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86246a(b bVar) {
        if (AbstractC24090b.m83698a() >= 1 || Thread.currentThread() == this.f78094a) {
            bVar.run();
        } else {
            AbstractC24090b.m83718d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86247a(b bVar, long j) {
        if (j >= 0) {
            m86251b(bVar, j);
            return;
        }
        throw new IllegalArgumentException("delay < 0: " + j);
    }

    /* JADX INFO: renamed from: a */
    public boolean m86248a() {
        return this.f78094a.m86258a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m86249a(int i) {
        boolean zM86267a;
        synchronized (this.f78094a) {
            zM86267a = this.f78094a.f78098a.m86267a(i);
        }
        return zM86267a;
    }

    /* JADX INFO: renamed from: b */
    public void m86250b() {
        synchronized (this.f78094a) {
            this.f78094a.f78098a.m86262a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m86251b(b bVar, long j) {
        synchronized (this.f78094a) {
            try {
                if (this.f78094a.f78101b) {
                    throw new IllegalStateException("Timer was canceled");
                }
                long jM86242a = j + m86242a();
                if (jM86242a < 0) {
                    throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + jM86242a);
                }
                d dVar = new d();
                dVar.f78107a = bVar.f78096a;
                dVar.f78109a = bVar;
                dVar.f78108a = jM86242a;
                this.f78094a.m86257a(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
