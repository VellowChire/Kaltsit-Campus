package com.p1450ta.audid.utils;

import com.alipay.sdk.p048m.p087u.C3774b;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class Handler2Executor {
    public static final AtomicInteger integer = new AtomicInteger();
    public ScheduledThreadPoolExecutor schedule;

    public static class HandlerThreadFactory implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "UtdidHandlerThread:" + Handler2Executor.integer.getAndIncrement());
        }
    }

    public Handler2Executor() {
        this.schedule = null;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new HandlerThreadFactory());
        this.schedule = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(C3774b.f5560a, TimeUnit.MILLISECONDS);
        this.schedule.allowCoreThreadTimeOut(true);
    }

    public ScheduledFuture postDelayed(Runnable runnable, long j) {
        return this.schedule.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
