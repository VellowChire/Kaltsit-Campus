package com.byazt.p403ha;

import com.byazt.jce.C8507w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.InterfaceC10185vf;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ha.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 977, 16})
public class C8100vf extends ThreadPoolExecutor implements InterfaceC10185vf {

    /* JADX INFO: renamed from: vf */
    public static final RejectedExecutionHandler f35007vf = new RejectedExecutionHandler() { // from class: com.byazt.ha.vf.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (threadPoolExecutor != null && (threadPoolExecutor instanceof ScheduledThreadPoolExecutor) && threadPoolExecutor.getCorePoolSize() == 1) {
                C10181g c10181g = C10181g.f45999a;
                ScheduledExecutorService scheduledExecutorServiceM49697l = c10181g.m49697l();
                if (scheduledExecutorServiceM49697l.isShutdown() || scheduledExecutorServiceM49697l.isTerminated()) {
                    c10181g.m49690g().execute(runnable);
                } else {
                    scheduledExecutorServiceM49697l.execute(runnable);
                }
            } else {
                C10181g.f45999a.m49690g().execute(runnable);
            }
            C10181g.f45999a.m49699mj();
        }
    };

    /* JADX INFO: renamed from: a */
    public InterfaceC10185vf f35008a;

    public C8100vf(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        this(i, i2, j, timeUnit, blockingQueue, threadFactory, f35007vf);
    }

    public C8100vf(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.f35008a = new C8507w(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler, this);
        C10181g.f45999a.m49699mj();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor, com.byazt.p691tz.InterfaceC10185vf
    public void execute(Runnable runnable) {
        this.f35008a.execute(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public Future<?> submit(Runnable runnable) {
        return this.f35008a.submit(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f35008a.submit(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f35008a.submit(runnable, t);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public void shutdown() {
        InterfaceC10185vf interfaceC10185vf = this.f35008a;
        if (interfaceC10185vf != null) {
            interfaceC10185vf.shutdown();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public List<Runnable> shutdownNow() {
        return this.f35008a.shutdownNow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public boolean isShutdown() {
        return this.f35008a.isShutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public boolean isTerminating() {
        return this.f35008a.isTerminating();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public boolean isTerminated() {
        return this.f35008a.isTerminated();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.p691tz.InterfaceC10185vf
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.f35008a.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public void setThreadFactory(ThreadFactory threadFactory) {
        threadFactory.getClass();
        this.f35008a.setThreadFactory(threadFactory);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public ThreadFactory getThreadFactory() {
        return this.f35008a.getThreadFactory();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
        this.f35008a.setRejectedExecutionHandler(rejectedExecutionHandler);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public RejectedExecutionHandler getRejectedExecutionHandler() {
        return this.f35008a.getRejectedExecutionHandler();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public void setCorePoolSize(int i) {
        this.f35008a.setCorePoolSize(i);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public int getCorePoolSize() {
        return this.f35008a.getCorePoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public boolean prestartCoreThread() {
        return this.f35008a.prestartCoreThread();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public int prestartAllCoreThreads() {
        return this.f35008a.prestartAllCoreThreads();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public boolean allowsCoreThreadTimeOut() {
        return this.f35008a.allowsCoreThreadTimeOut();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public void allowCoreThreadTimeOut(boolean z) {
        this.f35008a.allowCoreThreadTimeOut(z);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public void setMaximumPoolSize(int i) {
        this.f35008a.setMaximumPoolSize(i);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public int getMaximumPoolSize() {
        return this.f35008a.getMaximumPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
        this.f35008a.setKeepAliveTime(j, timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public long getKeepAliveTime(TimeUnit timeUnit) {
        return this.f35008a.getKeepAliveTime(timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public BlockingQueue<Runnable> getQueue() {
        return this.f35008a.getQueue();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public boolean remove(Runnable runnable) {
        return this.f35008a.remove(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public void purge() {
        this.f35008a.purge();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public int getPoolSize() {
        return this.f35008a.getPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public int getActiveCount() {
        return this.f35008a.getActiveCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public int getLargestPoolSize() {
        return this.f35008a.getLargestPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public long getTaskCount() {
        return this.f35008a.getTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public long getCompletedTaskCount() {
        return this.f35008a.getCompletedTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.p691tz.InterfaceC10185vf
    public String toString() {
        InterfaceC10185vf interfaceC10185vf = this.f35008a;
        if (interfaceC10185vf != null) {
            return interfaceC10185vf.toString();
        }
        return super.toString();
    }
}
