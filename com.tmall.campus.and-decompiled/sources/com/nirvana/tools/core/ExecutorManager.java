package com.nirvana.tools.core;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class ExecutorManager {
    private static final int CORE_POOL_SIZE = 4;
    private static final int MAX_POOL_SIZE = 4;
    private static final String TAG = "NIRVANA_EXECUTOR";
    private static volatile ExecutorManager mInstance;
    private Handler mMainHandler;
    private HashMap<String, Worker> mWorkerQueue = new HashMap<>();
    private ScheduledThreadPoolExecutor threadExecutor;

    public static abstract class SafeRunnable implements Runnable {
        public void onException(Throwable th) {
        }

        public void onFinal() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                safeRun();
            } catch (Throwable th) {
                try {
                    onException(th);
                } finally {
                    onFinal();
                }
            }
        }

        public abstract void safeRun();
    }

    public ExecutorManager() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(4, new ThreadFactory() { // from class: com.nirvana.tools.core.ExecutorManager.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@NonNull Runnable runnable) {
                return new Thread(runnable, "nirvana_base_executor_queue_" + System.currentTimeMillis());
            }
        }, new ThreadPoolExecutor.CallerRunsPolicy());
        this.threadExecutor = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(2L, TimeUnit.SECONDS);
        this.threadExecutor.setMaximumPoolSize(4);
        this.threadExecutor.allowCoreThreadTimeOut(true);
        this.mMainHandler = new Handler(Looper.getMainLooper());
    }

    public static String getErrorInfoFromException(Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            String string = stringWriter.toString();
            stringWriter.close();
            printWriter.close();
            return string;
        } catch (Exception unused) {
            return "ErrorInfoFromException";
        }
    }

    public static ExecutorManager getInstance() {
        if (mInstance == null) {
            synchronized (ThreadPoolExecutor.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new ExecutorManager();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void finalize() throws Throwable {
        super.finalize();
        release();
    }

    public Worker getWorker(String str) {
        Worker worker;
        synchronized (this.mWorkerQueue) {
            worker = this.mWorkerQueue.get(str);
        }
        return worker;
    }

    public void postMain(Runnable runnable) {
        this.mMainHandler.post(runnable);
    }

    public void postMain(Runnable runnable, long j) {
        this.mMainHandler.postDelayed(runnable, j);
    }

    public void quitWorker(Worker worker) {
        if (worker != null) {
            quitWorker(worker.getWorkerId());
        }
    }

    public void quitWorker(String str) {
        synchronized (this.mWorkerQueue) {
            try {
                Worker workerRemove = this.mWorkerQueue.remove(str);
                if (workerRemove != null) {
                    workerRemove.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Worker registerWorker(String str) {
        synchronized (this.mWorkerQueue) {
            try {
                if (this.mWorkerQueue.containsKey(str)) {
                    return getWorker(str);
                }
                Worker worker = new Worker(str);
                this.mWorkerQueue.put(str, worker);
                return worker;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void release() {
        if (mInstance != null) {
            synchronized (ThreadPoolExecutor.class) {
                try {
                    if (mInstance != null) {
                        mInstance.threadExecutor.shutdown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void removeFromMain(Runnable runnable) {
        this.mMainHandler.removeCallbacks(runnable);
    }

    public void removeFromThread(Runnable runnable) {
        this.threadExecutor.remove(runnable);
    }

    public RunnableScheduledFuture<?> scheduleFuture(Runnable runnable) {
        return scheduleFutureDelay(runnable, 0L);
    }

    public RunnableScheduledFuture<?> scheduleFutureDelay(Runnable runnable, long j) {
        if (j < 0) {
            j = 0;
        }
        return (RunnableScheduledFuture) this.threadExecutor.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
