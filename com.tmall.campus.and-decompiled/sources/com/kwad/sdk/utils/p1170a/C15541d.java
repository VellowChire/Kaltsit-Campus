package com.kwad.sdk.utils.p1170a;

import com.kwad.sdk.utils.p1170a.C15540c;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.sdk.utils.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15541d {
    static C15540c.d bsx;
    static volatile Executor bsy;
    static ExecutorService bsz = Executors.newSingleThreadExecutor();

    private C15541d() {
    }

    /* JADX INFO: renamed from: a */
    public static void m70773a(C15540c.d dVar) {
        bsx = dVar;
    }

    public static void setExecutor(Executor executor) {
        if (executor != null) {
            bsy = executor;
        }
    }

    public static Executor getExecutor() {
        if (bsy == null) {
            synchronized (C15541d.class) {
                try {
                    if (bsy == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        bsy = threadPoolExecutor;
                    }
                } finally {
                }
            }
        }
        return bsy;
    }
}
