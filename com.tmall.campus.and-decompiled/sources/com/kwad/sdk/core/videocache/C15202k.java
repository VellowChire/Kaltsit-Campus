package com.kwad.sdk.core.videocache;

import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15571az;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.k */
/* JADX INFO: loaded from: classes5.dex */
class C15202k {
    private final InterfaceC15204m bat;
    private final InterfaceC15178a bau;
    private volatile Thread bay;

    /* JADX INFO: renamed from: nK */
    private volatile boolean f59652nK;
    private final Object bav = new Object();
    private final Object baw = new Object();
    private volatile int baz = -1;
    private final AtomicInteger bax = new AtomicInteger();

    /* JADX INFO: renamed from: eM */
    public void mo69366eM(int i) {
    }

    public C15202k(InterfaceC15204m interfaceC15204m, InterfaceC15178a interfaceC15178a) {
        this.bat = (InterfaceC15204m) C15571az.checkNotNull(interfaceC15204m);
        this.bau = (InterfaceC15178a) C15571az.checkNotNull(interfaceC15178a);
    }

    /* JADX INFO: renamed from: a */
    public final int m69421a(byte[] bArr, long j, int i) throws ProxyCacheException {
        C15203l.m69422b(bArr, j, 1024);
        while (!this.bau.isCompleted() && this.bau.mo69328OV() < 1024 + j && !this.f59652nK) {
            m69413Pi();
            m69414Pj();
            m69412Ph();
        }
        int iMo69329a = this.bau.mo69329a(bArr, j, 1024);
        if (this.bau.isCompleted() && this.baz != 100) {
            this.baz = 100;
            mo69366eM(100);
        }
        return iMo69329a;
    }

    /* JADX INFO: renamed from: Ph */
    private void m69412Ph() throws ProxyCacheException {
        int i = this.bax.get();
        if (i <= 0) {
            return;
        }
        this.bax.set(0);
        throw new ProxyCacheException("Error reading source " + i + " times");
    }

    public final void shutdown() {
        synchronized (this.baw) {
            try {
                C14994c.m68247d("ProxyCache", "Shutdown proxy for " + this.bat);
                try {
                    this.f59652nK = true;
                    if (this.bay != null) {
                        this.bay.interrupt();
                    }
                    this.bau.close();
                } catch (ProxyCacheException e) {
                    onError(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Pi */
    private synchronized void m69413Pi() {
        try {
            byte b = 0;
            boolean z = (this.bay == null || this.bay.getState() == Thread.State.TERMINATED) ? false : true;
            if (!this.f59652nK && !this.bau.isCompleted() && !z) {
                this.bay = new Thread(new a(this, b), "Source reader for " + this.bat);
                this.bay.start();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Pj */
    private void m69414Pj() {
        synchronized (this.bav) {
            try {
                try {
                    this.bav.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m69419j(long j, long j2) {
        m69420k(j, j2);
        synchronized (this.bav) {
            this.bav.notifyAll();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m69420k(long j, long j2) {
        int i = j2 == 0 ? 100 : (int) ((j / j2) * 100.0f);
        boolean z = i != this.baz;
        if (j2 >= 0 && z) {
            mo69366eM(i);
        }
        this.baz = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r2 = r2 + ((long) r5);
     */
    /* JADX INFO: renamed from: Pk */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m69415Pk() {
        long length = -1;
        long jMo69328OV = 0;
        try {
            jMo69328OV = this.bau.mo69328OV();
            this.bat.mo69405aP(jMo69328OV);
            length = this.bat.length();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = this.bat.read(bArr);
                if (i != -1) {
                    synchronized (this.baw) {
                        if (isStopped()) {
                            break;
                        } else {
                            this.bau.mo69330d(bArr, i);
                        }
                    }
                } else {
                    tryComplete();
                    m69416Pl();
                    break;
                }
                m69419j(jMo69328OV, length);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: Pl */
    private void m69416Pl() {
        this.baz = 100;
        mo69366eM(this.baz);
    }

    private void tryComplete() {
        synchronized (this.baw) {
            try {
                if (!isStopped() && this.bau.mo69328OV() == this.bat.length()) {
                    this.bau.complete();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean isStopped() {
        return Thread.currentThread().isInterrupted() || this.f59652nK;
    }

    /* JADX INFO: renamed from: Pm */
    private void m69417Pm() {
        try {
            this.bat.close();
        } catch (ProxyCacheException e) {
            onError(new ProxyCacheException("Error closing source " + this.bat, e));
        }
    }

    private static void onError(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            C14994c.m68247d("ProxyCache", "ProxyCache is interrupted");
        } else {
            C14994c.m68249e("ProxyCache", "ProxyCache error");
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.videocache.k$a */
    public class a implements Runnable {
        private a() {
        }

        public /* synthetic */ a(C15202k c15202k, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            C15202k.this.m69415Pk();
        }
    }
}
