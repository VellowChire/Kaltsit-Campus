package com.tmall.campus.scancode;

import android.util.Log;
import com.alipay.mobile.bqcscanservice.executor.ScanRecognizedExecutor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes7.dex */
public class ScanExecutor {
    public static ThreadPoolExecutor executor;

    public static void open() {
        executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(1);
        Log.d(ScanRecognizedExecutor.TAG, "Open Successfully : " + executor);
    }

    public static void execute(Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = executor;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(runnable);
        } else {
            Log.w(ScanRecognizedExecutor.TAG, "Executor is dead", new Throwable());
        }
    }

    public static void close() {
        ThreadPoolExecutor threadPoolExecutor = executor;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        try {
            executor.shutdownNow();
            Log.d(ScanRecognizedExecutor.TAG, "Shutdown Successfully : " + executor);
            executor = null;
        } catch (Exception unused) {
            Log.e(ScanRecognizedExecutor.TAG, "Shutdown executor failed");
        }
    }
}
