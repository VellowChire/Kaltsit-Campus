package com.smartdigimkt.p1443z;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.smartdigimkt.z.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19270f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19281q f71054a;

    public RunnableC19270f(C19281q c19281q) {
        this.f71054a = c19281q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
        executorServiceNewFixedThreadPool.submit(new RunnableC19269e(this, executorServiceNewFixedThreadPool));
        try {
            synchronized (executorServiceNewFixedThreadPool) {
                executorServiceNewFixedThreadPool.wait(2000L);
            }
            executorServiceNewFixedThreadPool.shutdownNow();
            this.f71054a.m78377a(4);
        } catch (Throwable unused) {
            this.f71054a.m78377a(4);
        }
    }
}
