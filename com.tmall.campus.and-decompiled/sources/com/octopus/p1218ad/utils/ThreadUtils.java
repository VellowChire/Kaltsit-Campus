package com.octopus.p1218ad.utils;

import android.os.Handler;
import android.os.Looper;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class ThreadUtils {

    /* JADX INFO: renamed from: a */
    private static final ThreadPoolExecutor f64313a;

    /* JADX INFO: renamed from: b */
    private static final ThreadPoolExecutor f64314b;
    public static Handler mMainHandler;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f64313a = new ThreadPoolExecutor(5, 20, 2L, timeUnit, new LinkedBlockingQueue(128));
        f64314b = new ThreadPoolExecutor(5, 20, 2L, timeUnit, new LinkedBlockingQueue(128));
        mMainHandler = new Handler(Looper.getMainLooper());
    }

    public static void runOnThreadPool(Runnable runnable) {
        try {
            ThreadPoolExecutor threadPoolExecutor = f64313a;
            if (threadPoolExecutor.isShutdown()) {
                return;
            }
            threadPoolExecutor.execute(runnable);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    public static void runOnLogThreadPool(Runnable runnable) {
        try {
            ThreadPoolExecutor threadPoolExecutor = f64314b;
            if (threadPoolExecutor.isShutdown()) {
                return;
            }
            threadPoolExecutor.execute(runnable);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    public static void runOnUIThread(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            mMainHandler.post(runnable);
        }
    }

    public static void runOnUIThreadByThreadPool(final Runnable runnable) {
        f64313a.execute(new Runnable() { // from class: com.octopus.ad.utils.ThreadUtils.1
            @Override // java.lang.Runnable
            public void run() {
                ThreadUtils.mMainHandler.post(runnable);
            }
        });
    }

    public static <T> Future<T> runOnThreadPool(Callable<T> callable) {
        return f64313a.submit(callable);
    }
}
