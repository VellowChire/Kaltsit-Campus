package com.smartdigimkt.p1414u0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.smartdigimkt.p1346j0.InterfaceC18100k;
import com.smartdigimkt.p1395r0.C18543e0;
import com.smartdigimkt.p1395r0.C18544f;
import com.smartdigimkt.p1395r0.C18550i;
import com.smartdigimkt.p1395r0.C18557l0;
import com.smartdigimkt.p1395r0.C18568w;
import com.smartdigimkt.p1395r0.C18569x;
import com.smartdigimkt.p1395r0.C18570y;
import com.smartdigimkt.p1395r0.C18571z;
import com.smartdigimkt.p1395r0.RunnableC18565t;
import com.smartdigimkt.p1420v0.AbstractC19098r;
import java.io.IOException;

/* JADX INFO: renamed from: com.smartdigimkt.u0.w */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerC18997w extends Handler implements Runnable {

    /* JADX INFO: renamed from: a */
    public final int f70135a;

    /* JADX INFO: renamed from: b */
    public final C18544f f70136b;

    /* JADX INFO: renamed from: c */
    public final long f70137c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18996v f70138d;

    /* JADX INFO: renamed from: e */
    public IOException f70139e;

    /* JADX INFO: renamed from: f */
    public int f70140f;

    /* JADX INFO: renamed from: g */
    public volatile Thread f70141g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f70142h;

    /* JADX INFO: renamed from: i */
    public volatile boolean f70143i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C18973a0 f70144j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC18997w(C18973a0 c18973a0, Looper looper, C18544f c18544f, InterfaceC18996v interfaceC18996v, int i, long j) {
        super(looper);
        this.f70144j = c18973a0;
        this.f70136b = c18544f;
        this.f70138d = interfaceC18996v;
        this.f70135a = i;
        this.f70137c = j;
    }

    /* JADX INFO: renamed from: a */
    public final void m77903a(boolean z) {
        this.f70143i = z;
        this.f70139e = null;
        if (hasMessages(0)) {
            removeMessages(0);
            if (!z) {
                sendEmptyMessage(1);
            }
        } else {
            this.f70142h = true;
            this.f70136b.f68425f = true;
            if (this.f70141g != null) {
                this.f70141g.interrupt();
            }
        }
        if (z) {
            this.f70144j.f70068b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((C18550i) this.f70138d).m77537a(this.f70136b, jElapsedRealtime, jElapsedRealtime - this.f70137c, true);
            this.f70138d = null;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        char c;
        InterfaceC18100k interfaceC18100k;
        if (this.f70143i) {
            return;
        }
        int i = message.what;
        if (i == 0) {
            this.f70139e = null;
            C18973a0 c18973a0 = this.f70144j;
            c18973a0.f70067a.execute(c18973a0.f70068b);
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.f70144j.f70068b = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.f70137c;
        if (this.f70142h) {
            ((C18550i) this.f70138d).m77537a(this.f70136b, jElapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 1) {
            ((C18550i) this.f70138d).m77537a(this.f70136b, jElapsedRealtime, j, false);
            return;
        }
        if (i2 == 2) {
            try {
                ((C18550i) this.f70138d).m77536a(this.f70136b, jElapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                Log.e("LoadTask", "Unexpected exception handling load completed", e);
                this.f70144j.f70069c = new C19000z(e);
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f70139e = iOException;
        InterfaceC18996v interfaceC18996v = this.f70138d;
        C18544f c18544f = this.f70136b;
        C18550i c18550i = (C18550i) interfaceC18996v;
        c18550i.getClass();
        boolean z = iOException instanceof C18557l0;
        C18569x c18569x = c18550i.f68455d;
        C18985k c18985k = c18544f.f68428i;
        long j2 = c18544f.f68427h;
        long j3 = c18550i.f68440A;
        C18570y c18570y = new C18570y();
        c18569x.m77547a(j2);
        c18569x.m77547a(j3);
        C18571z c18571z = new C18571z();
        for (C18568w c18568w : c18569x.f68523c) {
            C18569x.m77546a(c18568w.f68519a, new RunnableC18565t(c18569x, c18568w.f68520b, c18570y, c18571z, iOException, z));
            c18569x = c18569x;
        }
        if (c18550i.f68445F == -1) {
            c18550i.f68445F = c18544f.f68429j;
        }
        if (z) {
            c = 3;
        } else {
            int iM77540f = c18550i.m77540f();
            boolean z2 = iM77540f > c18550i.f68449J;
            if (c18550i.f68445F == -1 && ((interfaceC18100k = c18550i.f68467p) == null || interfaceC18100k.mo77182b() == -9223372036854775807L)) {
                boolean z3 = c18550i.f68471t;
                if (z3 && !c18550i.f68474w && c18550i.f68447H == -9223372036854775807L) {
                    c18550i.f68448I = true;
                    c = 2;
                } else {
                    c18550i.f68474w = z3;
                    c18550i.f68446G = 0L;
                    c18550i.f68449J = 0;
                    for (C18543e0 c18543e0 : c18550i.f68468q) {
                        c18543e0.m77532d();
                    }
                    c18544f.f68424e.f67123a = 0L;
                    c18544f.f68427h = 0L;
                    c18544f.f68426g = true;
                }
            } else {
                c18550i.f68449J = iM77540f;
            }
            c = z2 ? (char) 1 : (char) 0;
        }
        if (c == 3) {
            this.f70144j.f70069c = this.f70139e;
            return;
        }
        if (c != 2) {
            int i3 = c == 1 ? 1 : this.f70140f + 1;
            this.f70140f = i3;
            long jMin = Math.min((i3 - 1) * 1000, 5000);
            C18973a0 c18973a02 = this.f70144j;
            if (c18973a02.f70068b != null) {
                throw new IllegalStateException();
            }
            c18973a02.f70068b = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(0, jMin);
            } else {
                this.f70139e = null;
                c18973a02.f70067a.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f70141g = Thread.currentThread();
            if (!this.f70142h) {
                AbstractC19098r.m78034a("load:".concat(this.f70136b.getClass().getSimpleName()));
                try {
                    this.f70136b.m77533a();
                    AbstractC19098r.m78033a();
                } catch (Throwable th) {
                    AbstractC19098r.m78033a();
                    throw th;
                }
            }
            if (this.f70143i) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.f70143i) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Error e2) {
            Log.e("LoadTask", "Unexpected error loading stream", e2);
            if (!this.f70143i) {
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (InterruptedException unused) {
            if (!this.f70142h) {
                throw new IllegalStateException();
            }
            if (this.f70143i) {
                return;
            }
            sendEmptyMessage(2);
        } catch (Exception e3) {
            Log.e("LoadTask", "Unexpected exception loading stream", e3);
            if (this.f70143i) {
                return;
            }
            obtainMessage(3, new C19000z(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            Log.e("LoadTask", "OutOfMemory error loading stream", e4);
            if (this.f70143i) {
                return;
            }
            obtainMessage(3, new C19000z(e4)).sendToTarget();
        }
    }
}
