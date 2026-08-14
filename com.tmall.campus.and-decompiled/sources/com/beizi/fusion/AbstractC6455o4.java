package com.beizi.fusion;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.o4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6455o4 {

    /* JADX INFO: renamed from: a */
    private static final int f25543a;

    /* JADX INFO: renamed from: b */
    private static final int f25544b;

    /* JADX INFO: renamed from: c */
    private static final LinkedBlockingQueue f25545c;

    /* JADX INFO: renamed from: d */
    private static final LinkedBlockingQueue f25546d;

    /* JADX INFO: renamed from: e */
    private static final ArrayBlockingQueue f25547e;

    /* JADX INFO: renamed from: com.beizi.fusion.o4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f25543a = iAvailableProcessors;
        f25544b = Math.max((iAvailableProcessors / 2) + 1, 4);
        f25545c = new LinkedBlockingQueue();
        f25546d = new LinkedBlockingQueue();
        f25547e = new ArrayBlockingQueue(50);
    }

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m23478a() {
        return new ThreadPoolExecutor(2, f25544b, 5L, TimeUnit.SECONDS, f25545c, new ThreadFactoryC6383m4(5, "BeiZi-adsdk-adrequest-thread-"), m23483f());
    }

    /* JADX INFO: renamed from: b */
    public static ThreadPoolExecutor m23479b() {
        return new ThreadPoolExecutor(2, f25544b, 5L, TimeUnit.SECONDS, f25545c, new ThreadFactoryC6383m4(5, "BeiZi-adsdk-adrequest-thread-"), m23483f());
    }

    /* JADX INFO: renamed from: c */
    public static ThreadPoolExecutor m23480c() {
        return new ThreadPoolExecutor(0, 2, 5L, TimeUnit.SECONDS, f25546d, new ThreadFactoryC6383m4(5, "BeiZi-adsdk-heartbeat-thread-"), m23483f());
    }

    /* JADX INFO: renamed from: d */
    public static ThreadPoolExecutor m23481d() {
        return new ThreadPoolExecutor(2, 6, 20L, TimeUnit.SECONDS, f25547e, new ThreadFactoryC6383m4(5, "BeiZi-adsdk-file-log-upload-thread-"), m23483f());
    }

    /* JADX INFO: renamed from: e */
    public static ScheduledThreadPoolExecutor m23482e() {
        return (ScheduledThreadPoolExecutor) Executors.newScheduledThreadPool(4);
    }

    /* JADX INFO: renamed from: f */
    public static RejectedExecutionHandler m23483f() {
        return new a();
    }
}
