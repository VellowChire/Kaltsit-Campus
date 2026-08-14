package com.taobao.slide.util;

import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class TaskExecutor {
    public static Executor core = new SlideExecutor(1, "slide-pool-");
    public static Executor distributor = new SlideExecutor(3, "slide-pool-d-");

    public static class SlideExecutor extends ThreadPoolExecutor {
        public SlideExecutor(int i, String str) {
            super(i, i, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory(5, str));
            allowCoreThreadTimeOut(true);
        }
    }

    public static void submit(Runnable runnable) {
        try {
            core.execute(runnable);
        } catch (Throwable th) {
            SLog.m78583e("TaskExecutor", ProtocolConst.KEY_SUBMIT, th, new Object[0]);
        }
    }

    public static void dispatch(Runnable runnable) {
        try {
            distributor.execute(runnable);
        } catch (Throwable th) {
            SLog.m78583e("TaskExecutor", "dispatch", th, new Object[0]);
        }
    }

    public static class DefaultThreadFactory implements ThreadFactory {
        public static final AtomicInteger poolNumber = new AtomicInteger(1);
        public final String namePrefix;
        public final int threadPriority;
        public final AtomicInteger threadNumber = new AtomicInteger(1);
        public final ThreadGroup group = Thread.currentThread().getThreadGroup();

        public DefaultThreadFactory(int i, String str) {
            this.threadPriority = i;
            this.namePrefix = str + poolNumber.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.group, runnable, this.namePrefix + this.threadNumber.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(this.threadPriority);
            return thread;
        }
    }
}
