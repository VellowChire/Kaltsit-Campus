package com.alibaba.analytics.utils;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class TaskExecutor {
    public static TaskExecutor instance;
    public static final AtomicInteger integer = new AtomicInteger();
    public static ScheduledExecutorService threadPoolExecutor;

    public static class TBThreadFactory implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "AppMonitor:" + TaskExecutor.integer.getAndIncrement());
        }
    }

    public static synchronized ScheduledExecutorService getDefaulThreadPoolExecutor() {
        try {
            if (threadPoolExecutor == null) {
                threadPoolExecutor = Executors.newScheduledThreadPool(4, new TBThreadFactory());
            }
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    public static synchronized TaskExecutor getInstance() {
        try {
            if (instance == null) {
                instance = new TaskExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public final ScheduledFuture schedule(ScheduledFuture scheduledFuture, Runnable runnable, long j) {
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(true);
        }
        return getDefaulThreadPoolExecutor().schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    public final ScheduledFuture scheduleAtFixedRate(ScheduledFuture scheduledFuture, Runnable runnable, long j) {
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(false);
        }
        return getDefaulThreadPoolExecutor().scheduleAtFixedRate(runnable, 1000L, j, TimeUnit.MILLISECONDS);
    }

    public void submit(Runnable runnable) {
        try {
            getDefaulThreadPoolExecutor().submit(runnable);
        } catch (Throwable unused) {
        }
    }
}
