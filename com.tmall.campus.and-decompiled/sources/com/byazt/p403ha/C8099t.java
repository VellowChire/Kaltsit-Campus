package com.byazt.p403ha;

import com.byazt.jce.C8504mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.C10184t;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ha.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 977, 15})
public class C8099t extends Thread {
    public C8504mj proxy;

    @Override // java.lang.Thread
    public void interrupt() {
        C8504mj c8504mj = this.proxy;
        if (c8504mj != null) {
            c8504mj.interrupt();
        } else {
            super.interrupt();
        }
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        C8504mj c8504mj = this.proxy;
        return c8504mj != null ? c8504mj.isInterrupted() : super.isInterrupted();
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        try {
            try {
                if (isProxyEnable()) {
                    if (this.proxy == null) {
                        this.proxy = new C8504mj(this);
                    }
                    this.proxy.start();
                    return;
                }
                super.start();
            } catch (InternalError unused) {
            } catch (OutOfMemoryError unused2) {
                C10184t.f46036vf.m49743vf("PThread");
                C10181g c10181g = C10181g.f45999a;
                c10181g.m49697l().schedule(new Runnable() { // from class: com.byazt.ha.t.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C8099t.super.start();
                    }
                }, c10181g.m49685dt(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean isProxyEnable() {
        return C10181g.f45999a.m49682a(1);
    }

    public C8099t() {
    }

    public C8099t(Runnable runnable) {
        super(runnable);
    }

    public C8099t(String str) {
        super(str);
    }

    public C8099t(ThreadGroup threadGroup, Runnable runnable) {
        super(threadGroup, runnable);
    }

    public C8099t(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }

    public C8099t(Runnable runnable, String str) {
        super(runnable, str);
    }

    public C8099t(ThreadGroup threadGroup, Runnable runnable, String str) {
        super(threadGroup, runnable, str);
    }

    public C8099t(ThreadGroup threadGroup, Runnable runnable, String str, long j) {
        super(threadGroup, runnable, str, j);
    }
}
