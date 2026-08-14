package com.meishu.sdk.core.utils;

import android.os.Build;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.h0 */
/* JADX INFO: compiled from: LocalThreadPools.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16085h0 {

    /* JADX INFO: renamed from: a */
    public static ExecutorService f60202a;

    /* JADX INFO: renamed from: b */
    public static final int f60203b;

    /* JADX INFO: renamed from: c */
    public static final int f60204c;

    /* JADX INFO: renamed from: d */
    public static final BlockingQueue<Runnable> f60205d;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.h0$a */
    /* JADX INFO: compiled from: LocalThreadPools.java */
    public static class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.h0$b */
    /* JADX INFO: compiled from: LocalThreadPools.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static C16085h0 f60206a = new C16085h0();
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f60203b = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        f60204c = "HUAWEI".equalsIgnoreCase(Build.MANUFACTURER) ? 15 : (iAvailableProcessors * 3) + 1;
        f60205d = new LinkedBlockingQueue(8);
    }

    public C16085h0() {
        m71900a();
    }

    /* JADX INFO: renamed from: a */
    public final void m71900a() {
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f60203b, f60204c, 10L, TimeUnit.SECONDS, f60205d, new a());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            f60202a = threadPoolExecutor;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m71901a(Runnable runnable) {
        try {
            f60202a.execute(runnable);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
