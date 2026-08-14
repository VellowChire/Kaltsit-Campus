package com.smartdigimkt.p1405s4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.smartdigimkt.s4.t */
/* JADX INFO: loaded from: classes6.dex */
public final class ExecutorC18892t implements Executor {

    /* JADX INFO: renamed from: a */
    public Runnable f68945a;

    /* JADX INFO: renamed from: b */
    public Runnable f68946b;

    /* JADX INFO: renamed from: a */
    public final void m77689a(Runnable runnable) {
        try {
            runnable.run();
            synchronized (this) {
                Runnable runnable2 = this.f68946b;
                this.f68945a = runnable2;
                this.f68946b = null;
                if (runnable2 != null) {
                    AbstractC18891s.m77687a().execute(this.f68945a);
                }
            }
        } catch (Throwable th) {
            m77688a();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Runnable m77690b(final Runnable runnable) {
        return new Runnable() { // from class: com.smartdigimkt.s4.t$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m77689a(runnable);
            }
        };
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        try {
            if (this.f68945a == null) {
                this.f68945a = m77690b(runnable);
                AbstractC18891s.m77687a().execute(this.f68945a);
            } else if (this.f68946b == null) {
                this.f68946b = m77690b(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77688a() {
        Runnable runnable = this.f68946b;
        this.f68945a = runnable;
        this.f68946b = null;
        if (runnable != null) {
            AbstractC18891s.m77687a().execute(this.f68945a);
        }
    }
}
