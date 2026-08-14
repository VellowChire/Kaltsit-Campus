package com.ubix.ssp.p1504ad.p1509e.p1520r;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.l */
/* JADX INFO: loaded from: classes7.dex */
public class C23221l {

    /* JADX INFO: renamed from: a */
    private static C23221l f72490a;

    /* JADX INFO: renamed from: b */
    private boolean f72491b = true;

    /* JADX INFO: renamed from: c */
    private final LinkedBlockingQueue<Runnable> f72492c = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: d */
    private final LinkedBlockingQueue<Runnable> f72493d = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.l$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.l$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    private C23221l() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C23221l m79562a() {
        try {
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
        if (f72490a == null) {
            f72490a = new C23221l();
        }
        return f72490a;
    }

    /* JADX INFO: renamed from: a */
    public void m79563a(Runnable runnable) {
        try {
            (this.f72491b ? this.f72492c : this.f72493d).put(runnable);
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79564a(boolean z) {
        LinkedBlockingQueue<Runnable> linkedBlockingQueue;
        Runnable bVar;
        this.f72491b = z;
        try {
            if (z) {
                linkedBlockingQueue = this.f72493d;
                bVar = new a();
            } else {
                linkedBlockingQueue = this.f72492c;
                bVar = new b();
            }
            linkedBlockingQueue.put(bVar);
        } catch (InterruptedException e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public Runnable m79565b() {
        try {
            return this.f72491b ? this.f72492c.poll() : this.f72493d.poll();
        } catch (Exception e) {
            C23217h.m79522a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public Runnable m79566c() {
        try {
            return this.f72491b ? this.f72492c.take() : this.f72493d.take();
        } catch (Exception e) {
            C23217h.m79522a(e);
            return null;
        }
    }
}
