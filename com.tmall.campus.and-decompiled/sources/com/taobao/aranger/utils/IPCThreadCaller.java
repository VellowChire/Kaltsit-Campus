package com.taobao.aranger.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class IPCThreadCaller {
    public static volatile IPCThreadCaller sInstance;
    public final ThreadPoolExecutor mThreadPoolExecutor;
    public final ExecutorService mSingleExecutorService = Executors.newSingleThreadExecutor();
    public final Handler mUiHandler = new Handler(Looper.getMainLooper());

    public static IPCThreadCaller getImpl() {
        if (sInstance == null) {
            synchronized (IPCThreadCaller.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new IPCThreadCaller();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public IPCThreadCaller() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 4, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new IPCThreadFactory());
        this.mThreadPoolExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static void post(boolean z, boolean z2, Runnable runnable) {
        if (z) {
            getImpl().mUiHandler.post(runnable);
        } else if (z2) {
            getImpl().mSingleExecutorService.execute(runnable);
        } else {
            getImpl().mThreadPoolExecutor.execute(runnable);
        }
    }

    public static class IPCThreadFactory implements ThreadFactory {
        public final AtomicInteger mCount;

        public IPCThreadFactory() {
            this.mCount = new AtomicInteger();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(runnable, "ARanger  Thread:" + this.mCount.getAndIncrement());
        }
    }
}
