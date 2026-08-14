package com.baidu.mobads.sdk.internal;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bi */
/* JADX INFO: loaded from: classes2.dex */
class RejectedExecutionHandlerC5730bi implements RejectedExecutionHandler {
    @Override // java.util.concurrent.RejectedExecutionHandler
    public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        C5719az.m18112h("ThreadPoolFactory").mo18142e("Exceeded ThreadPoolExecutor pool size");
        synchronized (this) {
            try {
                if (C5727bf.f21260d == null) {
                    LinkedBlockingQueue unused = C5727bf.f21261e = new LinkedBlockingQueue();
                    ThreadPoolExecutor unused2 = C5727bf.f21260d = new ThreadPoolExecutor(2, 2, 60L, TimeUnit.SECONDS, C5727bf.f21261e, C5727bf.f21262f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C5727bf.f21260d.execute(runnable);
    }
}
