package com.huawei.hms.hatool;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.huawei.hms.hatool.n0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12651n0 {

    /* JADX INFO: renamed from: b */
    public static C12651n0 f53385b;

    /* JADX INFO: renamed from: c */
    public static C12651n0 f53386c;

    /* JADX INFO: renamed from: a */
    public ThreadPoolExecutor f53387a = new ThreadPoolExecutor(0, 1, 60000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(5000));

    /* JADX INFO: renamed from: com.huawei.hms.hatool.n0$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public Runnable f53388a;

        public a(Runnable runnable) {
            this.f53388a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f53388a;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                    C12672y.m57059e("hmsSdk", "InnerTask : Exception has happened,From internal operations!");
                }
            }
        }
    }

    static {
        new C12651n0();
        new C12651n0();
        f53385b = new C12651n0();
        f53386c = new C12651n0();
    }

    /* JADX INFO: renamed from: a */
    public static C12651n0 m56941a() {
        return f53386c;
    }

    /* JADX INFO: renamed from: b */
    public static C12651n0 m56942b() {
        return f53385b;
    }

    /* JADX INFO: renamed from: a */
    public void m56943a(InterfaceRunnableC12648m0 interfaceRunnableC12648m0) {
        try {
            this.f53387a.execute(new a(interfaceRunnableC12648m0));
        } catch (RejectedExecutionException unused) {
            C12672y.m57059e("hmsSdk", "addToQueue() Exception has happened!Form rejected execution");
        }
    }
}
