package com.smartdigimkt.p1435x3;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.smartdigimkt.x3.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C19202e {

    /* JADX INFO: renamed from: c */
    public static volatile C19202e f70786c;

    /* JADX INFO: renamed from: a */
    public final C19199b f70787a = new C19199b();

    /* JADX INFO: renamed from: b */
    public final Handler f70788b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static C19202e m78157a() {
        if (f70786c == null) {
            synchronized (C19202e.class) {
                try {
                    if (f70786c == null) {
                        f70786c = new C19202e();
                    }
                } finally {
                }
            }
        }
        return f70786c;
    }

    /* JADX INFO: renamed from: b */
    public final void m78164b(Runnable runnable) {
        if (m78158b()) {
            m78163a(runnable, 0L, 13);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m78165c(Runnable runnable) {
        m78163a(runnable, 0L, 2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m78158b() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: a */
    public final void m78161a(AbstractRunnableC19204g abstractRunnableC19204g, int i) {
        try {
            this.f70787a.m78153a(abstractRunnableC19204g, i);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78159a(int i, Runnable runnable) {
        m78163a(runnable, 0L, i);
    }

    /* JADX INFO: renamed from: a */
    public final void m78163a(Runnable runnable, long j, int i) {
        if (runnable != null) {
            C19200c c19200c = new C19200c(j, runnable);
            Long.valueOf(System.currentTimeMillis() / 1000).intValue();
            m78161a(c19200c, i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78162a(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f70788b.post(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78160a(long j, Runnable runnable) {
        if (j <= 0 && Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f70788b.postDelayed(runnable, j);
        }
    }
}
