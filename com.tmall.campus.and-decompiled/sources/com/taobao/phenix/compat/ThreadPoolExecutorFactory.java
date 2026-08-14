package com.taobao.phenix.compat;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class ThreadPoolExecutorFactory {
    public static ThreadPoolExecutor statExecutor;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new Factory("phenix-stat"));
        statExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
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
            thread.setPriority(5);
            return thread;
        }
    }

    public static void report(Runnable runnable) {
        if (StatMonitor4Phenix.isReporterAsyncEnable()) {
            try {
                statExecutor.submit(runnable);
            } catch (Throwable unused) {
            }
        } else {
            runnable.run();
        }
    }
}
