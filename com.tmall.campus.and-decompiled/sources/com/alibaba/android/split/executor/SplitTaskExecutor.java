package com.alibaba.android.split.executor;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class SplitTaskExecutor extends TaskExecutor {
    public static SplitTaskExecutor INSTANCE = new SplitTaskExecutor();
    public ThreadPoolExecutor mDiskIO;
    public final Object mLock = new Object();

    public static SplitTaskExecutor getInstance() {
        return INSTANCE;
    }

    public SplitTaskExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 5, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), SplitTaskFactory.INSTANCE);
        this.mDiskIO = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public void executeOnDiskIO(Runnable runnable) {
        this.mDiskIO.execute(runnable);
    }
}
