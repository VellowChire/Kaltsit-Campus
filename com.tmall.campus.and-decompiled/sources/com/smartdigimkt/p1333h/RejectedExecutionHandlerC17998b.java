package com.smartdigimkt.p1333h;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.smartdigimkt.h.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RejectedExecutionHandlerC17998b implements RejectedExecutionHandler {
    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        Objects.toString(runnable);
        Thread.currentThread().getId();
    }
}
