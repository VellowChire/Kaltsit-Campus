package com.taobao.tao.log.utils;

import androidx.annotation.Nullable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class TLogThreadPool {
    private ThreadPoolExecutor executor;
    private ScheduledThreadPoolExecutor uploadExecutor;

    private TLogThreadPool() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.taobao.tao.log.utils.TLogThreadPool$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return TLogThreadPool.lambda$new$0(runnable);
            }
        });
        this.uploadExecutor = scheduledThreadPoolExecutor;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        scheduledThreadPoolExecutor.setKeepAliveTime(1L, timeUnit);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 3L, timeUnit, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.taobao.tao.log.utils.TLogThreadPool$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return TLogThreadPool.lambda$new$1(runnable);
            }
        });
        this.executor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.uploadExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$new$0(Runnable runnable) {
        return new Thread(runnable, "tlog-thread");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$new$1(Runnable runnable) {
        return new Thread(runnable, "tlog-write-thread");
    }

    public static class SingletonHolder {
        private static final TLogThreadPool INSTANCE = new TLogThreadPool();

        private SingletonHolder() {
        }
    }

    public static TLogThreadPool getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void execute(Runnable command) {
        this.executor.execute(command);
    }

    public void executeUpload(Runnable command) {
        this.uploadExecutor.execute(command);
    }

    public void schedule(@Nullable Runnable command, long delay, TimeUnit unit) {
        this.uploadExecutor.schedule(command, delay, unit);
    }
}
