package com.taobao.login4android.qrcode.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.ali.user.mobile.log.TLogAdapter;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ThreadPool {
    private static final int COMMON_CORE_NUM = 4;
    private static final int CORE_POOL_SIZE = 3;
    private static final int KEEP_ALIVE_TIME = 60;
    private static final int MAX_POOL_SIZE = 5;
    private static final int QUEEN_COUNT = 30;
    private static final String TAG = "PassportWorker";
    private static volatile ThreadPool sInstance;
    private ExecutorService mExecutor;
    private Handler mHandler;
    private Runnable mSerialActive;
    private final ArrayDeque<Runnable> mSerialTasks = new ArrayDeque<>();
    private Handler mUiHandler;
    private HandlerThread mWorkThread;

    public static ThreadPool getInstance() {
        if (sInstance == null) {
            synchronized (ThreadPool.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ThreadPool();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private ThreadPool() {
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.mWorkThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mWorkThread.getLooper());
        this.mUiHandler = new Handler(Looper.getMainLooper());
    }

    private void initExecutor() {
        int i;
        int i2;
        if (this.mExecutor == null) {
            synchronized (ThreadPool.class) {
                try {
                    if (this.mExecutor == null) {
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        int i3 = (iAvailableProcessors * 2) - 1;
                        TLogAdapter.m1843d(TAG, "corePoolSize：" + iAvailableProcessors + "，maxPoolSize:" + i3);
                        if (iAvailableProcessors < 4) {
                            i = 3;
                            i2 = 5;
                        } else {
                            i = iAvailableProcessors;
                            i2 = i3;
                        }
                        this.mExecutor = new ThreadPoolExecutor(i, i2, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(30), new PassportThreadFactory(5), new ThreadPoolExecutor.DiscardOldestPolicy());
                    }
                } finally {
                }
            }
        }
    }

    public void post(Runnable runnable) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public void postDelayed(Runnable runnable, long j) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.postDelayed(runnable, j);
        }
    }

    public void remove(Runnable runnable) {
        Handler handler = this.mUiHandler;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void postOnUi(Runnable runnable) {
        Handler handler = this.mUiHandler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public void postDelayedOnUi(Runnable runnable, long j) {
        Handler handler = this.mUiHandler;
        if (handler != null) {
            handler.postDelayed(runnable, j);
        }
    }

    public void removeOnUi(Runnable runnable) {
        Handler handler = this.mUiHandler;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void scheduleNext() {
        Runnable runnablePoll = this.mSerialTasks.poll();
        this.mSerialActive = runnablePoll;
        if (runnablePoll != null) {
            executeParallel(runnablePoll);
        }
    }

    public synchronized void executeSerially(final Runnable runnable) {
        this.mSerialTasks.offer(new Runnable() { // from class: com.taobao.login4android.qrcode.util.ThreadPool.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } finally {
                    ThreadPool.this.scheduleNext();
                }
            }
        });
        if (this.mSerialActive == null) {
            scheduleNext();
        }
    }

    public Future<?> executeParallel(Runnable runnable) {
        initExecutor();
        return this.mExecutor.submit(runnable);
    }

    public void runAfterInit(final Runnable runnable) {
        if (runnable != null) {
            post(new Runnable() { // from class: com.taobao.login4android.qrcode.util.ThreadPool.2
                @Override // java.lang.Runnable
                public void run() {
                    ThreadPool.this.executeParallel(runnable);
                }
            });
        }
    }

    private void release() {
        this.mHandler = null;
        this.mUiHandler = null;
        this.mWorkThread.quit();
        this.mWorkThread = null;
        this.mExecutor.shutdown();
        this.mExecutor = null;
    }

    public static synchronized void shutdown() {
        if (sInstance != null) {
            sInstance.release();
            sInstance = null;
        }
    }

    public static class PassportThreadFactory implements ThreadFactory {
        public static AtomicInteger sInteger = new AtomicInteger();
        public int mPriority;

        public PassportThreadFactory(int i) {
            this.mPriority = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable, "Passport-" + sInteger.getAndIncrement());
            thread.setPriority(this.mPriority);
            return thread;
        }
    }
}
