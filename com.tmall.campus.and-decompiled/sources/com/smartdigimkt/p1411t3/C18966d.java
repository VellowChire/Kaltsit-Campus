package com.smartdigimkt.p1411t3;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.smartdigimkt.t3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18966d {

    /* JADX INFO: renamed from: a */
    public long f70050a;

    /* JADX INFO: renamed from: b */
    public long f70051b;

    /* JADX INFO: renamed from: c */
    public final Runnable f70052c;

    /* JADX INFO: renamed from: d */
    public boolean f70053d = false;

    /* JADX INFO: renamed from: e */
    public final C18968f f70054e = C18969g.m77886a().f70062a;

    /* JADX INFO: renamed from: f */
    public final C18965c f70055f = new C18965c(this);

    public C18966d(long j, Runnable runnable) {
        this.f70051b = j;
        this.f70052c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77883a() {
        if (this.f70053d) {
            this.f70053d = false;
            this.f70051b -= SystemClock.elapsedRealtime() - this.f70050a;
            this.f70054e.mo77881a(this.f70055f);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m77884b() {
        if (this.f70051b >= 0 && !this.f70053d) {
            this.f70053d = true;
            this.f70050a = SystemClock.elapsedRealtime();
            this.f70054e.mo77882a(this.f70055f, this.f70051b);
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m77885c() {
        this.f70053d = false;
        this.f70054e.mo77881a(this.f70055f);
        this.f70051b = -1L;
    }
}
