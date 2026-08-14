package com.didi.drouter.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class RouterExecutor {
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());
    public static ExecutorService threadPool = new RouterThreadExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue());

    public static void execute(int mode, Runnable runnable) {
        if (mode == 1) {
            main(runnable);
        } else if (mode == 2) {
            worker(runnable);
        } else {
            runnable.run();
        }
    }

    public static void main(Runnable runnable) {
        main(runnable, 0L);
    }

    public static void main(Runnable runnable, long timeDelay) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread() && timeDelay == 0) {
            runnable.run();
        } else {
            mainHandler.postDelayed(runnable, timeDelay);
        }
    }

    public static void worker(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread() || Thread.currentThread().getName().contains("Binder")) {
            threadPool.submit(runnable);
        } else {
            runnable.run();
        }
    }

    public static void submit(Runnable runnable) {
        threadPool.submit(runnable);
    }

    public static class RouterThreadExecutor extends ThreadPoolExecutor {
        public RouterThreadExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue) {
            super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable r, Throwable t) {
            super.afterExecute(r, t);
            if (t == null && (r instanceof Future) && ((Future) r).isDone()) {
                try {
                    ((Future) r).get();
                } catch (InterruptedException unused) {
                } catch (ExecutionException e) {
                    t = e.getCause();
                }
            }
            if (t != null) {
                throw new RuntimeException(t);
            }
        }
    }
}
