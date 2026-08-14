package com.taobao.android.virtual_thread.face;

import androidx.annotation.NonNull;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public interface ThreadPoolFactory {
    @NonNull
    ExecutorService createExecutorService(int i, int i2, long j, @NonNull TimeUnit timeUnit, @NonNull BlockingQueue<Runnable> blockingQueue, @NonNull ThreadNameFactory threadNameFactory, @NonNull RejectedExecutionHandler rejectedExecutionHandler);

    @NonNull
    ScheduledExecutorService createScheduledExecutorService(int i, ThreadNameFactory threadNameFactory, RejectedExecutionHandler rejectedExecutionHandler);

    @NonNull
    ExecutorService defaultSharedThreadPool();

    void runImmediately(Runnable runnable);
}
