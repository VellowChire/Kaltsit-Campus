package com.anythink.core.common.p164n.p179c;

import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5035a extends C5058x {

    /* JADX INFO: renamed from: a */
    private static final int f16564a = 65536;

    /* JADX INFO: renamed from: b */
    static C5035a f16565b;

    /* JADX INFO: renamed from: d */
    private static final long f16566d;

    /* JADX INFO: renamed from: e */
    private static final long f16567e;

    /* JADX INFO: renamed from: f */
    private boolean f16568f;

    /* JADX INFO: renamed from: g */
    private C5035a f16569g;

    /* JADX INFO: renamed from: h */
    private long f16570h;

    /* JADX INFO: renamed from: a */
    public void mo12064a() {
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f16566d = millis;
        f16567e = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: renamed from: c */
    public final void m13024c() {
        if (this.f16568f) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jMo13214e_ = mo13214e_();
        boolean zMo13211b_ = mo13211b_();
        if (jMo13214e_ != 0 || zMo13211b_) {
            this.f16568f = true;
            m13018a(this, jMo13214e_, zMo13211b_);
        }
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m13018a(C5035a c5035a, long j, boolean z) {
        C5035a c5035a2;
        try {
            if (f16565b == null) {
                f16565b = new C5035a();
                new a().start();
            }
            long jNanoTime = System.nanoTime();
            if (j != 0 && z) {
                c5035a.f16570h = Math.min(j, c5035a.mo13212c_() - jNanoTime) + jNanoTime;
            } else if (j != 0) {
                c5035a.f16570h = j + jNanoTime;
            } else if (z) {
                c5035a.f16570h = c5035a.mo13212c_();
            } else {
                throw new AssertionError();
            }
            long j2 = c5035a.f16570h - jNanoTime;
            C5035a c5035a3 = f16565b;
            while (true) {
                c5035a2 = c5035a3.f16569g;
                if (c5035a2 == null || j2 < c5035a2.f16570h - jNanoTime) {
                    break;
                } else {
                    c5035a3 = c5035a2;
                }
            }
            c5035a.f16569g = c5035a2;
            c5035a3.f16569g = c5035a;
            if (c5035a3 == f16565b) {
                C5035a.class.notify();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m13025d() {
        if (!this.f16568f) {
            return false;
        }
        this.f16568f = false;
        return m13019a(this);
    }

    /* JADX INFO: renamed from: a */
    private static synchronized boolean m13019a(C5035a c5035a) {
        C5035a c5035a2 = f16565b;
        while (c5035a2 != null) {
            C5035a c5035a3 = c5035a2.f16569g;
            if (c5035a3 == c5035a) {
                c5035a2.f16569g = c5035a.f16569g;
                c5035a.f16569g = null;
                return false;
            }
            c5035a2 = c5035a3;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private long m13020b(long j) {
        return this.f16570h - j;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.c.a$1, reason: invalid class name */
    public class AnonymousClass1 implements InterfaceC5056v {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5056v f16571a;

        public AnonymousClass1(InterfaceC5056v interfaceC5056v) {
            this.f16571a = interfaceC5056v;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final void mo11955a(C5037c c5037c, long j) throws IOException {
            C5059y.m13265a(c5037c.f16580c, 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                C5053s c5053s = c5037c.f16579b;
                while (true) {
                    if (j2 >= 65536) {
                        break;
                    }
                    j2 += (long) (c5053s.f16650e - c5053s.f16649d);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    c5053s = c5053s.f16653h;
                }
                C5035a.this.m13024c();
                try {
                    try {
                        this.f16571a.mo11955a(c5037c, j2);
                        j -= j2;
                        C5035a.this.m13022a(true);
                    } catch (IOException e) {
                        throw C5035a.this.m13023b(e);
                    }
                } catch (Throwable th) {
                    C5035a.this.m13022a(false);
                    throw th;
                }
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
        public final void flush() throws IOException {
            C5035a.this.m13024c();
            try {
                try {
                    this.f16571a.flush();
                    C5035a.this.m13022a(true);
                } catch (IOException e) {
                    throw C5035a.this.m13023b(e);
                }
            } catch (Throwable th) {
                C5035a.this.m13022a(false);
                throw th;
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            C5035a.this.m13024c();
            try {
                try {
                    this.f16571a.close();
                    C5035a.this.m13022a(true);
                } catch (IOException e) {
                    throw C5035a.this.m13023b(e);
                }
            } catch (Throwable th) {
                C5035a.this.m13022a(false);
                throw th;
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final C5058x mo12194a() {
            return C5035a.this;
        }

        public final String toString() {
            return "AsyncTimeout.sink(" + this.f16571a + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC5056v m13016a(InterfaceC5056v interfaceC5056v) {
        return new AnonymousClass1(interfaceC5056v);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.c.a$2, reason: invalid class name */
    public class AnonymousClass2 implements InterfaceC5057w {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5057w f16573a;

        public AnonymousClass2(InterfaceC5057w interfaceC5057w) {
            this.f16573a = interfaceC5057w;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a_ */
        public final long mo11903a_(C5037c c5037c, long j) throws IOException {
            C5035a.this.m13024c();
            try {
                try {
                    long jMo11903a_ = this.f16573a.mo11903a_(c5037c, j);
                    C5035a.this.m13022a(true);
                    return jMo11903a_;
                } catch (IOException e) {
                    throw C5035a.this.m13023b(e);
                }
            } catch (Throwable th) {
                C5035a.this.m13022a(false);
                throw th;
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            C5035a.this.m13024c();
            try {
                try {
                    this.f16573a.close();
                    C5035a.this.m13022a(true);
                } catch (IOException e) {
                    throw C5035a.this.m13023b(e);
                }
            } catch (Throwable th) {
                C5035a.this.m13022a(false);
                throw th;
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a */
        public final C5058x mo11902a() {
            return C5035a.this;
        }

        public final String toString() {
            return "AsyncTimeout.source(" + this.f16573a + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC5057w m13017a(InterfaceC5057w interfaceC5057w) {
        return new AnonymousClass2(interfaceC5057w);
    }

    /* JADX INFO: renamed from: a */
    public final void m13022a(boolean z) throws IOException {
        if (m13025d() && z) {
            throw mo12340a((IOException) null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final IOException m13023b(IOException iOException) {
        return !m13025d() ? iOException : mo12340a(iOException);
    }

    /* JADX INFO: renamed from: a */
    public IOException mo12340a(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.c.a$a */
    public static final class a extends Thread {
        public a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
        
            r1.mo12064a();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            while (true) {
                synchronized (C5035a.class) {
                    try {
                        C5035a c5035aM13021e = C5035a.m13021e();
                        if (c5035aM13021e != null) {
                            if (c5035aM13021e == C5035a.f16565b) {
                                C5035a.f16565b = null;
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static C5035a m13021e() throws InterruptedException {
        C5035a c5035a = f16565b.f16569g;
        if (c5035a == null) {
            long jNanoTime = System.nanoTime();
            C5035a.class.wait(f16566d);
            if (f16565b.f16569g != null || System.nanoTime() - jNanoTime < f16567e) {
                return null;
            }
            return f16565b;
        }
        long jNanoTime2 = c5035a.f16570h - System.nanoTime();
        if (jNanoTime2 > 0) {
            long j = jNanoTime2 / C11367C.MICROS_PER_SECOND;
            C5035a.class.wait(j, (int) (jNanoTime2 - (C11367C.MICROS_PER_SECOND * j)));
            return null;
        }
        f16565b.f16569g = c5035a.f16569g;
        c5035a.f16569g = null;
        return c5035a;
    }
}
