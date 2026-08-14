package com.octopus.p1218ad.internal.p1261d;

import com.octopus.p1218ad.internal.p1260c.C17238f;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.o */
/* JADX INFO: compiled from: ProxyCache.java */
/* JADX INFO: loaded from: classes6.dex */
class C17279o {

    /* JADX INFO: renamed from: a */
    private final InterfaceC17282r f63874a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC17254a f63875b;

    /* JADX INFO: renamed from: f */
    private volatile Thread f63879f;

    /* JADX INFO: renamed from: g */
    private volatile boolean f63880g;

    /* JADX INFO: renamed from: c */
    private final Object f63876c = new Object();

    /* JADX INFO: renamed from: d */
    private final Object f63877d = new Object();

    /* JADX INFO: renamed from: h */
    private volatile int f63881h = -1;

    /* JADX INFO: renamed from: e */
    private final AtomicInteger f63878e = new AtomicInteger();

    /* JADX INFO: renamed from: a */
    public void mo75239a(int i) {
    }

    public C17279o(InterfaceC17282r interfaceC17282r, InterfaceC17254a interfaceC17254a) {
        this.f63874a = (InterfaceC17282r) C17278n.m75292a(interfaceC17282r);
        this.f63875b = (InterfaceC17254a) C17278n.m75292a(interfaceC17254a);
    }

    /* JADX INFO: renamed from: a */
    public int m75307a(byte[] bArr, long j, int i) throws C17280p {
        C17281q.m75314a(bArr, j, i);
        while (!this.f63875b.mo75204d() && this.f63875b.mo75200a() < ((long) i) + j && !this.f63880g) {
            m75300c();
            m75301d();
            m75298b();
        }
        int iMo75199a = this.f63875b.mo75199a(bArr, j, i);
        mo75239a(this.f63881h);
        if (this.f63875b.mo75204d() && this.f63881h != 100) {
            this.f63881h = 100;
            mo75239a(100);
        }
        return iMo75199a;
    }

    /* JADX INFO: renamed from: b */
    private void m75298b() throws C17280p {
        int i = this.f63878e.get();
        if (i < 1) {
            return;
        }
        this.f63878e.set(0);
        throw new C17280p("Error reading source " + i + " times");
    }

    /* JADX INFO: renamed from: a */
    public void m75308a() {
        synchronized (this.f63877d) {
            try {
                C17238f.m75098b(C17238f.f63750s, "Shutdown proxy for " + this.f63874a);
                try {
                    this.f63880g = true;
                    if (this.f63879f != null) {
                        this.f63879f.interrupt();
                    }
                    this.f63875b.mo75202b();
                } catch (C17280p e) {
                    m75310a(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m75300c() throws C17280p {
        try {
            boolean z = (this.f63879f == null || this.f63879f.getState() == Thread.State.TERMINATED) ? false : true;
            if (!this.f63880g && !this.f63875b.mo75204d() && !z) {
                this.f63879f = new Thread(new a(), "Source reader for " + this.f63874a);
                this.f63879f.start();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m75301d() throws C17280p {
        synchronized (this.f63876c) {
            try {
                try {
                    this.f63876c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new C17280p("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m75299b(long j, long j2) {
        m75309a(j, j2);
        synchronized (this.f63876c) {
            this.f63876c.notifyAll();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75309a(long j, long j2) {
        int i = j2 == 0 ? 100 : (int) ((j / j2) * 100.0f);
        boolean z = i != this.f63881h;
        if (j2 >= 0 && z) {
            mo75239a(i);
        }
        this.f63881h = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m75302e() {
        long jMo75278a = -1;
        long jMo75200a = 0;
        try {
            jMo75200a = this.f63875b.mo75200a();
            this.f63874a.mo75279a(jMo75200a);
            jMo75278a = this.f63874a.mo75278a();
            byte[] bArr = new byte[8192];
            while (true) {
                int iMo75277a = this.f63874a.mo75277a(bArr);
                if (iMo75277a != -1) {
                    synchronized (this.f63877d) {
                        if (m75305h()) {
                            return;
                        } else {
                            this.f63875b.mo75201a(bArr, iMo75277a);
                        }
                    }
                    jMo75200a += (long) iMo75277a;
                    m75299b(jMo75200a, jMo75278a);
                } else {
                    m75304g();
                    m75303f();
                    break;
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m75303f() {
        this.f63881h = 100;
        mo75239a(this.f63881h);
    }

    /* JADX INFO: renamed from: g */
    private void m75304g() throws C17280p {
        synchronized (this.f63877d) {
            try {
                if (!m75305h() && this.f63875b.mo75200a() == this.f63874a.mo75278a()) {
                    this.f63875b.mo75203c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m75305h() {
        return Thread.currentThread().isInterrupted() || this.f63880g;
    }

    /* JADX INFO: renamed from: i */
    private void m75306i() {
        try {
            this.f63874a.mo75280b();
        } catch (C17280p e) {
            m75310a(new C17280p("Error closing source " + this.f63874a, e));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m75310a(Throwable th) {
        if (th instanceof C17276l) {
            C17238f.m75098b(C17238f.f63750s, "ProxyCache is interrupted");
        } else {
            C17238f.m75099b(C17238f.f63750s, "ProxyCache error", th);
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.d.o$a */
    /* JADX INFO: compiled from: ProxyCache.java */
    public class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C17279o.this.m75302e();
        }
    }
}
