package com.byazt.p483kk;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.byazt.p403ha.C8097dt;
import com.byazt.p403ha.C8099t;
import com.byazt.p478ke.C8601vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.kk.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1569, 73})
public class C8653i {

    /* JADX INFO: renamed from: a */
    public static final Object f38281a = new Object();

    /* JADX INFO: renamed from: dt */
    public static Handler f38282dt = null;

    /* JADX INFO: renamed from: fo */
    public static final Executor f38283fo;

    /* JADX INFO: renamed from: g */
    public static final ThreadPoolExecutor f38284g;

    /* JADX INFO: renamed from: i */
    public static HandlerThread f38285i = null;

    /* JADX INFO: renamed from: mj */
    public static final int f38286mj;

    /* JADX INFO: renamed from: t */
    public static boolean f38287t = false;

    /* JADX INFO: renamed from: vf */
    public static final /* synthetic */ boolean f38288vf = true;

    /* JADX INFO: renamed from: w */
    public static Handler f38289w;

    /* JADX INFO: renamed from: y */
    public static final int f38290y;

    static {
        m40029vf();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f38286mj = iAvailableProcessors;
        f38290y = Math.min(iAvailableProcessors, 4);
        f38284g = m40021g();
        f38283fo = m40020fo();
    }

    /* JADX INFO: renamed from: vf */
    public static void m40029vf() {
        try {
            HandlerThread handlerThread = new HandlerThread("gm_t_main", -19);
            f38285i = handlerThread;
            handlerThread.start();
            f38289w = new Handler(f38285i.getLooper());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: y */
    private static boolean m40034y() {
        HandlerThread handlerThread = f38285i;
        return (handlerThread == null || !handlerThread.isAlive() || f38289w == null) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m40030vf(Runnable runnable) {
        if (m40034y()) {
            if (m40025t()) {
                runnable.run();
                return;
            } else {
                f38289w.post(runnable);
                return;
            }
        }
        m40029vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m40031vf(Runnable runnable, long j) {
        if (m40034y()) {
            f38289w.postDelayed(runnable, j);
        } else {
            m40029vf();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Looper m40016a() {
        if (m40034y()) {
            return f38285i.getLooper();
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m40025t() {
        return m40034y() && f38285i.getLooper() == Looper.myLooper();
    }

    /* JADX INFO: renamed from: vf */
    public static ThreadFactory m40028vf(final String str) {
        return new ThreadFactory() { // from class: com.byazt.kk.i.1

            /* JADX INFO: renamed from: a */
            public final AtomicInteger f38291a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new C8099t(runnable, str + " # " + this.f38291a.getAndIncrement());
            }
        };
    }

    /* JADX INFO: renamed from: dt */
    public static Handler m40018dt() {
        Handler handler;
        synchronized (f38281a) {
            try {
                if (f38282dt == null) {
                    if (f38287t) {
                        throw new RuntimeException("Did not yet override the UI thread");
                    }
                    f38282dt = new Handler(Looper.getMainLooper());
                }
                handler = f38282dt;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: a */
    public static void m40017a(Runnable runnable) {
        if (m40022i()) {
            runnable.run();
            return;
        }
        FutureTask futureTask = new FutureTask(runnable, null);
        m40027vf(futureTask);
        try {
            futureTask.get();
        } catch (Exception e) {
            throw new RuntimeException("Exception occured while waiting for runnable", e);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m40024t(Runnable runnable) {
        if (m40022i()) {
            runnable.run();
        } else {
            m40018dt().post(runnable);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static <T> FutureTask<T> m40027vf(FutureTask<T> futureTask) {
        m40018dt().post(futureTask);
        return futureTask;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m40022i() {
        return m40018dt().getLooper() == Looper.myLooper();
    }

    /* JADX INFO: renamed from: vf */
    public static ExecutorService m40026vf(String str, int i, RejectedExecutionHandler rejectedExecutionHandler) {
        return new C8097dt(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(i), m40028vf("gm_t_single_".concat(String.valueOf(str))), rejectedExecutionHandler);
    }

    /* JADX INFO: renamed from: g */
    private static ThreadPoolExecutor m40021g() {
        int i = f38290y;
        C8097dt c8097dt = new C8097dt(i, i, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(1024), m40028vf("gm_t_executor:"), new ThreadPoolExecutor.DiscardOldestPolicy() { // from class: com.byazt.kk.i.2
            @Override // java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy, java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                super.rejectedExecution(runnable, threadPoolExecutor);
                C8601vf.m39800vf().m39808t();
            }
        });
        try {
            c8097dt.allowCoreThreadTimeOut(true);
        } catch (Exception e) {
            C8826qa.m41128t("ThreadHelper", "stackerror:", e);
        } catch (NoSuchMethodError e2) {
            C8826qa.m41139vf(e2);
        }
        return c8097dt;
    }

    /* JADX INFO: renamed from: w */
    public static Executor m40033w() {
        return f38284g;
    }

    /* JADX INFO: renamed from: fo */
    private static Executor m40020fo() {
        return new C8097dt(2, 2, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), m40028vf("gm_t_log_upload:"), new ThreadPoolExecutor.DiscardPolicy());
    }

    /* JADX INFO: renamed from: mj */
    public static Executor m40023mj() {
        return f38283fo;
    }

    /* JADX INFO: renamed from: dt */
    public static void m40019dt(Runnable runnable) {
        m40032vf(f38284g, runnable);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m40032vf(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
            return true;
        } catch (Throwable th) {
            C8826qa.m41128t("ThreadHelper", "stackerror:", th);
            return false;
        }
    }
}
