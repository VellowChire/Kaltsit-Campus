package com.p1265qm.advlib.trdparty.identifier.p1266a;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.f */
/* JADX INFO: loaded from: classes6.dex */
public class C17349f {

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor f64390a;

    /* JADX INFO: renamed from: b */
    public static ThreadPoolExecutor f64391b;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f64390a = new ThreadPoolExecutor(2, 8, 10L, timeUnit, new LinkedBlockingQueue(16), new ThreadFactoryC17348e("pool"), new RejectedExecutionHandlerC17347d());
        f64391b = new ThreadPoolExecutor(2, 2, 10L, timeUnit, new LinkedBlockingQueue(4), new ThreadFactoryC17348e("id_thread"), new RejectedExecutionHandlerC17347d());
    }
}
