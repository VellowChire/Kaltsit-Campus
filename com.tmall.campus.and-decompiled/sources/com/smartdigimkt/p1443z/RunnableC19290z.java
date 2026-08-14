package com.smartdigimkt.p1443z;

import com.smartdigimkt.p1343i3.AbstractC18074c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.smartdigimkt.z.z */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19290z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18074c f71108a;

    public RunnableC19290z(AbstractC18074c abstractC18074c) {
        this.f71108a = abstractC18074c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
        executorServiceNewFixedThreadPool.submit(new RunnableC19289y(this, executorServiceNewFixedThreadPool));
        try {
            synchronized (executorServiceNewFixedThreadPool) {
                executorServiceNewFixedThreadPool.wait(5000L);
            }
            executorServiceNewFixedThreadPool.shutdownNow();
        } catch (Throwable unused) {
        }
    }
}
