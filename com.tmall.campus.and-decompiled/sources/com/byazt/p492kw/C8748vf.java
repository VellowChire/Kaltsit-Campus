package com.byazt.p492kw;

import com.byazt.p403ha.C8099t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.kw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 16})
public class C8748vf extends C8732c {

    /* JADX INFO: renamed from: a */
    public static final long f38806a;

    /* JADX INFO: renamed from: dt */
    public static final long f38807dt;

    /* JADX INFO: renamed from: vf */
    public static C8748vf f38808vf;

    /* JADX INFO: renamed from: i */
    public boolean f38809i;

    /* JADX INFO: renamed from: mj */
    public long f38810mj;

    /* JADX INFO: renamed from: w */
    public C8748vf f38811w;

    /* JADX INFO: renamed from: m_ */
    public void mo40588m_() {
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f38806a = millis;
        f38807dt = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: renamed from: vf */
    public final void m40642vf() {
        if (this.f38809i) {
            return;
        }
        long jMo40511n_ = mo40511n_();
        boolean zMo40513t = mo40513t();
        if (jMo40511n_ != 0 || zMo40513t) {
            this.f38809i = true;
            m40636vf(this, jMo40511n_, zMo40513t);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static synchronized void m40636vf(C8748vf c8748vf, long j, boolean z) {
        if (f38808vf == null) {
            f38808vf = new C8748vf();
            vf vfVar = new vf();
            vfVar.setName("csj_watch_dog");
            try {
                vfVar.start();
            } catch (Throwable unused) {
            }
        }
        long jNanoTime = System.nanoTime();
        if (j != 0 && z) {
            c8748vf.f38810mj = Math.min(j, c8748vf.mo40512o_() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            c8748vf.f38810mj = j + jNanoTime;
        } else if (z) {
            c8748vf.f38810mj = c8748vf.mo40512o_();
        } else {
            throw new AssertionError();
        }
        long jM40634a = c8748vf.m40634a(jNanoTime);
        C8748vf c8748vf2 = f38808vf;
        while (true) {
            C8748vf c8748vf3 = c8748vf2.f38811w;
            if (c8748vf3 == null || jM40634a < c8748vf3.m40634a(jNanoTime)) {
                break;
            } else {
                c8748vf2 = c8748vf2.f38811w;
            }
        }
        c8748vf.f38811w = c8748vf2.f38811w;
        c8748vf2.f38811w = c8748vf;
        if (c8748vf2 == f38808vf) {
            C8748vf.class.notify();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m40638a() {
        if (!this.f38809i) {
            return false;
        }
        this.f38809i = false;
        return m40637vf(this);
    }

    /* JADX INFO: renamed from: vf */
    private static synchronized boolean m40637vf(C8748vf c8748vf) {
        C8748vf c8748vf2 = f38808vf;
        while (c8748vf2 != null) {
            C8748vf c8748vf3 = c8748vf2.f38811w;
            if (c8748vf3 == c8748vf) {
                c8748vf2.f38811w = c8748vf.f38811w;
                c8748vf.f38811w = null;
                return false;
            }
            c8748vf2 = c8748vf3;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private long m40634a(long j) {
        return this.f38810mj - j;
    }

    /* JADX INFO: renamed from: vf */
    public final InterfaceC8739jq m40639vf(final InterfaceC8739jq interfaceC8739jq) {
        return new InterfaceC8739jq() { // from class: com.byazt.kw.vf.1
            @Override // com.byazt.p492kw.InterfaceC8739jq
            /* JADX INFO: renamed from: a_ */
            public void mo26979a_(C8746t c8746t, long j) throws IOException {
                try {
                    C8744ot.m40598vf(c8746t.f38803a, 0L, j);
                    while (true) {
                        long j2 = 0;
                        if (j <= 0) {
                            return;
                        }
                        C8742lg c8742lg = c8746t.f38804vf;
                        while (true) {
                            if (j2 >= 65536) {
                                break;
                            }
                            j2 += (long) (c8742lg.f38795t - c8742lg.f38791a);
                            if (j2 >= j) {
                                j2 = j;
                                break;
                            }
                            c8742lg = c8742lg.f38797w;
                        }
                        C8748vf.this.m40642vf();
                        try {
                            try {
                                interfaceC8739jq.mo26979a_(c8746t, j2);
                                j -= j2;
                                C8748vf.this.m40643vf(true);
                            } catch (IOException e) {
                                throw C8748vf.this.m40641vf(e);
                            }
                        } catch (Throwable th) {
                            C8748vf.this.m40643vf(false);
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    throw new IOException(e2);
                }
            }

            @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
            public void flush() throws IOException {
                C8748vf.this.m40642vf();
                try {
                    try {
                        interfaceC8739jq.flush();
                        C8748vf.this.m40643vf(true);
                    } catch (IOException e) {
                        throw C8748vf.this.m40641vf(e);
                    }
                } catch (Throwable th) {
                    C8748vf.this.m40643vf(false);
                    throw th;
                }
            }

            @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                C8748vf.this.m40642vf();
                try {
                    try {
                        interfaceC8739jq.close();
                        C8748vf.this.m40643vf(true);
                    } catch (IOException e) {
                        throw C8748vf.this.m40641vf(e);
                    }
                } catch (Throwable th) {
                    C8748vf.this.m40643vf(false);
                    throw th;
                }
            }

            @Override // com.byazt.p492kw.InterfaceC8739jq
            /* JADX INFO: renamed from: vf */
            public C8732c mo40572vf() {
                return C8748vf.this;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + interfaceC8739jq + ")";
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public final InterfaceC8747tn m40640vf(final InterfaceC8747tn interfaceC8747tn) {
        return new InterfaceC8747tn() { // from class: com.byazt.kw.vf.2
            @Override // com.byazt.p492kw.InterfaceC8747tn
            /* JADX INFO: renamed from: vf */
            public long mo35050vf(C8746t c8746t, long j) throws IOException {
                C8748vf.this.m40642vf();
                try {
                    try {
                        long jMo35050vf = interfaceC8747tn.mo35050vf(c8746t, j);
                        C8748vf.this.m40643vf(true);
                        return jMo35050vf;
                    } catch (IOException e) {
                        throw C8748vf.this.m40641vf(e);
                    }
                } catch (Throwable th) {
                    C8748vf.this.m40643vf(false);
                    throw th;
                }
            }

            @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                C8748vf.this.m40642vf();
                try {
                    try {
                        interfaceC8747tn.close();
                        C8748vf.this.m40643vf(true);
                    } catch (IOException e) {
                        throw C8748vf.this.m40641vf(e);
                    }
                } catch (Throwable th) {
                    C8748vf.this.m40643vf(false);
                    throw th;
                }
            }

            @Override // com.byazt.p492kw.InterfaceC8747tn
            /* JADX INFO: renamed from: vf */
            public C8732c mo35051vf() {
                return C8748vf.this;
            }

            public String toString() {
                return "AsyncTimeout.source(" + interfaceC8747tn + ")";
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public final void m40643vf(boolean z) throws IOException {
        if (m40638a() && z) {
            throw mo40587a((IOException) null);
        }
    }

    /* JADX INFO: renamed from: vf */
    public final IOException m40641vf(IOException iOException) throws IOException {
        return !m40638a() ? iOException : mo40587a(iOException);
    }

    /* JADX INFO: renamed from: a */
    public IOException mo40587a(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: com.byazt.kw.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1074, 303})
    public static final class vf extends C8099t {
        public vf() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
        
            r1.mo40588m_();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            while (true) {
                try {
                } catch (InterruptedException unused) {
                    continue;
                } catch (Throwable unused2) {
                    return;
                }
                synchronized (C8748vf.class) {
                    try {
                        C8748vf c8748vfM40635dt = C8748vf.m40635dt();
                        if (c8748vfM40635dt != null) {
                            if (c8748vfM40635dt == C8748vf.f38808vf) {
                                C8748vf.f38808vf = null;
                                return;
                            }
                            continue;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public static C8748vf m40635dt() throws InterruptedException {
        C8748vf c8748vf = f38808vf.f38811w;
        if (c8748vf == null) {
            long jNanoTime = System.nanoTime();
            C8748vf.class.wait(f38806a);
            if (f38808vf.f38811w != null || System.nanoTime() - jNanoTime < f38807dt) {
                return null;
            }
            return f38808vf;
        }
        long jM40634a = c8748vf.m40634a(System.nanoTime());
        if (jM40634a > 0) {
            long j = jM40634a / C11367C.MICROS_PER_SECOND;
            C8748vf.class.wait(j, (int) (jM40634a - (C11367C.MICROS_PER_SECOND * j)));
            return null;
        }
        f38808vf.f38811w = c8748vf.f38811w;
        c8748vf.f38811w = null;
        return c8748vf;
    }
}
