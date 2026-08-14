package com.baidu.mobads.sdk.internal;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bg */
/* JADX INFO: loaded from: classes2.dex */
class ThreadFactoryC5728bg implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f21264a = new AtomicInteger(1);

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "MobAds-p-" + this.f21264a.getAndIncrement());
        thread.setUncaughtExceptionHandler(new C5729bh(this));
        return thread;
    }
}
