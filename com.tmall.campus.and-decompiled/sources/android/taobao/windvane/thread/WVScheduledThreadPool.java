package android.taobao.windvane.thread;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class WVScheduledThreadPool implements IWVScheduledThreadPool {
    public final ScheduledExecutorService executor;
    public final AtomicInteger mThreadCount = new AtomicInteger(0);

    public WVScheduledThreadPool(int i, final String str) {
        this.executor = Executors.newScheduledThreadPool(i, new ThreadFactory() { // from class: android.taobao.windvane.thread.WVScheduledThreadPool.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, str + WVScheduledThreadPool.this.mThreadCount.getAndIncrement());
            }
        });
    }

    @Override // android.taobao.windvane.thread.IWVScheduledThreadPool
    public ScheduledFuture<?> schedule(Runnable runnable, long j) {
        return this.executor.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    @Override // android.taobao.windvane.thread.IWVThreadPool
    public Future<?> submit(Runnable runnable) {
        return this.executor.submit(runnable);
    }

    @Override // android.taobao.windvane.thread.IWVThreadPool
    public void execute(Runnable runnable) {
        this.executor.execute(runnable);
    }
}
