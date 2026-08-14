package com.kuaishou.weapon.p887p0;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.n */
/* JADX INFO: loaded from: classes5.dex */
public class C13003n {

    /* JADX INFO: renamed from: a */
    private static volatile C13003n f54672a = null;

    /* JADX INFO: renamed from: b */
    private static int f54673b = 3;

    /* JADX INFO: renamed from: c */
    private static int f54674c = 6;

    /* JADX INFO: renamed from: d */
    private static ThreadPoolExecutor f54675d;

    private C13003n() {
    }

    /* JADX INFO: renamed from: a */
    public static C13003n m58645a() {
        if (f54672a == null) {
            synchronized (C13003n.class) {
                try {
                    if (f54672a == null) {
                        f54672a = new C13003n();
                    }
                    if (f54675d == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f54673b, f54674c, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(50), new RejectedExecutionHandler() { // from class: com.kuaishou.weapon.p0.n.1
                            @Override // java.util.concurrent.RejectedExecutionHandler
                            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                            }
                        });
                        f54675d = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f54672a;
    }

    /* JADX INFO: renamed from: a */
    public static C13003n m58646a(int i, int i2) {
        if (f54672a == null) {
            synchronized (C13003n.class) {
                try {
                    if (f54672a == null) {
                        f54673b = i;
                        f54674c = i2;
                        f54672a = new C13003n();
                        if (f54675d == null) {
                            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f54673b, f54674c, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(50), new RejectedExecutionHandler() { // from class: com.kuaishou.weapon.p0.n.2
                                @Override // java.util.concurrent.RejectedExecutionHandler
                                public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                                }
                            });
                            f54675d = threadPoolExecutor;
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                        }
                    }
                } finally {
                }
            }
        }
        return f54672a;
    }

    /* JADX INFO: renamed from: a */
    public void m58647a(Runnable runnable) {
        if (runnable != null) {
            try {
                f54675d.execute(runnable);
            } catch (Exception unused) {
            }
        }
    }
}
