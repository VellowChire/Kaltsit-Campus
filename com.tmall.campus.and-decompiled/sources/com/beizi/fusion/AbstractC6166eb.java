package com.beizi.fusion;

import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.eb */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6166eb {

    /* JADX INFO: renamed from: a */
    protected final int f23832a = 0;

    /* JADX INFO: renamed from: b */
    private final Runnable f23833b;

    /* JADX INFO: renamed from: c */
    private RunnableScheduledFuture f23834c;

    public AbstractC6166eb(Runnable runnable) {
        this.f23833b = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final void m21040a(long j, long j2, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorServiceMo19405b = mo19405b();
        if (scheduledExecutorServiceMo19405b != null) {
            m21038a(scheduledExecutorServiceMo19405b.scheduleWithFixedDelay(this.f23833b, j, j2, timeUnit));
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract ScheduledExecutorService mo19405b();

    /* JADX INFO: renamed from: c */
    public final void m21041c() {
        if (this.f23834c != null) {
            ScheduledExecutorService scheduledExecutorServiceMo19405b = mo19405b();
            if (scheduledExecutorServiceMo19405b instanceof ScheduledThreadPoolExecutor) {
                ((ScheduledThreadPoolExecutor) scheduledExecutorServiceMo19405b).remove(this.f23834c);
                this.f23834c = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Runnable m21039a() {
        return this.f23833b;
    }

    /* JADX INFO: renamed from: a */
    private void m21038a(ScheduledFuture scheduledFuture) {
        if (scheduledFuture instanceof RunnableScheduledFuture) {
            try {
                this.f23834c = (RunnableScheduledFuture) scheduledFuture;
            } catch (Throwable th) {
                AbstractC6556rm.m24193a(th);
                this.f23834c = null;
            }
        }
    }
}
