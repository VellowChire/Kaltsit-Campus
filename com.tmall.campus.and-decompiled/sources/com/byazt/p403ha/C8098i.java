package com.byazt.p403ha;

import com.byazt.jce.ThreadFactoryC8502dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.C10184t;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ha.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 977, 73})
public class C8098i extends ScheduledThreadPoolExecutor {

    /* JADX INFO: renamed from: vf */
    public final ConcurrentHashMap f34987vf;

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean z) {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
    }

    public C8098i(int i, ThreadFactory threadFactory) {
        super(i, new ThreadFactoryC8502dt(threadFactory, 8));
        this.f34987vf = new ConcurrentHashMap();
        m36363vf();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setThreadFactory(ThreadFactory threadFactory) {
        super.setThreadFactory(new ThreadFactoryC8502dt(threadFactory, 8));
    }

    /* JADX INFO: renamed from: vf */
    private void m36363vf() {
        if (!C10181g.f45999a.m49694i() || allowsCoreThreadTimeOut()) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        super.setKeepAliveTime(Math.max(10L, getKeepAliveTime(timeUnit)), timeUnit);
        super.allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        if (C10181g.f45999a.m49694i()) {
            try {
                ScheduledFuture<?> scheduledFutureSchedule = super.schedule(runnable, j, timeUnit);
                this.f34987vf.remove(runnable);
                return scheduledFutureSchedule;
            } catch (OutOfMemoryError unused) {
                C10184t.f46036vf.m49743vf("PThreadScheduledThreadPoolExecutor");
                C10181g c10181g = C10181g.f45999a;
                c10181g.m49697l().schedule(new Runnable() { // from class: com.byazt.ha.i.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C8098i.super.schedule(runnable, j, timeUnit);
                        C8098i.this.f34987vf.remove(runnable);
                    }
                }, c10181g.m49685dt(), TimeUnit.MILLISECONDS);
                return (ScheduledFuture) this.f34987vf.get(runnable);
            }
        }
        return super.schedule(runnable, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        if (C10181g.f45999a.m49694i()) {
            try {
                ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
                this.f34987vf.remove(runnable);
                return scheduledFutureScheduleAtFixedRate;
            } catch (OutOfMemoryError unused) {
                C10184t.f46036vf.m49743vf("PThreadScheduledThreadPoolExecutor");
                C10181g c10181g = C10181g.f45999a;
                c10181g.m49697l().schedule(new Runnable() { // from class: com.byazt.ha.i.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C8098i.super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
                        C8098i.this.f34987vf.remove(runnable);
                    }
                }, c10181g.m49685dt(), TimeUnit.MILLISECONDS);
                return (ScheduledFuture) this.f34987vf.get(runnable);
            }
        }
        return super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        if (C10181g.f45999a.m49694i()) {
            try {
                ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
                this.f34987vf.remove(runnable);
                return scheduledFutureScheduleWithFixedDelay;
            } catch (OutOfMemoryError unused) {
                C10184t.f46036vf.m49743vf("PThreadScheduledThreadPoolExecutor");
                C10181g c10181g = C10181g.f45999a;
                c10181g.m49697l().schedule(new Runnable() { // from class: com.byazt.ha.i.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C8098i.super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
                        C8098i.this.f34987vf.remove(runnable);
                    }
                }, c10181g.m49685dt(), TimeUnit.MILLISECONDS);
                return (ScheduledFuture) this.f34987vf.get(runnable);
            }
        }
        return super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j, final TimeUnit timeUnit) {
        if (C10181g.f45999a.m49694i()) {
            try {
                ScheduledFuture scheduledFutureSchedule = super.schedule(callable, j, timeUnit);
                this.f34987vf.remove(callable);
                return scheduledFutureSchedule;
            } catch (OutOfMemoryError unused) {
                C10184t.f46036vf.m49743vf("PThreadScheduledThreadPoolExecutor");
                C10181g c10181g = C10181g.f45999a;
                c10181g.m49697l().schedule(new Runnable() { // from class: com.byazt.ha.i.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C8098i.super.schedule(callable, j, timeUnit);
                        C8098i.this.f34987vf.remove(callable);
                    }
                }, c10181g.m49685dt(), TimeUnit.MILLISECONDS);
                return (ScheduledFuture) this.f34987vf.get(callable);
            }
        }
        return super.schedule(callable, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public RunnableScheduledFuture decorateTask(Runnable runnable, RunnableScheduledFuture runnableScheduledFuture) {
        if (C10181g.f45999a.m49694i()) {
            RunnableScheduledFuture runnableScheduledFuture2 = (RunnableScheduledFuture) this.f34987vf.get(runnable);
            if (runnableScheduledFuture2 != null) {
                return runnableScheduledFuture2;
            }
            RunnableScheduledFuture runnableScheduledFutureDecorateTask = super.decorateTask(runnable, runnableScheduledFuture);
            this.f34987vf.put(runnable, runnableScheduledFutureDecorateTask);
            return runnableScheduledFutureDecorateTask;
        }
        return super.decorateTask(runnable, runnableScheduledFuture);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public RunnableScheduledFuture decorateTask(Callable callable, RunnableScheduledFuture runnableScheduledFuture) {
        if (C10181g.f45999a.m49694i()) {
            RunnableScheduledFuture runnableScheduledFuture2 = (RunnableScheduledFuture) this.f34987vf.get(callable);
            if (runnableScheduledFuture2 != null) {
                return runnableScheduledFuture2;
            }
            RunnableScheduledFuture runnableScheduledFutureDecorateTask = super.decorateTask(callable, runnableScheduledFuture);
            this.f34987vf.put(callable, runnableScheduledFutureDecorateTask);
            return runnableScheduledFutureDecorateTask;
        }
        return super.decorateTask(callable, runnableScheduledFuture);
    }
}
