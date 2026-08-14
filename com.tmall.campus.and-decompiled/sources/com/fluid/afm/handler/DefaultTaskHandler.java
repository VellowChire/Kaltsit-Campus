package com.fluid.afm.handler;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultTaskHandler implements BackgroundTaskHandler {
    private final ExecutorService executor = Executors.newCachedThreadPool();

    @Override // com.fluid.afm.handler.BackgroundTaskHandler
    public void execute(Runnable runnable) {
        this.executor.submit(runnable);
    }

    @Override // com.fluid.afm.handler.BackgroundTaskHandler
    public ThreadPoolExecutor acquireNormalThreadPoolExecutor() {
        return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue());
    }
}
