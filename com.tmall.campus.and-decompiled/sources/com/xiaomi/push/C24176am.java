package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.xiaomi.push.am */
/* JADX INFO: loaded from: classes8.dex */
public class C24176am {

    /* JADX INFO: renamed from: a */
    public int f76062a;

    /* JADX INFO: renamed from: a */
    public Handler f76063a;

    /* JADX INFO: renamed from: a */
    public a f76064a;

    /* JADX INFO: renamed from: a */
    public volatile b f76065a;

    /* JADX INFO: renamed from: a */
    public volatile boolean f76066a;

    /* JADX INFO: renamed from: b */
    public final boolean f76067b;

    /* JADX INFO: renamed from: com.xiaomi.push.am$a */
    public class a extends Thread {

        /* JADX INFO: renamed from: a */
        public final LinkedBlockingQueue<b> f76069a;

        public a() {
            super("PackageProcessor");
            this.f76069a = new LinkedBlockingQueue<>();
        }

        /* JADX INFO: renamed from: a */
        public final void m84052a(int i, b bVar) {
            try {
                C24176am.this.f76063a.sendMessage(C24176am.this.f76063a.obtainMessage(i, bVar));
            } catch (Exception e) {
                AbstractC24090b.m83713a(e);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m84053a(b bVar) {
            try {
                this.f76069a.add(bVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = C24176am.this.f76062a > 0 ? C24176am.this.f76062a : LongCompanionObject.MAX_VALUE;
            while (!C24176am.this.f76066a) {
                try {
                    b bVarPoll = this.f76069a.poll(j, TimeUnit.SECONDS);
                    C24176am.this.f76065a = bVarPoll;
                    if (bVarPoll != null) {
                        m84052a(0, bVarPoll);
                        bVarPoll.mo84055b();
                        m84052a(1, bVarPoll);
                    } else if (C24176am.this.f76062a > 0) {
                        C24176am.this.m84049a();
                    }
                } catch (InterruptedException e) {
                    AbstractC24090b.m83713a(e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.am$b */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public void m84054a() {
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo84055b();

        /* JADX INFO: renamed from: c */
        public void mo84056c() {
        }
    }

    public C24176am(boolean z) {
        this(z, 0);
    }

    public C24176am(boolean z, int i) {
        this.f76063a = null;
        this.f76066a = false;
        this.f76062a = 0;
        this.f76063a = new HandlerC24177an(this, Looper.getMainLooper());
        this.f76067b = z;
        this.f76062a = i;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m84049a() {
        this.f76064a = null;
        this.f76066a = true;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84050a(b bVar) {
        try {
            if (this.f76064a == null) {
                a aVar = new a();
                this.f76064a = aVar;
                aVar.setDaemon(this.f76067b);
                this.f76066a = false;
                this.f76064a.start();
            }
            this.f76064a.m84053a(bVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84051a(b bVar, long j) {
        this.f76063a.postDelayed(new RunnableC24178ao(this, bVar), j);
    }
}
