package com.taobao.orange;

import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.orange.util.OLog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class OThreadFactory {
    public static AtomicInteger threadAtomic = new AtomicInteger();
    public static ScheduledThreadPoolExecutor corePoolExecutor = new TBThreadPoolExecutor(2, new InnerThreadFactory());
    public static ScheduledThreadPoolExecutor diskPoolExecutor = new TBThreadPoolExecutor(1, new DiskThreadFactory());

    public static class InnerThreadFactory implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "Orange:" + OThreadFactory.threadAtomic.getAndIncrement());
            thread.setPriority(5);
            return thread;
        }
    }

    public static class TBThreadPoolExecutor extends ScheduledThreadPoolExecutor {
        public TBThreadPoolExecutor(int i, ThreadFactory threadFactory) {
            super(i, threadFactory);
            setKeepAliveTime(60L, TimeUnit.SECONDS);
            allowCoreThreadTimeOut(true);
        }
    }

    public static class DiskThreadFactory extends InnerThreadFactory {
        @Override // com.taobao.orange.OThreadFactory.InnerThreadFactory, java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "Orange_Disk");
            thread.setPriority(5);
            return thread;
        }
    }

    public static ScheduledThreadPoolExecutor getCoreExecutor() {
        return corePoolExecutor;
    }

    public static ScheduledThreadPoolExecutor getDiskPoolExecutor() {
        return diskPoolExecutor;
    }

    public static void execute(Runnable runnable) {
        execute(runnable, 0L);
    }

    public static void execute(Runnable runnable, long j) {
        try {
            getCoreExecutor().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            OLog.m78561e("OThreadPool", IMUSWeexWatchAdapter.RECORD_EXECUTE, th, new Object[0]);
        }
    }

    public static void executeDisk(Runnable runnable) {
        executeDisk(runnable, 0L);
    }

    public static void executeDisk(Runnable runnable, long j) {
        try {
            getDiskPoolExecutor().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            OLog.m78561e("OThreadPool", "execute_config_disk", th, new Object[0]);
        }
    }
}
