package com.hihonor.push.sdk;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.hihonor.push.sdk.b1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C12378b1 {

    /* JADX INFO: renamed from: d */
    public static final C12378b1 f52651d = new C12378b1();

    /* JADX INFO: renamed from: a */
    public volatile Executor f52652a;

    /* JADX INFO: renamed from: b */
    public volatile ExecutorService f52653b;

    /* JADX INFO: renamed from: c */
    public final Object f52654c = new Object();

    /* JADX INFO: renamed from: com.hihonor.push.sdk.b1$a */
    public static class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m56042a() {
        C12378b1 c12378b1 = f52651d;
        if (c12378b1.f52652a == null) {
            synchronized (c12378b1.f52654c) {
                try {
                    if (c12378b1.f52652a == null) {
                        c12378b1.f52652a = new a();
                    }
                } finally {
                }
            }
        }
        return c12378b1.f52652a;
    }

    /* JADX INFO: renamed from: c */
    public static ExecutorService m56044c() {
        return f52651d.m56045b();
    }

    /* JADX INFO: renamed from: b */
    public final ExecutorService m56045b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 10, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public static void m56043a(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            m56042a().execute(runnable);
        }
    }
}
