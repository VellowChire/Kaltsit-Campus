package com.taobao.android.virtual_thread.adapter.monitor;

import androidx.annotation.Keep;
import com.taobao.android.virtual_thread.ScheduledVirtualThreadPoolExecutor;
import com.taobao.android.virtual_thread.VRejectedExecutionHandler;
import com.taobao.android.virtual_thread.VirtualThreadPoolExecutor;
import com.taobao.android.virtual_thread.adapter.monitor.MonitorThreadPoolExecutor;
import com.taobao.android.virtual_thread.stub.StubExecutors;
import com.taobao.android.virtual_thread.stub.annotation.Exchange;
import com.taobao.android.virtual_thread.stub.config.StubConfig;
import com.taobao.android.virtual_thread.stub.utils.ThreadNameUtils;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Exchange({ScheduledThreadPoolExecutor.class, ScheduledVirtualThreadPoolExecutor.class})
public class MonitorScheduledThreadPoolExecutor extends ScheduledThreadPoolExecutor {
    private final boolean isExcludeThreadPool;
    private final boolean isVirtualThreadPool;
    private final String name;
    private final ScheduledVirtualThreadPoolExecutor vExecutor;

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void terminated() {
    }

    public MonitorScheduledThreadPoolExecutor(int i) {
        super(i);
        String strThreadDefaultKey = ThreadNameUtils.threadDefaultKey();
        this.name = strThreadDefaultKey;
        boolean zIsExcludeThread = StubConfig.isExcludeThread(strThreadDefaultKey);
        this.isExcludeThreadPool = zIsExcludeThread;
        boolean z = !zIsExcludeThread && StubConfig.isVirtualThreadPool();
        this.isVirtualThreadPool = z;
        this.vExecutor = z ? initVirtualThread(i, StubExecutors.defaultThreadFactory(), null) : null;
    }

    public MonitorScheduledThreadPoolExecutor(int i, ThreadFactory threadFactory) {
        super(i, threadFactory);
        String strThreadKeyByFactory = ThreadNameUtils.threadKeyByFactory(threadFactory);
        this.name = strThreadKeyByFactory;
        boolean zIsExcludeThread = StubConfig.isExcludeThread(strThreadKeyByFactory);
        this.isExcludeThreadPool = zIsExcludeThread;
        boolean z = !zIsExcludeThread && StubConfig.isVirtualThreadPool();
        this.isVirtualThreadPool = z;
        this.vExecutor = z ? initVirtualThread(i, threadFactory, null) : null;
    }

    public MonitorScheduledThreadPoolExecutor(int i, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, rejectedExecutionHandler);
        String strThreadDefaultKey = ThreadNameUtils.threadDefaultKey();
        this.name = strThreadDefaultKey;
        boolean zIsExcludeThread = StubConfig.isExcludeThread(strThreadDefaultKey);
        this.isExcludeThreadPool = zIsExcludeThread;
        boolean z = !zIsExcludeThread && StubConfig.isVirtualThreadPool();
        this.isVirtualThreadPool = z;
        this.vExecutor = z ? initVirtualThread(i, StubExecutors.defaultThreadFactory(), rejectedExecutionHandler) : null;
    }

    public MonitorScheduledThreadPoolExecutor(int i, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, threadFactory, rejectedExecutionHandler);
        String strThreadKeyByFactory = ThreadNameUtils.threadKeyByFactory(threadFactory);
        this.name = strThreadKeyByFactory;
        boolean zIsExcludeThread = StubConfig.isExcludeThread(strThreadKeyByFactory);
        this.isExcludeThreadPool = zIsExcludeThread;
        boolean z = !zIsExcludeThread && StubConfig.isVirtualThreadPool();
        this.isVirtualThreadPool = z;
        this.vExecutor = z ? initVirtualThread(i, threadFactory, rejectedExecutionHandler) : null;
    }

    private VRejectedExecutionHandler makeHandler(RejectedExecutionHandler rejectedExecutionHandler) {
        return rejectedExecutionHandler != null ? new MonitorThreadPoolExecutor.DefaultRejectedExecutionHandler(rejectedExecutionHandler, this) : VirtualThreadPoolExecutor.defaultHandler;
    }

    private ScheduledVirtualThreadPoolExecutor initVirtualThread(int i, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return new ScheduledVirtualThreadPoolExecutor(i, threadFactory, makeHandler(rejectedExecutionHandler)) { // from class: com.taobao.android.virtual_thread.adapter.monitor.MonitorScheduledThreadPoolExecutor.1
            @Override // com.taobao.android.virtual_thread.VirtualThreadPoolExecutor
            public void beforeExecute(Thread thread, Runnable runnable) {
                MonitorScheduledThreadPoolExecutor.this.beforeExecute(thread, runnable);
            }

            @Override // com.taobao.android.virtual_thread.VirtualThreadPoolExecutor
            public void afterExecute(Runnable runnable, Throwable th) {
                MonitorScheduledThreadPoolExecutor.this.afterExecute(runnable, th);
            }

            @Override // com.taobao.android.virtual_thread.VirtualThreadPoolExecutor
            public void terminated() {
                MonitorScheduledThreadPoolExecutor.this.terminated();
            }
        };
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        MonitorUtils.monitor(this.isVirtualThreadPool, this.name, "schedule");
        if (this.isVirtualThreadPool) {
            return this.vExecutor.schedule(runnable, j, timeUnit);
        }
        return super.schedule(runnable, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
        MonitorUtils.monitor(this.isVirtualThreadPool, this.name, "schedule");
        if (this.isVirtualThreadPool) {
            return this.vExecutor.schedule(callable, j, timeUnit);
        }
        return super.schedule(callable, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        MonitorUtils.monitor(this.isVirtualThreadPool, this.name, "scheduleAtFixedRate");
        if (this.isVirtualThreadPool) {
            return this.vExecutor.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        }
        return super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        MonitorUtils.monitor(this.isVirtualThreadPool, this.name, "scheduleWithFixedDelay");
        if (this.isVirtualThreadPool) {
            return this.vExecutor.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        }
        return super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public void setContinueExistingPeriodicTasksAfterShutdownPolicy(boolean z) {
        if (this.isVirtualThreadPool) {
            this.vExecutor.setContinueExistingPeriodicTasksAfterShutdownPolicy(z);
        } else {
            super.setContinueExistingPeriodicTasksAfterShutdownPolicy(z);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public boolean getContinueExistingPeriodicTasksAfterShutdownPolicy() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getContinueExistingPeriodicTasksAfterShutdownPolicy();
        }
        return super.getContinueExistingPeriodicTasksAfterShutdownPolicy();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public void setExecuteExistingDelayedTasksAfterShutdownPolicy(boolean z) {
        if (this.isVirtualThreadPool) {
            this.vExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(z);
        } else {
            super.setExecuteExistingDelayedTasksAfterShutdownPolicy(z);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public boolean getExecuteExistingDelayedTasksAfterShutdownPolicy() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getExecuteExistingDelayedTasksAfterShutdownPolicy();
        }
        return super.getExecuteExistingDelayedTasksAfterShutdownPolicy();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public void setRemoveOnCancelPolicy(boolean z) {
        if (this.isVirtualThreadPool) {
            this.vExecutor.setRemoveOnCancelPolicy(z);
        } else {
            super.setRemoveOnCancelPolicy(z);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public boolean getRemoveOnCancelPolicy() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getRemoveOnCancelPolicy();
        }
        return super.getRemoveOnCancelPolicy();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean z) {
        if (this.isVirtualThreadPool) {
            this.vExecutor.allowCoreThreadTimeOut(z);
        } else {
            super.allowCoreThreadTimeOut(z);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
        if (this.isVirtualThreadPool) {
            this.vExecutor.setKeepAliveTime(j, timeUnit);
        } else {
            super.setKeepAliveTime(j, timeUnit);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        schedule(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return schedule(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return schedule(Executors.callable(runnable, t), 0L, TimeUnit.NANOSECONDS);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return schedule(callable, 0L, TimeUnit.NANOSECONDS);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (this.isVirtualThreadPool) {
            this.vExecutor.shutdown();
        } else {
            super.shutdown();
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.shutdownNow();
        }
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.isShutdown();
        }
        return super.isShutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean isTerminating() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.isTerminating();
        }
        return super.isTerminating();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.isTerminated();
        }
        return super.isTerminated();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.awaitTermination(j, timeUnit);
        }
        return super.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setThreadFactory(ThreadFactory threadFactory) {
        if (this.isVirtualThreadPool) {
            this.vExecutor.setThreadFactory(threadFactory);
        } else {
            super.setThreadFactory(threadFactory);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public ThreadFactory getThreadFactory() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getThreadFactory();
        }
        return super.getThreadFactory();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
        if (this.isVirtualThreadPool) {
            this.vExecutor.setRejectedExecutionHandler(new MonitorThreadPoolExecutor.DefaultRejectedExecutionHandler(rejectedExecutionHandler, this));
        } else {
            super.setRejectedExecutionHandler(rejectedExecutionHandler);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public RejectedExecutionHandler getRejectedExecutionHandler() {
        if (this.isVirtualThreadPool) {
            return ((MonitorThreadPoolExecutor.DefaultRejectedExecutionHandler) this.vExecutor.getRejectedExecutionHandler()).handler;
        }
        return super.getRejectedExecutionHandler();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int i) {
        if (this.isVirtualThreadPool) {
            this.vExecutor.setCorePoolSize(i);
        } else {
            super.setCorePoolSize(i);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getCorePoolSize() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getCorePoolSize();
        }
        return super.getCorePoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean prestartCoreThread() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.prestartCoreThread();
        }
        return super.prestartCoreThread();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int prestartAllCoreThreads() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.prestartAllCoreThreads();
        }
        return super.prestartAllCoreThreads();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean allowsCoreThreadTimeOut() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.allowsCoreThreadTimeOut();
        }
        return super.allowsCoreThreadTimeOut();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setMaximumPoolSize(int i) {
        if (this.isVirtualThreadPool) {
            this.vExecutor.setMaximumPoolSize(i);
        } else {
            super.setMaximumPoolSize(i);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getMaximumPoolSize() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getMaximumPoolSize();
        }
        return super.getMaximumPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public long getKeepAliveTime(TimeUnit timeUnit) {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getKeepAliveTime(timeUnit);
        }
        return super.getKeepAliveTime(timeUnit);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor
    public BlockingQueue<Runnable> getQueue() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getQueue();
        }
        return super.getQueue();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean remove(Runnable runnable) {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.remove(runnable);
        }
        return super.remove(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void purge() {
        if (this.isVirtualThreadPool) {
            this.vExecutor.purge();
        } else {
            super.purge();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getPoolSize() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getPoolSize();
        }
        return super.getPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getActiveCount() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getActiveCount();
        }
        return super.getActiveCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getLargestPoolSize() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getLargestPoolSize();
        }
        return super.getLargestPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public long getTaskCount() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getTaskCount();
        }
        return super.getTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public long getCompletedTaskCount() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.getCompletedTaskCount();
        }
        return super.getCompletedTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public String toString() {
        if (this.isVirtualThreadPool) {
            return this.vExecutor.toString();
        }
        return super.toString();
    }
}
