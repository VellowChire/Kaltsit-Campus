package anet.channel.strategy.utils;

import anet.channel.AwcnConfig;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class AmdcThreadPoolExecutor {
    public static AtomicInteger seq = new AtomicInteger(0);
    public static ScheduledThreadPoolExecutor threadPoolExecutor = null;
    public static ScheduledThreadPoolExecutor localDnsThreadPoolExecutor = null;

    public static ScheduledThreadPoolExecutor getThreadPoolExecutor() {
        synchronized (AmdcThreadPoolExecutor.class) {
            try {
                if (threadPoolExecutor == null) {
                    String str = "AMDC" + seq.incrementAndGet();
                    ALog.m356e("awcn.AmdcThreadPoolExecutor", "[test] amdc thread created!", null, "name", str);
                    threadPoolExecutor = getThreadPool(null, 2, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return threadPoolExecutor;
    }

    public static ScheduledThreadPoolExecutor getLocalDnsThreadPoolExecutor() {
        synchronized (AmdcThreadPoolExecutor.class) {
            try {
                if (localDnsThreadPoolExecutor == null) {
                    String str = "AMDC_LOCAL" + seq.incrementAndGet();
                    ALog.m356e("awcn.AmdcThreadPoolExecutor", "[test] local thread created!", null, "name", str);
                    localDnsThreadPoolExecutor = getThreadPool(null, 2, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return localDnsThreadPoolExecutor;
    }

    public static ScheduledThreadPoolExecutor getThreadPool(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, int i, final String str) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorNewScheduledThreadPool;
        if (!AwcnConfig.isUseVirtualThread()) {
            scheduledThreadPoolExecutorNewScheduledThreadPool = new ScheduledThreadPoolExecutor(i, new ThreadFactory() { // from class: anet.channel.strategy.utils.AmdcThreadPoolExecutor.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, str);
                    ALog.m357i("awcn.AmdcThreadPoolExecutor", "thread created!", null, "name", thread.getName());
                    thread.setPriority(5);
                    return thread;
                }
            });
        } else {
            scheduledThreadPoolExecutorNewScheduledThreadPool = ThreadPoolExecutorFactory.newScheduledThreadPool(i, str);
        }
        scheduledThreadPoolExecutorNewScheduledThreadPool.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutorNewScheduledThreadPool.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutorNewScheduledThreadPool;
    }

    public static void submitTask(Runnable runnable) {
        try {
            getThreadPoolExecutor().submit(runnable);
        } catch (Exception e) {
            ALog.m355e("awcn.AmdcThreadPoolExecutor", "submit task failed", null, e, new Object[0]);
        }
    }

    public static void scheduleTask(Runnable runnable, long j) {
        try {
            getThreadPoolExecutor().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            ALog.m355e("awcn.AmdcThreadPoolExecutor", "schedule task failed", null, e, new Object[0]);
        }
    }

    public static void submitLocalDnsTask(Runnable runnable) {
        try {
            getLocalDnsThreadPoolExecutor().submit(runnable);
        } catch (Exception e) {
            ALog.m355e("awcn.AmdcThreadPoolExecutor", "submitLocalDnsTask failed", null, e, new Object[0]);
        }
    }
}
