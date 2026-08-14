package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.m */
/* JADX INFO: loaded from: classes7.dex */
class C23374m {

    /* JADX INFO: renamed from: a */
    private final InterfaceC23377p f73238a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC23362a f73239b;

    /* JADX INFO: renamed from: f */
    private volatile Thread f73243f;

    /* JADX INFO: renamed from: g */
    private volatile boolean f73244g;

    /* JADX INFO: renamed from: c */
    private final Object f73240c = new Object();

    /* JADX INFO: renamed from: d */
    private final Object f73241d = new Object();

    /* JADX INFO: renamed from: h */
    private volatile int f73245h = -1;

    /* JADX INFO: renamed from: e */
    private final AtomicInteger f73242e = new AtomicInteger();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.m$b */
    public class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23374m.this.m80469e();
        }
    }

    public C23374m(InterfaceC23377p interfaceC23377p, InterfaceC23362a interfaceC23362a) {
        this.f73238a = (InterfaceC23377p) C23373l.m80458a(interfaceC23377p);
        this.f73239b = (InterfaceC23362a) C23373l.m80458a(interfaceC23362a);
    }

    /* JADX INFO: renamed from: a */
    private void m80463a() throws C23375n {
        int i = this.f73242e.get();
        if (i < 1) {
            return;
        }
        this.f73242e.set(0);
        throw new C23375n("Error reading source " + i + " times");
    }

    /* JADX INFO: renamed from: a */
    private void m80464a(long j, long j2) {
        m80475b(j, j2);
        synchronized (this.f73240c) {
            this.f73240c.notifyAll();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m80466b() {
        try {
            this.f73238a.close();
        } catch (C23375n e) {
            m80474a(new C23375n("Error closing source " + this.f73238a, e));
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m80467c() {
        return Thread.currentThread().isInterrupted() || this.f73244g;
    }

    /* JADX INFO: renamed from: d */
    private void m80468d() {
        this.f73245h = 100;
        mo80405a(this.f73245h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m80469e() {
        long jMo80445a = -1;
        long jMo80394b = 0;
        try {
            jMo80394b = this.f73239b.mo80394b();
            this.f73238a.mo80446a(jMo80394b);
            jMo80445a = this.f73238a.mo80445a();
            byte[] bArr = new byte[8192];
            while (true) {
                int iMo80444a = this.f73238a.mo80444a(bArr);
                if (iMo80444a == -1) {
                    m80471h();
                    m80468d();
                    break;
                }
                synchronized (this.f73241d) {
                    if (m80467c()) {
                        return;
                    } else {
                        this.f73239b.mo80393a(bArr, iMo80444a);
                    }
                }
                jMo80394b += (long) iMo80444a;
                m80464a(jMo80394b, jMo80445a);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private synchronized void m80470f() {
        try {
            boolean z = (this.f73243f == null || this.f73243f.getState() == Thread.State.TERMINATED) ? false : true;
            if (!this.f73244g && !this.f73239b.mo80395c() && !z) {
                this.f73243f = new Thread(new b(), "Source reader for " + this.f73238a);
                this.f73243f.start();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m80471h() {
        synchronized (this.f73241d) {
            try {
                if (!m80467c() && this.f73239b.mo80394b() == this.f73238a.mo80445a()) {
                    this.f73239b.mo80392a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m80472i() {
        synchronized (this.f73240c) {
            try {
                try {
                    this.f73240c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new C23375n("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m80473a(byte[] bArr, long j, int i) throws C23375n {
        C23376o.m80480a(bArr, j, i);
        while (!this.f73239b.mo80395c() && this.f73239b.mo80394b() < ((long) i) + j && !this.f73244g) {
            m80470f();
            m80472i();
            m80463a();
        }
        int iMo80391a = this.f73239b.mo80391a(bArr, j, i);
        if (this.f73239b.mo80395c() && this.f73245h != 100) {
            this.f73245h = 100;
            mo80405a(100);
        }
        return iMo80391a;
    }

    /* JADX INFO: renamed from: a */
    public void mo80405a(int i) {
    }

    /* JADX INFO: renamed from: a */
    public final void m80474a(Throwable th) {
        boolean z = th instanceof C23371j;
    }

    /* JADX INFO: renamed from: b */
    public void m80475b(long j, long j2) {
        int i = j2 == 0 ? 100 : (int) ((j / j2) * 100.0f);
        boolean z = i != this.f73245h;
        if (j2 >= 0 && z) {
            mo80405a(i);
        }
        this.f73245h = i;
    }

    /* JADX INFO: renamed from: g */
    public void m80476g() {
        synchronized (this.f73241d) {
            try {
                try {
                    this.f73244g = true;
                    if (this.f73243f != null) {
                        this.f73243f.interrupt();
                    }
                    this.f73239b.close();
                } catch (C23375n e) {
                    m80474a(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
