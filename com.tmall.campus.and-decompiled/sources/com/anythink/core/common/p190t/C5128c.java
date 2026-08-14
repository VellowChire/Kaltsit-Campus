package com.anythink.core.common.p190t;

import android.os.SystemClock;
import com.anythink.core.common.p117d.C4569s;

/* JADX INFO: renamed from: com.anythink.core.common.t.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5128c {

    /* JADX INFO: renamed from: a */
    long f17201a;

    /* JADX INFO: renamed from: b */
    long f17202b;

    /* JADX INFO: renamed from: c */
    Runnable f17203c;

    /* JADX INFO: renamed from: d */
    boolean f17204d;

    /* JADX INFO: renamed from: e */
    boolean f17205e;

    /* JADX INFO: renamed from: f */
    InterfaceRunnableC5127b f17206f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC5126a f17207g;

    private C5128c(long j, Runnable runnable) {
        this.f17204d = false;
        this.f17205e = true;
        this.f17207g = C5129d.m13894a();
        this.f17206f = new InterfaceRunnableC5127b() { // from class: com.anythink.core.common.t.c.1
            @Override // java.lang.Runnable
            public final void run() {
                C5128c c5128c = C5128c.this;
                c5128c.f17204d = false;
                c5128c.f17202b = -1L;
                if (c5128c.f17205e) {
                    C4569s.m8182b().m8293b(C5128c.this.f17203c);
                } else {
                    C4569s.m8182b();
                    C4569s.m8195c(C5128c.this.f17203c);
                }
            }
        };
        this.f17202b = j;
        this.f17203c = runnable;
    }

    public C5128c(long j, Runnable runnable, byte b) {
        this(j, runnable);
        this.f17205e = false;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m13891a() {
        if (this.f17202b >= 0 && !this.f17204d) {
            this.f17204d = true;
            this.f17201a = SystemClock.elapsedRealtime();
            this.f17207g.mo13889a(this.f17206f, this.f17202b, false);
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m13890c() {
        if (this.f17204d) {
            this.f17204d = false;
            this.f17202b -= SystemClock.elapsedRealtime() - this.f17201a;
            this.f17207g.mo13887a(this.f17206f);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m13892b() {
        this.f17204d = false;
        this.f17207g.mo13887a(this.f17206f);
        this.f17202b = -1L;
    }
}
