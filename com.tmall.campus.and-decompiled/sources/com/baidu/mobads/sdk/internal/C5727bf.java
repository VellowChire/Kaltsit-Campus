package com.baidu.mobads.sdk.internal;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bf */
/* JADX INFO: loaded from: classes2.dex */
public class C5727bf {

    /* JADX INFO: renamed from: a */
    private static final String f21257a = "ThreadPoolFactory";

    /* JADX INFO: renamed from: b */
    private static final int f21258b = 2;

    /* JADX INFO: renamed from: c */
    private static final int f21259c = 60;

    /* JADX INFO: renamed from: d */
    private static ThreadPoolExecutor f21260d;

    /* JADX INFO: renamed from: e */
    private static LinkedBlockingQueue<Runnable> f21261e;

    /* JADX INFO: renamed from: f */
    private static final ThreadFactory f21262f = new ThreadFactoryC5728bg();

    /* JADX INFO: renamed from: g */
    private static final RejectedExecutionHandler f21263g = new RejectedExecutionHandlerC5730bi();

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m18178a(int i, int i2) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f21262f);
        threadPoolExecutor.setRejectedExecutionHandler(f21263g);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public static ScheduledThreadPoolExecutor m18176a(int i) {
        return new ScheduledThreadPoolExecutor(i, f21262f);
    }
}
