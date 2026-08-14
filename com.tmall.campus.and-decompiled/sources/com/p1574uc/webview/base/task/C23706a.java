package com.p1574uc.webview.base.task;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.uc.webview.base.task.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23706a {

    /* JADX INFO: renamed from: a */
    private ScheduledThreadPoolExecutor f74124a;

    /* JADX INFO: renamed from: com.uc.webview.base.task.a$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        String f74125a;

        /* JADX INFO: renamed from: b */
        int f74126b;

        public a(String str, int i) {
            this.f74125a = str;
            i = i <= 0 ? 1 : i;
            this.f74126b = i > 10 ? 10 : i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f74125a);
            thread.setPriority(this.f74126b);
            return thread;
        }
    }

    public C23706a(String str) {
        this(str, Thread.currentThread().getPriority());
    }

    private C23706a(String str, int i) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new a(str, i));
        this.f74124a = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(35000L, TimeUnit.MILLISECONDS);
        this.f74124a.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m81663a(Runnable runnable) {
        this.f74124a.execute(runnable);
    }
}
