package com.taobao.android.virtual_thread.face;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.android.virtual_thread.face.ThreadLocalFactory;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class VExecutors {
    private static ThreadPoolFactory threadPoolFactory = new DefaultThreadPoolFactory();
    private static ThreadLocalFactory threadLocalFactory = new DefaultThreadLocalFactory();
    private static CurrentThreadGetter currentThreadGetter = new CurrentThreadGetter() { // from class: com.taobao.android.virtual_thread.face.VExecutors$$ExternalSyntheticLambda0
        @Override // com.taobao.android.virtual_thread.face.CurrentThreadGetter
        public final Thread currentThread() {
            return Thread.currentThread();
        }
    };

    public static void setThreadPoolFactory(@NonNull ThreadPoolFactory threadPoolFactory2) {
        Objects.requireNonNull(threadPoolFactory2);
        threadPoolFactory = threadPoolFactory2;
    }

    public static void setCurrentThreadGetter(@NonNull CurrentThreadGetter currentThreadGetter2) {
        Objects.requireNonNull(currentThreadGetter2);
        currentThreadGetter = currentThreadGetter2;
    }

    public static void setThreadLocalFactory(@NonNull ThreadLocalFactory threadLocalFactory2) {
        Objects.requireNonNull(threadLocalFactory2);
        threadLocalFactory = threadLocalFactory2;
    }

    public static boolean isVirtualEnv() {
        return threadPoolFactory instanceof DefaultThreadPoolFactory;
    }

    @NonNull
    public static ThreadPoolFactory getThreadPoolFactory() {
        return threadPoolFactory;
    }

    @NonNull
    public static Thread currentThread() {
        return currentThreadGetter.currentThread();
    }

    @NonNull
    public static ExecutorService defaultSharedThreadPool() {
        return threadPoolFactory.defaultSharedThreadPool();
    }

    @NonNull
    public static <T> ThreadLocal<T> newThreadLocalWithInitial(ThreadLocalFactory.Supplier supplier) {
        return threadLocalFactory.newThreadLocalWithInitial(supplier);
    }

    public static boolean isWorkingOn(Thread thread) {
        return currentThreadGetter.currentThread() == thread || Thread.currentThread() == thread;
    }

    @NonNull
    public static ExecutorService newFixedThreadPool(int i, @NonNull ThreadNameFactory threadNameFactory) {
        return threadPoolFactory.createExecutorService(i, i, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadNameFactory, new ThreadPoolExecutor.AbortPolicy());
    }

    @NonNull
    public static ExecutorService newFixedThreadPool(int i, @NonNull ThreadNameFactory threadNameFactory, @NonNull RejectedExecutionHandler rejectedExecutionHandler) {
        return threadPoolFactory.createExecutorService(i, i, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadNameFactory, rejectedExecutionHandler);
    }

    @NonNull
    public static ExecutorService newSingleThreadExecutor(@NonNull ThreadNameFactory threadNameFactory) {
        return threadPoolFactory.createExecutorService(1, 1, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadNameFactory, new ThreadPoolExecutor.AbortPolicy());
    }

    @NonNull
    public static ExecutorService newSingleThreadExecutor(@NonNull ThreadNameFactory threadNameFactory, @NonNull RejectedExecutionHandler rejectedExecutionHandler) {
        return threadPoolFactory.createExecutorService(1, 1, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadNameFactory, rejectedExecutionHandler);
    }

    @NonNull
    public static ExecutorService newCachedThreadPool(@NonNull ThreadNameFactory threadNameFactory) {
        return threadPoolFactory.createExecutorService(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadNameFactory, new ThreadPoolExecutor.AbortPolicy());
    }

    @NonNull
    public static ExecutorService newCachedThreadPool(@NonNull ThreadNameFactory threadNameFactory, @NonNull RejectedExecutionHandler rejectedExecutionHandler) {
        return threadPoolFactory.createExecutorService(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadNameFactory, rejectedExecutionHandler);
    }

    @NonNull
    public static ScheduledExecutorService newSingleThreadScheduledExecutor(@NonNull ThreadNameFactory threadNameFactory) {
        return threadPoolFactory.createScheduledExecutorService(1, threadNameFactory, new ThreadPoolExecutor.AbortPolicy());
    }

    @NonNull
    public static ScheduledExecutorService newSingleThreadScheduledExecutor(@NonNull ThreadNameFactory threadNameFactory, @NonNull RejectedExecutionHandler rejectedExecutionHandler) {
        return threadPoolFactory.createScheduledExecutorService(1, threadNameFactory, rejectedExecutionHandler);
    }

    @NonNull
    public static ScheduledExecutorService newScheduledThreadPool(int i, @NonNull ThreadNameFactory threadNameFactory) {
        return threadPoolFactory.createScheduledExecutorService(i, threadNameFactory, new ThreadPoolExecutor.AbortPolicy());
    }

    @NonNull
    public static ScheduledExecutorService newScheduledThreadPool(int i, @NonNull ThreadNameFactory threadNameFactory, @NonNull RejectedExecutionHandler rejectedExecutionHandler) {
        return threadPoolFactory.createScheduledExecutorService(i, threadNameFactory, rejectedExecutionHandler);
    }

    public static void runImmediately(Runnable runnable) {
        threadPoolFactory.runImmediately(runnable);
    }
}
