package com.huawei.updatesdk.p874b.p883g;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.g.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12850c {

    /* JADX INFO: renamed from: a */
    public static final ThreadPoolExecutor f54065a;

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f54066b;

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.g.c$a */
    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private final AtomicInteger f54067a = new AtomicInteger();

        /* JADX INFO: renamed from: b */
        private String f54068b;

        public a(String str) {
            this.f54068b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.f54068b + "#" + this.f54067a.incrementAndGet());
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f54065a = new ThreadPoolExecutor(2, 2, 10L, timeUnit, new LinkedBlockingQueue(), new a("UpdateSDK-ServerTask"));
        f54066b = new ThreadPoolExecutor(0, 2, 5L, timeUnit, new LinkedBlockingQueue(), new a("UpdateSDK-CheckTask"));
    }
}
