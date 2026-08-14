package com.anythink.core.common.p202v;

import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceC5126a;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;

/* JADX INFO: renamed from: com.anythink.core.common.v.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5181b {

    /* JADX INFO: renamed from: a */
    private volatile boolean f17583a;

    /* JADX INFO: renamed from: d */
    private volatile boolean f17586d;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5126a f17584b = C5129d.m13894a();

    /* JADX INFO: renamed from: c */
    private final InterfaceRunnableC5127b f17585c = new InterfaceRunnableC5127b() { // from class: com.anythink.core.common.v.b.1
        @Override // java.lang.Runnable
        public final void run() {
            if (AbstractC5181b.this.f17583a) {
                return;
            }
            AbstractC5181b.m14370b(AbstractC5181b.this);
            AbstractC5181b.this.mo7615d();
        }
    };

    /* JADX INFO: renamed from: e */
    private final InterfaceRunnableC5127b f17587e = new InterfaceRunnableC5127b() { // from class: com.anythink.core.common.v.b.2
        @Override // java.lang.Runnable
        public final void run() {
            if (AbstractC5181b.this.f17586d) {
                return;
            }
            AbstractC5181b.m14372d(AbstractC5181b.this);
            AbstractC5181b.this.mo7616e();
        }
    };

    /* JADX INFO: renamed from: d */
    public abstract void mo7615d();

    /* JADX INFO: renamed from: e */
    public abstract void mo7616e();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m14370b(AbstractC5181b abstractC5181b) {
        abstractC5181b.f17583a = true;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m14372d(AbstractC5181b abstractC5181b) {
        abstractC5181b.f17586d = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m14375a(long j) {
        this.f17584b.mo13889a(this.f17585c, j, false);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m14374a() {
        this.f17584b.mo13887a(this.f17585c);
    }

    /* JADX INFO: renamed from: f */
    private boolean m14373f() {
        return this.f17583a;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m14377b(long j) {
        this.f17584b.mo13889a(this.f17587e, j, false);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m14376b() {
        this.f17584b.mo13887a(this.f17587e);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14378c() {
        return this.f17586d;
    }
}
