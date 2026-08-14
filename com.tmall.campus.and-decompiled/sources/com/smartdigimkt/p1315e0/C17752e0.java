package com.smartdigimkt.p1315e0;

import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.smartdigimkt.e0.e0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17752e0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC17743a f65667a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17750d0 f65668b;

    /* JADX INFO: renamed from: c */
    public int f65669c;

    /* JADX INFO: renamed from: d */
    public Object f65670d;

    /* JADX INFO: renamed from: e */
    public final Handler f65671e;

    /* JADX INFO: renamed from: f */
    public boolean f65672f;

    /* JADX INFO: renamed from: g */
    public boolean f65673g;

    /* JADX INFO: renamed from: h */
    public boolean f65674h;

    public C17752e0(C17772p c17772p, AbstractC17743a abstractC17743a, AbstractC17770n0 abstractC17770n0, int i, Handler handler) {
        this.f65668b = c17772p;
        this.f65667a = abstractC17743a;
        this.f65671e = handler;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76661a() {
        boolean z;
        if (!this.f65672f) {
            throw new IllegalStateException();
        }
        if (this.f65671e.getLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException();
        }
        long jElapsedRealtime = 500;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() + 500;
        while (true) {
            z = this.f65674h;
            if (z || jElapsedRealtime <= 0) {
                break;
            }
            wait(jElapsedRealtime);
            jElapsedRealtime = jElapsedRealtime2 - SystemClock.elapsedRealtime();
        }
        if (!z) {
            throw new TimeoutException("Message delivery time out");
        }
    }

    /* JADX INFO: renamed from: b */
    public final C17752e0 m76663b() {
        if (!(!this.f65672f)) {
            throw new IllegalStateException();
        }
        this.f65672f = true;
        C17772p c17772p = (C17772p) this.f65668b;
        synchronized (c17772p) {
            if (c17772p.f65775u) {
                Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
                m76662a(false);
            } else {
                c17772p.f65760f.f70360a.obtainMessage(14, this).sendToTarget();
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76662a(boolean z) {
        this.f65673g = z | this.f65673g;
        this.f65674h = true;
        notifyAll();
    }
}
