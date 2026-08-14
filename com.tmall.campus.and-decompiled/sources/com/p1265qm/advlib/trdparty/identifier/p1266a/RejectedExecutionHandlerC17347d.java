package com.p1265qm.advlib.trdparty.identifier.p1266a;

import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.d */
/* JADX INFO: loaded from: classes6.dex */
class RejectedExecutionHandlerC17347d implements RejectedExecutionHandler {
    @Override // java.util.concurrent.RejectedExecutionHandler
    public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        new ThreadFactoryC17348e("rejected").newThread(runnable).start();
    }
}
