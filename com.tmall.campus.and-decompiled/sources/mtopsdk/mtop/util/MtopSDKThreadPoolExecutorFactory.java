package mtopsdk.mtop.util;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.RemoteConfig;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.global.SwitchConfig;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: loaded from: classes8.dex */
public class MtopSDKThreadPoolExecutorFactory {
    private static final int CALLBACK_CORE_POOL_SIZE = 2;
    private static final int CALLBACK_KEEP_ALIVE_TIME = 10;
    private static final int DEFAULT_CORE_POOL_SIZE = 3;
    private static final int KEEP_ALIVE_TIME = 120;
    private static final int QUEENSIZE = 128;
    private static final int REQUEST_CORE_POOL_SIZE = 4;
    private static final int STREAM_REQUEST_CORE_POOL_SIZE = 2;
    private static final String TAG = "mtopsdk.MtopSDKThreadPoolExecutorFactory";
    private static volatile ThreadPoolExecutor callbackExecutors = null;
    private static volatile ExecutorService[] callbackOldExecutors = null;
    private static int priority = 10;
    private static volatile ThreadPoolExecutor requestExecutor;
    private static int sKeepLiveTime;
    private static volatile ThreadPoolExecutor ssrCallbackExecutors;
    private static volatile ScheduledThreadPoolExecutor ssrTimeoutCallbackExecutors;
    private static volatile ThreadPoolExecutor streamCallbackExecutors;
    private static volatile ThreadPoolExecutor streamParseExecutors;
    private static volatile ThreadPoolExecutor[] streamRequestExecutor;
    private static volatile ThreadPoolExecutor threadPoolExecutor;

    public static class MtopSDKThreadFactory implements ThreadFactory {
        private final AtomicInteger mCount;
        int priority;
        private String type;

        public MtopSDKThreadFactory(int i) {
            this.priority = 10;
            this.mCount = new AtomicInteger();
            this.type = "";
            this.priority = i;
        }

        public MtopSDKThreadFactory(int i, String str) {
            this.priority = 10;
            this.mCount = new AtomicInteger();
            this.priority = i;
            this.type = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("MTOPSDK ");
            if (StringUtils.isNotBlank(this.type)) {
                sb.append(this.type);
                sb.append(TextNode.PADDING_TEXT);
            } else {
                sb.append("DefaultPool ");
            }
            sb.append("Thread:");
            sb.append(this.mCount.getAndIncrement());
            return new Thread(runnable, sb.toString()) { // from class: mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory.MtopSDKThreadFactory.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        Process.setThreadPriority(MtopSDKThreadFactory.this.priority);
                    } catch (Throwable th) {
                        TBSdkLog.m86610e(MtopSDKThreadPoolExecutorFactory.TAG, "[run]Thread set thread priority error ---" + th.toString());
                    }
                    try {
                        super.run();
                    } catch (Throwable th2) {
                        TBSdkLog.m86610e(MtopSDKThreadPoolExecutorFactory.TAG, "[run]Thread run error ---" + th2.toString());
                    }
                }
            };
        }
    }

    public static ThreadPoolExecutor getDefaultThreadPoolExecutor() {
        if (threadPoolExecutor == null) {
            synchronized (MtopSDKThreadPoolExecutorFactory.class) {
                try {
                    if (threadPoolExecutor == null) {
                        threadPoolExecutor = createExecutor(3, 3, getKeepAliveTime(), 128, new MtopSDKThreadFactory(priority));
                        TBSdkLog.m86610e(TAG, "[getDefaultThreadPoolExecutor] keepLiveTime = " + sKeepLiveTime);
                    }
                } finally {
                }
            }
        }
        return threadPoolExecutor;
    }

    public static ThreadPoolExecutor[] getStreamRequestThreadPoolExecutor() {
        if (streamRequestExecutor == null) {
            synchronized (MtopSDKThreadPoolExecutorFactory.class) {
                try {
                    if (streamRequestExecutor == null) {
                        streamRequestExecutor = new ThreadPoolExecutor[2];
                        for (int i = 0; i < 2; i++) {
                            streamRequestExecutor[i] = createExecutor(1, 1, getKeepAliveTime(), 0, new MtopSDKThreadFactory(priority, "StreamRequestPool"));
                        }
                    }
                } finally {
                }
            }
        }
        return streamRequestExecutor;
    }

    public static ExecutorService getStreamCallbackExecutorService() {
        if (streamCallbackExecutors == null) {
            synchronized (MtopSDKThreadPoolExecutorFactory.class) {
                try {
                    if (streamCallbackExecutors == null) {
                        streamCallbackExecutors = createExecutor(1, 1, getKeepAliveTime(), 0, new MtopSDKThreadFactory(priority, "StreamCallbackPool"));
                    }
                } finally {
                }
            }
        }
        return streamCallbackExecutors;
    }

    public static ThreadPoolExecutor getRequestThreadPoolExecutor() {
        if (requestExecutor == null) {
            synchronized (MtopSDKThreadPoolExecutorFactory.class) {
                try {
                    if (requestExecutor == null) {
                        requestExecutor = createExecutor(4, 4, getKeepAliveTime(), 0, new MtopSDKThreadFactory(priority, "RequestPool"));
                        TBSdkLog.m86610e(TAG, "[getRequestThreadPoolExecutor] keepLiveTime = " + sKeepLiveTime);
                    }
                } finally {
                }
            }
        }
        return requestExecutor;
    }

    public static ThreadPoolExecutor getStreamParseThreadPoolExecutor() {
        if (streamParseExecutors == null) {
            synchronized (MtopSDKThreadPoolExecutorFactory.class) {
                try {
                    if (streamParseExecutors == null) {
                        streamParseExecutors = createExecutor(2, 6, getKeepAliveTime(), 0, new MtopSDKThreadFactory(priority, "StreamParserPool"));
                        TBSdkLog.m86610e(TAG, "[getStreamParseThreadPoolExecutor] keepLiveTime = " + sKeepLiveTime);
                    }
                } finally {
                }
            }
        }
        return streamParseExecutors;
    }

    public static ExecutorService[] getCallbackExecutorServices() {
        if (RemoteConfig.getInstance().enableNewExecutor) {
            if (callbackExecutors == null) {
                synchronized (MtopSDKThreadPoolExecutorFactory.class) {
                    try {
                        if (callbackExecutors == null) {
                            callbackExecutors = createExecutor(2, 2, getKeepAliveTime(), 0, new MtopSDKThreadFactory(priority, "CallbackPool"));
                        }
                    } finally {
                    }
                }
            }
            return new ExecutorService[]{callbackExecutors};
        }
        if (callbackOldExecutors == null) {
            synchronized (MtopSDKThreadPoolExecutorFactory.class) {
                try {
                    if (callbackOldExecutors == null) {
                        ExecutorService[] executorServiceArr = new ExecutorService[2];
                        for (int i = 0; i < 2; i++) {
                            executorServiceArr[i] = createExecutor(1, 1, getKeepAliveTime(), 0, new MtopSDKThreadFactory(priority, "CallbackPool" + i));
                            TBSdkLog.m86610e(TAG, "[getCallbackExecutorServices] keepLiveTime = " + sKeepLiveTime);
                        }
                        callbackOldExecutors = executorServiceArr;
                    }
                } finally {
                }
            }
        }
        return callbackOldExecutors;
    }

    public static ExecutorService getSsrCallbackExecutorService() {
        if (ssrCallbackExecutors == null) {
            synchronized (MtopSDKThreadPoolExecutorFactory.class) {
                try {
                    if (ssrCallbackExecutors == null) {
                        ssrCallbackExecutors = createExecutor(1, 1, getKeepAliveTime(), 0, new MtopSDKThreadFactory(priority, "SsrCallbackPool"));
                    }
                } finally {
                }
            }
        }
        return ssrCallbackExecutors;
    }

    public static ScheduledThreadPoolExecutor getSsrScheduledExecutorService() {
        if (ssrTimeoutCallbackExecutors == null) {
            synchronized (MtopSDKThreadPoolExecutorFactory.class) {
                try {
                    if (ssrTimeoutCallbackExecutors == null) {
                        ssrTimeoutCallbackExecutors = new ScheduledThreadPoolExecutor(1, new MtopSDKThreadFactory(priority, "SsrTimeoutCallbackPool"));
                        ssrTimeoutCallbackExecutors.setKeepAliveTime(10L, TimeUnit.MILLISECONDS);
                        ssrTimeoutCallbackExecutors.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return ssrTimeoutCallbackExecutors;
    }

    public static void setDefaultThreadPoolExecutor(ThreadPoolExecutor threadPoolExecutor2) {
        if (threadPoolExecutor2 != null) {
            threadPoolExecutor = threadPoolExecutor2;
        }
    }

    public static void setCallbackExecutorServices(ExecutorService[] executorServiceArr) {
        if (executorServiceArr == null || executorServiceArr.length <= 0) {
            return;
        }
        if (RemoteConfig.getInstance().enableNewExecutor) {
            callbackExecutors = (ThreadPoolExecutor) executorServiceArr[0];
        } else {
            callbackOldExecutors = executorServiceArr;
        }
    }

    public static void setRequestThreadPoolExecutor(ThreadPoolExecutor threadPoolExecutor2) {
        if (threadPoolExecutor2 != null) {
            requestExecutor = threadPoolExecutor2;
        }
    }

    public static Future<?> submit(Runnable runnable) {
        try {
            return getDefaultThreadPoolExecutor().submit(runnable);
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[submit]submit runnable to Mtop Default ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static Future<?> submitCallbackTask(int i, Runnable runnable) {
        Future<?> futureSubmit;
        try {
            if (RemoteConfig.getInstance().enableNewExecutor) {
                futureSubmit = getCallbackExecutorServices()[0].submit(runnable);
            } else {
                ExecutorService[] callbackExecutorServices = getCallbackExecutorServices();
                futureSubmit = callbackExecutorServices[Math.abs(i % callbackExecutorServices.length)].submit(runnable);
            }
            return futureSubmit;
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[submitCallbackTask]submit runnable to Mtop Callback ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static Future<?> submitStreamCallbackTask(int i, Runnable runnable) {
        try {
            return getStreamCallbackExecutorService().submit(runnable);
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[submitCallbackTask]submit runnable to Mtop Callback ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static Future<?> submitSsrCallbackTask(int i, Runnable runnable) {
        try {
            return getSsrCallbackExecutorService().submit(runnable);
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[submitSsrCallbackTask]submit runnable to SSR Callback ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static Future<?> submitRequestTask(Runnable runnable) {
        try {
            return getRequestThreadPoolExecutor().submit(runnable);
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[submitRequestTask]submit runnable to Mtop Request ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static Future<?> submitStreamParseTask(Runnable runnable) {
        try {
            return getStreamParseThreadPoolExecutor().submit(runnable);
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[submitStreamParseTask]submit runnable to Mtop StreamParse ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static Future<?> submitStreamRequestTask(int i, Runnable runnable) {
        try {
            ThreadPoolExecutor[] streamRequestThreadPoolExecutor = getStreamRequestThreadPoolExecutor();
            return streamRequestThreadPoolExecutor[Math.abs(i % streamRequestThreadPoolExecutor.length)].submit(runnable);
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[submitStreamRequestTask]submit runnable to Mtop Request ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static ThreadPoolExecutor createExecutor(int i, int i2, int i3, int i4, ThreadFactory threadFactory) {
        LinkedBlockingQueue linkedBlockingQueue;
        if (i4 > 0) {
            linkedBlockingQueue = new LinkedBlockingQueue(i4);
        } else {
            linkedBlockingQueue = new LinkedBlockingQueue();
        }
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(i, i2, i3, TimeUnit.SECONDS, linkedBlockingQueue, threadFactory);
        if (i3 > 0) {
            threadPoolExecutor2.allowCoreThreadTimeOut(true);
        }
        return threadPoolExecutor2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int getKeepAliveTime() {
        if (sKeepLiveTime == 0) {
            if (!SwitchConfig.getInstance().isOptThreadAliveTime()) {
                String str = Build.BRAND;
                if (TextUtils.equals(str, "HUAWEI") || TextUtils.equals(str, RomHelper.MANUFACTURER_HONOR)) {
                    sKeepLiveTime = 5;
                } else {
                    sKeepLiveTime = 120;
                }
            }
        }
        return sKeepLiveTime;
    }
}
