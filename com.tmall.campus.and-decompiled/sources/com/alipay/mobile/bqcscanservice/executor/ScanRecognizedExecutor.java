package com.alipay.mobile.bqcscanservice.executor;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import androidx.annotation.NonNull;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class ScanRecognizedExecutor {
    public static final String TAG = "ScanExecutor";
    private static ThreadPoolExecutor executor = null;
    private static boolean sHandlerEmpty = true;
    private static Handler sRecognizeHandler = null;
    private static HandlerThread sRecognizeHandlerThread = null;
    private static volatile long sTid = 0;
    public static volatile boolean sUseNewExecutor = false;

    public static void open() {
        if (!sUseNewExecutor) {
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) Executors.newFixedThreadPool(1);
            executor = threadPoolExecutor;
            threadPoolExecutor.setThreadFactory(new ThreadFactory() { // from class: com.alipay.mobile.bqcscanservice.executor.ScanRecognizedExecutor.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(@NonNull Runnable runnable) {
                    Thread thread = new Thread(runnable, "ScanRecognize");
                    thread.setPriority(10);
                    return thread;
                }
            });
            executor.execute(new Runnable() { // from class: com.alipay.mobile.bqcscanservice.executor.ScanRecognizedExecutor.2
                @Override // java.lang.Runnable
                public void run() {
                    long unused = ScanRecognizedExecutor.sTid = Process.myTid();
                }
            });
        } else {
            HandlerThread handlerThread = new HandlerThread("ScanRecognize", -8);
            sRecognizeHandlerThread = handlerThread;
            handlerThread.start();
            sRecognizeHandler = new Handler(sRecognizeHandlerThread.getLooper());
        }
        MPaasLogger.m2337d(TAG, "Open Successfully : " + executor);
    }

    public static void execute(boolean z, Runnable runnable) {
        if (!z) {
            if (!sUseNewExecutor) {
                ThreadPoolExecutor threadPoolExecutor = executor;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.execute(runnable);
                    return;
                }
                MPaasLogger.m2342w(TAG, "Executor is dead: " + sUseNewExecutor);
                return;
            }
            Handler handler = sRecognizeHandler;
            if (handler != null) {
                handler.post(new StateRunnable(runnable));
                return;
            }
            MPaasLogger.m2342w(TAG, "Executor is dead: " + sUseNewExecutor);
            return;
        }
        runnable.run();
    }

    public static boolean isEmpty(boolean z) {
        boolean z2;
        if (!z) {
            if (!sUseNewExecutor) {
                ThreadPoolExecutor threadPoolExecutor = executor;
                if (threadPoolExecutor != null) {
                    boolean z3 = threadPoolExecutor.getActiveCount() == 0;
                    MPaasLogger.m2342w(TAG, "64: Executor is empty: " + z3);
                    return z3;
                }
                MPaasLogger.m2342w(TAG, "66: Executor is empty: false");
                return false;
            }
            if (sRecognizeHandler != null) {
                synchronized (ScanRecognizedExecutor.class) {
                    z2 = sHandlerEmpty;
                }
                return z2;
            }
            MPaasLogger.m2342w(TAG, "67: Handler is null: false");
            return false;
        }
        MPaasLogger.m2342w(TAG, "70: Executor is empty: true");
        return true;
    }

    public static void close() {
        if (!sUseNewExecutor) {
            ThreadPoolExecutor threadPoolExecutor = executor;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                return;
            }
            try {
                executor.shutdownNow();
                MPaasLogger.m2337d(TAG, "Shutdown Successfully : " + executor);
                executor = null;
                return;
            } catch (Exception unused) {
                MPaasLogger.m2338e(TAG, "Shutdown executor failed");
                return;
            }
        }
        if (sRecognizeHandler != null) {
            sRecognizeHandlerThread.quitSafely();
        }
    }

    public static synchronized long getTid() {
        return sTid;
    }

    public static class StateRunnable implements Runnable {
        private Runnable mRunnable;

        public StateRunnable(Runnable runnable) {
            this.mRunnable = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ScanRecognizedExecutor.class) {
                boolean unused = ScanRecognizedExecutor.sHandlerEmpty = false;
            }
            Runnable runnable = this.mRunnable;
            if (runnable != null) {
                runnable.run();
            }
            synchronized (ScanRecognizedExecutor.class) {
                boolean unused2 = ScanRecognizedExecutor.sHandlerEmpty = true;
            }
        }
    }
}
