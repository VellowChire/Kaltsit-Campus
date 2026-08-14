package com.ubix.ssp.p1504ad.p1509e.p1520r;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.m */
/* JADX INFO: loaded from: classes7.dex */
public class RunnableC23222m implements Runnable {

    /* JADX INFO: renamed from: a */
    private C23221l f72496a;

    /* JADX INFO: renamed from: b */
    private ExecutorService f72497b;

    /* JADX INFO: renamed from: c */
    private boolean f72498c = false;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.m$a */
    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Ubix.TaskExecuteThread");
        }
    }

    public RunnableC23222m() {
        try {
            this.f72496a = C23221l.m79562a();
            this.f72497b = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a());
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f72498c) {
            try {
                this.f72497b.execute(this.f72496a.m79566c());
            } catch (Exception e) {
                C23217h.m79522a(e);
                return;
            }
        }
        while (true) {
            Runnable runnableM79565b = this.f72496a.m79565b();
            if (runnableM79565b == null) {
                this.f72497b.shutdown();
                return;
            }
            this.f72497b.execute(runnableM79565b);
        }
    }
}
