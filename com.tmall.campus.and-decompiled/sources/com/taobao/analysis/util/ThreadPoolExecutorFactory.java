package com.taobao.analysis.util;

import androidx.annotation.NonNull;
import com.taobao.android.virtual_thread.face.ThreadNameFactory;
import com.taobao.android.virtual_thread.face.VExecutors;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class ThreadPoolExecutorFactory {
    public static ScheduledThreadPoolExecutor falcoEnvExecutor;
    public static ScheduledThreadPoolExecutor falcoLifecycleExecutor;
    public static ScheduledThreadPoolExecutor falcoLoadExecutor;
    public static ScheduledThreadPoolExecutor falcoScreenShotExecutor;
    public static ScheduledThreadPoolExecutor fullTraceExecutor = createScheduledThreadPoolExecutor(1, new Factory("Falco-Full-Trace"));
    public static ScheduledThreadPoolExecutor jankDetectExecutor = createScheduledThreadPoolExecutor(1, new Factory("Falco-Jank-Detect"));
    public static ThreadPoolExecutor wvPluginExecutor;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        wvPluginExecutor = createThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new Factory("Falco-Full-Trace-WV"));
        falcoLoadExecutor = createScheduledThreadPoolExecutor(1, new Factory("Falco-LoadAction"));
        falcoScreenShotExecutor = createScheduledThreadPoolExecutor(1, new Factory("Falco-Screen-Monitor"));
        falcoEnvExecutor = createScheduledThreadPoolExecutor(1, new Factory("Falco-Env"));
        falcoLifecycleExecutor = createScheduledThreadPoolExecutor(1, new Factory("Falco-Lifecycle"));
        fullTraceExecutor.setKeepAliveTime(30L, timeUnit);
        fullTraceExecutor.allowCoreThreadTimeOut(true);
        jankDetectExecutor.setKeepAliveTime(30L, timeUnit);
        jankDetectExecutor.allowCoreThreadTimeOut(true);
        wvPluginExecutor.allowCoreThreadTimeOut(true);
        falcoLoadExecutor.setKeepAliveTime(30L, timeUnit);
        falcoLoadExecutor.allowCoreThreadTimeOut(true);
        falcoScreenShotExecutor.setKeepAliveTime(30L, timeUnit);
        falcoScreenShotExecutor.allowCoreThreadTimeOut(true);
        falcoEnvExecutor.setKeepAliveTime(30L, timeUnit);
        falcoEnvExecutor.allowCoreThreadTimeOut(true);
        falcoLifecycleExecutor.setKeepAliveTime(30L, timeUnit);
        falcoLifecycleExecutor.allowCoreThreadTimeOut(true);
    }

    public static class Factory implements ThreadNameFactory {
        public String name;
        public AtomicInteger seq = new AtomicInteger(0);

        public Factory(String str) {
            this.name = str;
        }

        @Override // com.taobao.android.virtual_thread.face.ThreadNameFactory
        @NonNull
        public String newThreadName() {
            return this.name + this.seq.incrementAndGet();
        }
    }

    public static Future<?> submitFullTraceTask(Runnable runnable) {
        return fullTraceExecutor.submit(runnable);
    }

    public static Future<?> submitFullTraceTask(Runnable runnable, long j, TimeUnit timeUnit) {
        return fullTraceExecutor.schedule(runnable, j, timeUnit);
    }

    public static boolean removeFullTraceTask(Runnable runnable) {
        return fullTraceExecutor.remove(runnable);
    }

    public static Future<?> submitJankDetectTask(Runnable runnable) {
        return jankDetectExecutor.submit(runnable);
    }

    public static Future<?> submitJankDetectTask(Runnable runnable, long j, TimeUnit timeUnit) {
        return jankDetectExecutor.schedule(runnable, j, timeUnit);
    }

    public static Future<?> submitWVPluginTask(Runnable runnable) {
        return wvPluginExecutor.submit(runnable);
    }

    public static Future<?> submitFalcoLoadTask(Runnable runnable) {
        return falcoLoadExecutor.submit(runnable);
    }

    public static Future<?> submitFalcoScreenShotTask(Runnable runnable) {
        return falcoScreenShotExecutor.submit(runnable);
    }

    public static Future<?> submitFalcoScreenShotTask(Runnable runnable, long j, TimeUnit timeUnit) {
        return falcoScreenShotExecutor.schedule(runnable, j, timeUnit);
    }

    public static Future<?> submitFalcoEnvTask(Runnable runnable) {
        return falcoEnvExecutor.submit(runnable);
    }

    public static Future<?> submitFalcoEnvTask(Runnable runnable, long j, TimeUnit timeUnit) {
        return falcoEnvExecutor.schedule(runnable, j, timeUnit);
    }

    public static Future<?> submitFalcoLifecycleTask(Runnable runnable) {
        return falcoLifecycleExecutor.submit(runnable);
    }

    public static Future<?> submitFalcoLifecycleTask(Runnable runnable, long j, TimeUnit timeUnit) {
        return falcoLifecycleExecutor.schedule(runnable, j, timeUnit);
    }

    public static ScheduledThreadPoolExecutor createScheduledThreadPoolExecutor(int i, ThreadNameFactory threadNameFactory) {
        return (ScheduledThreadPoolExecutor) VExecutors.getThreadPoolFactory().createScheduledExecutorService(i, threadNameFactory, new ThreadPoolExecutor.AbortPolicy());
    }

    public static ThreadPoolExecutor createThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadNameFactory threadNameFactory) {
        return (ThreadPoolExecutor) VExecutors.getThreadPoolFactory().createExecutorService(i, i2, j, timeUnit, blockingQueue, threadNameFactory, new ThreadPoolExecutor.AbortPolicy());
    }
}
