package com.p1574uc.webview.base.task;

import android.os.AsyncTask;
import com.p1574uc.webview.base.Log;
import java.lang.Thread;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.uc.webview.base.task.e */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23710e extends ITaskExecutor {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f74147a;

    /* JADX INFO: renamed from: b */
    private final ScheduledThreadPoolExecutor f74148b;

    /* JADX INFO: renamed from: c */
    private final Thread.UncaughtExceptionHandler f74149c;

    /* JADX INFO: renamed from: com.uc.webview.base.task.e$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C23710e f74153a = new C23710e(0);
    }

    public /* synthetic */ C23710e(byte b) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C23710e m81686a() {
        return a.f74153a;
    }

    private C23710e() {
        this.f74147a = new AtomicInteger(0);
        this.f74149c = new Thread.UncaughtExceptionHandler() { // from class: com.uc.webview.base.task.e.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                Log.m81522w("Task.pl", thread.getName() + " uncaughtException", th);
            }
        };
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(3, new ThreadFactory() { // from class: com.uc.webview.base.task.e.2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C23710e.m81687a(C23710e.this, runnable);
            }
        }, new RejectedExecutionHandler() { // from class: com.uc.webview.base.task.e.3
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                Log.m81521w("Task.pl", "no available resource for ".concat(String.valueOf(runnable)));
                AsyncTask.execute(runnable);
            }
        });
        this.f74148b = scheduledThreadPoolExecutor;
        try {
            scheduledThreadPoolExecutor.setMaximumPoolSize(5);
            scheduledThreadPoolExecutor.setKeepAliveTime(35L, TimeUnit.SECONDS);
            scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            Log.m81522w("Task.pl", "config executor failed", th);
        }
    }

    @Override // com.p1574uc.webview.base.task.ITaskExecutor
    public final void execute(Runnable runnable) {
        this.f74148b.execute(runnable);
    }

    @Override // com.p1574uc.webview.base.task.ITaskExecutor
    public final void schedule(Runnable runnable, long j) {
        this.f74148b.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m81687a(C23710e c23710e, Runnable runnable) {
        String strM81688a = C23711f.m81688a("pool-" + String.valueOf(c23710e.f74147a.incrementAndGet()));
        Thread thread = new Thread(runnable, strM81688a);
        thread.setUncaughtExceptionHandler(c23710e.f74149c);
        Log.m81515d("Task.pl", "create: ".concat(String.valueOf(strM81688a)));
        return thread;
    }
}
