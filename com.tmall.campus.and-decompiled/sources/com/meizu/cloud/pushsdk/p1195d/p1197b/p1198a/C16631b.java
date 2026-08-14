package com.meizu.cloud.pushsdk.p1195d.p1197b.p1198a;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.b.a.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16631b {

    /* JADX INFO: renamed from: a */
    public static ExecutorService f61912a = null;

    /* JADX INFO: renamed from: b */
    public static int f61913b = 2;

    /* JADX INFO: renamed from: a */
    public static ExecutorService m72825a() {
        synchronized (C16631b.class) {
            try {
                if (f61912a == null) {
                    f61912a = Executors.newScheduledThreadPool(f61913b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f61912a;
    }

    /* JADX INFO: renamed from: a */
    public static Future m72826a(Callable callable) {
        return m72825a().submit(callable);
    }

    /* JADX INFO: renamed from: a */
    public static void m72827a(int i) {
        f61913b = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m72828a(Runnable runnable) {
        m72825a().execute(runnable);
    }
}
