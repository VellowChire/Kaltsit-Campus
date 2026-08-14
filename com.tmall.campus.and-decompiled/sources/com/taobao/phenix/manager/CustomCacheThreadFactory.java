package com.taobao.phenix.manager;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class CustomCacheThreadFactory {
    public static ScheduledThreadPoolExecutor executor;

    static {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new CustomThreadFactory("Phenix-cache-"), new ThreadPoolExecutor.AbortPolicy());
        executor = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(10L, TimeUnit.SECONDS);
        executor.allowCoreThreadTimeOut(true);
    }

    public static class CustomThreadFactory implements ThreadFactory {
        public int count = 0;
        public final String prefix;

        public CustomThreadFactory(String str) {
            this.prefix = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.prefix);
            int i = this.count;
            this.count = i + 1;
            sb.append(i);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setPriority(5);
            return thread;
        }
    }

    public static void schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        executor.schedule(runnable, j, timeUnit);
    }
}
