package p007cj.mobile.adsdk.lib.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile._ib;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils._d */
/* JADX INFO: loaded from: classes.dex */
public final class C1976_d {

    /* JADX INFO: renamed from: _a */
    public static final _b f2671_a = new _b(TimeUnit.SECONDS, new LinkedBlockingQueue(60), new _a(), new ThreadPoolExecutor.DiscardOldestPolicy());

    /* JADX INFO: renamed from: _b */
    public static final Handler f2672_b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils._d$_a */
    public class _a implements ThreadFactory {

        /* JADX INFO: renamed from: _a */
        public final AtomicInteger f2673_a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sbM779_a = _ib.m779_a("IO-Thread-");
            sbM779_a.append(this.f2673_a.getAndIncrement());
            return new Thread(runnable, sbM779_a.toString());
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils._d$_b */
    public class _b extends ThreadPoolExecutor {
        public _b(TimeUnit timeUnit, LinkedBlockingQueue linkedBlockingQueue, _a _aVar, ThreadPoolExecutor.DiscardOldestPolicy discardOldestPolicy) {
            super(4, 8, 60L, timeUnit, linkedBlockingQueue, _aVar, discardOldestPolicy);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            allowCoreThreadTimeOut(true);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils._d$_c */
    public static class _c implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final Runnable f2674_a;

        public _c(Runnable runnable) {
            this.f2674_a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable = this.f2674_a;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception e) {
                    Logger.m1205e(e.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1229_a(Runnable runnable) {
        if (runnable != null) {
            f2672_b.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: renamed from: _b */
    public static void m1230_b(Runnable runnable) {
        f2671_a.execute(new _c(runnable));
    }

    /* JADX INFO: renamed from: _c */
    public static void m1231_c(Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            f2672_b.post(new _c(runnable));
            return;
        }
        try {
            runnable.run();
        } catch (Exception e) {
            Logger.m1205e(e.getMessage());
        }
    }
}
