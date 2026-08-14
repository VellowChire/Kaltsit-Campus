package com.huawei.hmf.tasks.p846a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C12466a {

    /* JADX INFO: renamed from: a */
    static final int f52843a;

    /* JADX INFO: renamed from: b */
    static final int f52844b;

    /* JADX INFO: renamed from: c */
    private static final C12466a f52845c = new C12466a();

    /* JADX INFO: renamed from: e */
    private static final int f52846e;

    /* JADX INFO: renamed from: d */
    private final Executor f52847d = new a(0);

    /* JADX INFO: renamed from: com.huawei.hmf.tasks.a.a$a */
    public static class a implements Executor {
        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f52846e = iAvailableProcessors;
        f52843a = iAvailableProcessors + 1;
        f52844b = (iAvailableProcessors * 2) + 1;
    }

    /* JADX INFO: renamed from: a */
    public static ExecutorService m56165a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f52843a, f52844b, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m56166b() {
        return f52845c.f52847d;
    }
}
