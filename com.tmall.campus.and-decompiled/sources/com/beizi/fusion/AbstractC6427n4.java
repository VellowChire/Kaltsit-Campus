package com.beizi.fusion;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.n4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6427n4 {

    /* JADX INFO: renamed from: a */
    private static final int f25408a;

    /* JADX INFO: renamed from: b */
    private static final int f25409b;

    /* JADX INFO: renamed from: c */
    private static final LinkedBlockingQueue f25410c;

    /* JADX INFO: renamed from: d */
    private static final LinkedBlockingQueue f25411d;

    /* JADX INFO: renamed from: e */
    private static final LinkedBlockingQueue f25412e;

    /* JADX INFO: renamed from: f */
    private static final ArrayBlockingQueue f25413f;

    /* JADX INFO: renamed from: com.beizi.fusion.n4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f25408a = iAvailableProcessors;
        f25409b = Math.max((iAvailableProcessors / 2) + 1, 4);
        f25410c = new LinkedBlockingQueue();
        f25411d = new LinkedBlockingQueue();
        f25412e = new LinkedBlockingQueue();
        f25413f = new ArrayBlockingQueue(200);
    }

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m23278a() {
        return new ThreadPoolExecutor(2, f25409b, 5L, TimeUnit.SECONDS, f25410c, new ThreadFactoryC6355l4(5, "afAd-"), m23282e());
    }

    /* JADX INFO: renamed from: b */
    public static ThreadPoolExecutor m23279b() {
        return new ThreadPoolExecutor(2, f25409b, 5L, TimeUnit.SECONDS, f25411d, new ThreadFactoryC6355l4(5, "afHb-"), m23282e());
    }

    /* JADX INFO: renamed from: c */
    public static ThreadPoolExecutor m23280c() {
        return new ThreadPoolExecutor(2, f25409b, 20L, TimeUnit.SECONDS, f25412e, new ThreadFactoryC6355l4(5, "afIt-"), m23282e());
    }

    /* JADX INFO: renamed from: d */
    public static ThreadPoolExecutor m23281d() {
        return new ThreadPoolExecutor(2, 20, 20L, TimeUnit.SECONDS, f25413f, new ThreadFactoryC6355l4(5, "afFu-"), m23282e());
    }

    /* JADX INFO: renamed from: e */
    public static RejectedExecutionHandler m23282e() {
        return new a();
    }
}
