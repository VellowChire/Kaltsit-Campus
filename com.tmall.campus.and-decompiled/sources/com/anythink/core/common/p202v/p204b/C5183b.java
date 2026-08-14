package com.anythink.core.common.p202v.p204b;

import com.anythink.core.common.p191u.C5160f;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.v.b.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5183b extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: a */
    private static final String f17594a = "Thread Pool Monitoring";

    public C5183b(int i, int i2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, 0L, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        m14383a();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void terminated() {
        super.terminated();
        m14383a();
    }

    /* JADX INFO: renamed from: a */
    private void m14383a() {
        BlockingQueue<Runnable> queue = getQueue();
        int iRemainingCapacity = queue instanceof LinkedBlockingQueue ? ((LinkedBlockingQueue) queue).remainingCapacity() + queue.size() : 0;
        int size = queue.size();
        if (size >= iRemainingCapacity) {
            C5160f.m14180b("thread pool size max", "size = " + size + " queueCapacity = " + iRemainingCapacity, "");
        }
    }
}
