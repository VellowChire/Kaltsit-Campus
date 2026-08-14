package com.smartdigimkt.p1435x3;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.smartdigimkt.x3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RejectedExecutionHandlerC19198a implements RejectedExecutionHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19199b f70773a;

    public RejectedExecutionHandlerC19198a(C19199b c19199b) {
        this.f70773a = c19199b;
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        Objects.toString(threadPoolExecutor);
        this.f70773a.f70774a.execute(runnable);
    }
}
