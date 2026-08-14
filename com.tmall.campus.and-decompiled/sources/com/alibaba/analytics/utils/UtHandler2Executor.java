package com.alibaba.analytics.utils;

import com.alipay.sdk.p048m.p087u.C3774b;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class UtHandler2Executor {
    public static final AtomicInteger integer = new AtomicInteger();
    public ScheduledThreadPoolExecutor schedule;

    public static class UtHandlerThreadFactory implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "UtHandlerThread:" + UtHandler2Executor.integer.getAndIncrement());
        }
    }

    public UtHandler2Executor() {
        this.schedule = null;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new UtHandlerThreadFactory());
        this.schedule = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(C3774b.f5560a, TimeUnit.MILLISECONDS);
        this.schedule.allowCoreThreadTimeOut(true);
    }

    public void post(Runnable runnable) {
        this.schedule.submit(runnable);
    }
}
