package com.baidu.mobads.sdk.internal;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.be */
/* JADX INFO: loaded from: classes2.dex */
public class C5726be {

    /* JADX INFO: renamed from: a */
    private static final String f21253a = "TaskScheduler";

    /* JADX INFO: renamed from: d */
    private static volatile C5726be f21254d;

    /* JADX INFO: renamed from: b */
    private ThreadPoolExecutor f21255b;

    /* JADX INFO: renamed from: c */
    private ScheduledThreadPoolExecutor f21256c;

    private C5726be() {
        m18170b();
    }

    /* JADX INFO: renamed from: a */
    public static C5726be m18169a() {
        if (f21254d == null) {
            synchronized (C5726be.class) {
                try {
                    if (f21254d == null) {
                        f21254d = new C5726be();
                    }
                } finally {
                }
            }
        }
        return f21254d;
    }

    /* JADX INFO: renamed from: b */
    private void m18170b() {
        this.f21255b = C5727bf.m18178a(1, 1);
        this.f21256c = C5727bf.m18176a(1);
    }

    /* JADX INFO: renamed from: a */
    public void m18174a(Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor;
        if (runnable == null || (threadPoolExecutor = this.f21255b) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        try {
            this.f21255b.submit(runnable);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18171a(AbstractRunnableC5799j abstractRunnableC5799j) {
        ThreadPoolExecutor threadPoolExecutor;
        if (abstractRunnableC5799j == null || (threadPoolExecutor = this.f21255b) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        try {
            abstractRunnableC5799j.m18566a(System.currentTimeMillis());
            ThreadPoolExecutor threadPoolExecutor2 = this.f21255b;
            abstractRunnableC5799j.m18569a((Future) ((threadPoolExecutor2 == null || threadPoolExecutor2.isShutdown()) ? null : (FutureTask) this.f21255b.submit(abstractRunnableC5799j)));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18173a(AbstractRunnableC5799j abstractRunnableC5799j, long j, TimeUnit timeUnit) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        if (abstractRunnableC5799j == null || (scheduledThreadPoolExecutor = this.f21256c) == null || scheduledThreadPoolExecutor.isShutdown()) {
            return;
        }
        try {
            abstractRunnableC5799j.m18566a(System.currentTimeMillis());
            abstractRunnableC5799j.m18569a((Future) this.f21256c.schedule(abstractRunnableC5799j, j, timeUnit));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18172a(AbstractRunnableC5799j abstractRunnableC5799j, long j, long j2, TimeUnit timeUnit) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        if (abstractRunnableC5799j == null || (scheduledThreadPoolExecutor = this.f21256c) == null || scheduledThreadPoolExecutor.isShutdown()) {
            return;
        }
        try {
            abstractRunnableC5799j.m18566a(System.currentTimeMillis());
            abstractRunnableC5799j.m18569a((Future) this.f21256c.scheduleAtFixedRate(abstractRunnableC5799j, j, j2, timeUnit));
        } catch (Throwable unused) {
        }
    }
}
