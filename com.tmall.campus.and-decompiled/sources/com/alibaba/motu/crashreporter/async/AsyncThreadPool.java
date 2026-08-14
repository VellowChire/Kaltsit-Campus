package com.alibaba.motu.crashreporter.async;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncThreadPool {
    public static final AtomicInteger INTEGER = new AtomicInteger();
    public static Integer corePoolSize = null;
    public static int prop = 10;
    public static ScheduledExecutorService threadPoolExecutor;

    static {
        Integer num = 2;
        corePoolSize = num;
        threadPoolExecutor = Executors.newScheduledThreadPool(num.intValue(), new CrashThreadFactory(prop));
    }

    public static class CrashThreadFactory implements ThreadFactory {
        public int priority;

        public CrashThreadFactory(int i) {
            this.priority = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "CrashReporter:" + AsyncThreadPool.INTEGER.getAndIncrement());
            thread.setPriority(this.priority);
            return thread;
        }
    }

    public void start(Runnable runnable) {
        try {
            threadPoolExecutor.submit(runnable);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
