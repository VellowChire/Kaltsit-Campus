package com.anythink.core.common.p186s.p187a;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.i */
/* JADX INFO: loaded from: classes2.dex */
final class ExecutorC5112i implements Executor {

    /* JADX INFO: renamed from: a */
    private Runnable f17123a;

    /* JADX INFO: renamed from: b */
    private Runnable f17124b;

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        if (this.f17123a == null) {
            this.f17123a = m13767a(runnable);
            C5111h.m13763a().execute(this.f17123a);
        } else {
            if (this.f17124b == null) {
                this.f17124b = m13767a(runnable);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private Runnable m13767a(final Runnable runnable) {
        return new Runnable() { // from class: com.anythink.core.common.s.a.i.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } finally {
                    ExecutorC5112i.this.m13768a();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m13768a() {
        Runnable runnable = this.f17124b;
        this.f17123a = runnable;
        this.f17124b = null;
        if (runnable != null) {
            C5111h.m13763a().execute(this.f17123a);
        }
    }
}
