package com.kwad.sdk.utils.p1170a;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.kwad.sdk.utils.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class ExecutorC15543f implements Executor {
    private Runnable bsA;
    private Runnable bsB;

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        if (this.bsA == null) {
            this.bsA = m70776c(runnable);
            C15541d.getExecutor().execute(this.bsA);
        } else {
            if (this.bsB == null) {
                this.bsB = m70776c(runnable);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private Runnable m70776c(final Runnable runnable) {
        return new Runnable() { // from class: com.kwad.sdk.utils.a.f.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } finally {
                    ExecutorC15543f.this.scheduleNext();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void scheduleNext() {
        Runnable runnable = this.bsB;
        this.bsA = runnable;
        this.bsB = null;
        if (runnable != null) {
            C15541d.getExecutor().execute(this.bsA);
        }
    }
}
