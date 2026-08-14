package com.amap.api.col.p094s;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.amap.api.col.s.at */
/* JADX INFO: compiled from: ThreadPoolExecutorUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4136at {

    /* JADX INFO: renamed from: c */
    public static volatile C4136at f8148c;

    /* JADX INFO: renamed from: a */
    public BlockingQueue<Runnable> f8149a = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: b */
    public ExecutorService f8150b;

    /* JADX INFO: renamed from: a */
    public static C4136at m5798a() {
        if (f8148c == null) {
            synchronized (C4136at.class) {
                try {
                    if (f8148c == null) {
                        f8148c = new C4136at();
                    }
                } finally {
                }
            }
        }
        return f8148c;
    }

    /* JADX INFO: renamed from: b */
    public static void m5799b() {
        if (f8148c != null) {
            synchronized (C4136at.class) {
                try {
                    if (f8148c != null) {
                        f8148c.f8150b.shutdownNow();
                        f8148c.f8150b = null;
                        f8148c = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public C4136at() {
        this.f8150b = null;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        this.f8150b = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors * 2, 1L, TimeUnit.SECONDS, this.f8149a, new ThreadPoolExecutor.AbortPolicy());
    }

    /* JADX INFO: renamed from: a */
    public final void m5800a(Runnable runnable) {
        ExecutorService executorService = this.f8150b;
        if (executorService != null) {
            executorService.execute(runnable);
        }
    }
}
