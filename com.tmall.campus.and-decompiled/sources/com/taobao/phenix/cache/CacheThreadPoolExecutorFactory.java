package com.taobao.phenix.cache;

import com.taobao.tcommon.log.FLog;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class CacheThreadPoolExecutorFactory {
    public static ThreadPoolExecutor scheduledExecutor = new ThreadPoolExecutor(1, 1, 4, TimeUnit.SECONDS, new LinkedBlockingDeque(), new Factory("Phenix-Cache"));
    public static ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new Factory("Phenix-SCache"));

    static {
        scheduledExecutor.allowCoreThreadTimeOut(true);
    }

    public static class Factory implements ThreadFactory {
        public String name;
        public AtomicInteger seq = new AtomicInteger(0);

        public Factory(String str) {
            this.name = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.name + this.seq.incrementAndGet());
            FLog.m78600i("Phenix.CacheThreadPoolExecutorFactory", "thread created!", null, "name", thread.getName());
            thread.setPriority(5);
            return thread;
        }
    }

    public static Future<?> submitScheduledTask(Runnable runnable) {
        return scheduledExecutor.submit(runnable);
    }

    public static Future<?> submitDelayedTask(Runnable runnable, long j) {
        return scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
    }
}
