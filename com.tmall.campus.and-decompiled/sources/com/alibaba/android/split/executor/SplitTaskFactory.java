package com.alibaba.android.split.executor;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class SplitTaskFactory implements ThreadFactory {
    public static final SplitTaskFactory INSTANCE = new SplitTaskFactory();
    public AtomicInteger atomicInteger = new AtomicInteger();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "#SplitInstallThread-" + this.atomicInteger.incrementAndGet());
    }
}
