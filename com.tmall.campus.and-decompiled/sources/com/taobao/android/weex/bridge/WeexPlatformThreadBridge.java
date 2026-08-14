package com.taobao.android.weex.bridge;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Keep;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex_framework.pool.thread.HandlerThreadEx;
import com.taobao.android.weex_framework.pool.thread.MUSWorkManager;
import com.taobao.android.weex_framework.util.CalledByNative;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.WeexTracing;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexPlatformThreadBridge implements Serializable {
    private static Handler sMainHandler = new Handler(Looper.getMainLooper());

    private static native void nativeCallJob(long j, long j2);

    public static void preloadClass() {
        ThreadWrapper.preloadClass();
    }

    public static abstract class CancelableRunnable implements Runnable {
        public volatile boolean cancel;

        private CancelableRunnable() {
            this.cancel = false;
        }
    }

    public static class ThreadWrapper {
        public final Handler handler;
        public final HandlerThreadEx thread;
        public volatile boolean finished = false;
        private final AtomicInteger mId = new AtomicInteger(0);
        private final ConcurrentHashMap<Integer, CancelableRunnable> mRepeatJob = new ConcurrentHashMap<>();

        public static void preloadClass() {
        }

        public ThreadWrapper(boolean z) {
            if (z) {
                this.thread = MUSWorkManager.getInstance().acquireGlobalSingleThread();
            } else {
                this.thread = MUSWorkManager.getInstance().acquireThread();
            }
            this.handler = new Handler(this.thread.getLooper());
        }

        public void release() {
            this.finished = true;
            MUSWorkManager.getInstance().releaseThread(this.thread);
        }

        public synchronized int getNextRepeatID(CancelableRunnable cancelableRunnable) {
            int nextId;
            try {
                nextId = getNextId();
                while (this.mRepeatJob.contains(Integer.valueOf(nextId))) {
                    nextId = getNextId();
                }
                this.mRepeatJob.put(Integer.valueOf(nextId), cancelableRunnable);
            } catch (Throwable th) {
                throw th;
            }
            return nextId;
        }

        public synchronized CancelableRunnable removeRepeatJob(int i) {
            return this.mRepeatJob.remove(Integer.valueOf(i));
        }

        private int getNextId() {
            int iIncrementAndGet = this.mId.incrementAndGet();
            return iIncrementAndGet == 0 ? this.mId.incrementAndGet() : iIncrementAndGet;
        }
    }

    @CalledByNative
    public static void postMainTaskDelay(final long j, final long j2, int i) {
        sMainHandler.postDelayed(new Runnable() { // from class: com.taobao.android.weex.bridge.WeexPlatformThreadBridge.1
            @Override // java.lang.Runnable
            public void run() {
                WeexTracing.releaseTraceBegin("WX_MAIN");
                try {
                    WeexPlatformThreadBridge.callJob(j, j2);
                } finally {
                    WeexTracing.releaseTraceEnd();
                }
            }
        }, i);
    }

    @CalledByNative
    public static void postAsyncTask(final long j, final long j2) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: com.taobao.android.weex.bridge.WeexPlatformThreadBridge.2
            @Override // java.lang.Runnable
            public void run() {
                WeexTracing.releaseTraceBegin("WX_ASYNC");
                try {
                    WeexPlatformThreadBridge.callJob(j, j2);
                } finally {
                    WeexTracing.releaseTraceEnd();
                }
            }
        });
    }

    @CalledByNative
    public static void postJSTaskDelay(Object obj, final long j, final long j2, int i) {
        ((ThreadWrapper) obj).handler.postDelayed(new Runnable() { // from class: com.taobao.android.weex.bridge.WeexPlatformThreadBridge.3
            @Override // java.lang.Runnable
            public void run() {
                WeexTracing.releaseTraceBegin("WX_JS");
                try {
                    WeexPlatformThreadBridge.callJob(j, j2);
                } finally {
                    WeexTracing.releaseTraceEnd();
                }
            }
        }, i);
    }

    @CalledByNative
    public static int postJSTaskRepeat(Object obj, final long j, final long j2, final int i) {
        final ThreadWrapper threadWrapper = (ThreadWrapper) obj;
        CancelableRunnable cancelableRunnable = new CancelableRunnable() { // from class: com.taobao.android.weex.bridge.WeexPlatformThreadBridge.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (threadWrapper.finished || this.cancel) {
                    return;
                }
                threadWrapper.handler.postDelayed(this, i);
                WeexTracing.releaseTraceBegin("WX_JS");
                try {
                    WeexPlatformThreadBridge.callJob(j, j2);
                } finally {
                    WeexTracing.releaseTraceEnd();
                }
            }
        };
        int nextRepeatID = threadWrapper.getNextRepeatID(cancelableRunnable);
        threadWrapper.handler.postDelayed(cancelableRunnable, i);
        return nextRepeatID;
    }

    @CalledByNative
    public static boolean cancelJSTask(Object obj, int i) {
        ThreadWrapper threadWrapper = (ThreadWrapper) obj;
        CancelableRunnable cancelableRunnableRemoveRepeatJob = threadWrapper.removeRepeatJob(i);
        if (cancelableRunnableRemoveRepeatJob == null) {
            return false;
        }
        cancelableRunnableRemoveRepeatJob.cancel = true;
        threadWrapper.handler.removeCallbacks(cancelableRunnableRemoveRepeatJob);
        return true;
    }

    @CalledByNative
    public static Object ensureJSThread(WeexInstanceImpl weexInstanceImpl) {
        ThreadWrapper threadWrapper = new ThreadWrapper(weexInstanceImpl.getInstanceConfig().isUseGlobalSingleJSThread());
        weexInstanceImpl.bindJSThread(threadWrapper.handler);
        return threadWrapper;
    }

    @CalledByNative
    public static void releaseJSThread(Object obj, WeexInstanceImpl weexInstanceImpl) {
        ThreadWrapper threadWrapper = (ThreadWrapper) obj;
        threadWrapper.release();
        threadWrapper.finished = true;
    }

    public static void callJob(long j, long j2) {
        try {
            nativeCallJob(j, j2);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }
}
