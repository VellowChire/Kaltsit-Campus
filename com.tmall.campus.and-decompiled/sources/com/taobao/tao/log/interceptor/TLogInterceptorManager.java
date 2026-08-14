package com.taobao.tao.log.interceptor;

import android.content.Context;
import android.os.Process;
import android.preference.PreferenceManager;
import android.util.Log;
import com.taobao.opentracing.api.Span;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogConstant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class TLogInterceptorManager {
    private static final String TAG = "TLogInterceptorManager";
    private static final long pid = Process.myPid();
    private static List<ITLogWriteCallback> writeCallbacks = null;
    private static List<ISpanLogCallback> spanLogCallbacks = null;
    private static ThreadPoolExecutor interceptorExecutor = null;

    public static synchronized void addWriteCallback(Context context, ITLogWriteCallback callback) {
        if (!isInterceptorEnable(context)) {
            Log.d(TAG, "Log Interceptor is disable");
            return;
        }
        if (callback != null) {
            if (writeCallbacks == null) {
                writeCallbacks = new CopyOnWriteArrayList();
                initExecutor();
            }
            writeCallbacks.add(callback);
            Log.d(TAG, "add log write callback");
        }
    }

    public static synchronized void removeWriteCallback(ITLogWriteCallback callback) {
        if (callback != null) {
            List<ITLogWriteCallback> list = writeCallbacks;
            if (list != null) {
                list.remove(callback);
                if (writeCallbacks.isEmpty()) {
                    writeCallbacks = null;
                    destroyExecutor();
                    Log.d(TAG, "remove log write callback");
                }
            }
        }
    }

    public static synchronized void addSpanCallback(Context context, ISpanLogCallback callback) {
        if (!isInterceptorEnable(context)) {
            Log.d(TAG, "Log Interceptor is disable");
            return;
        }
        if (callback != null) {
            if (spanLogCallbacks == null) {
                spanLogCallbacks = new CopyOnWriteArrayList();
                initExecutor();
            }
            spanLogCallbacks.add(callback);
            Log.d(TAG, "add span log callback");
        }
    }

    public static synchronized void removeTraceCallback(ISpanLogCallback callback) {
        if (callback != null) {
            List<ISpanLogCallback> list = spanLogCallbacks;
            if (list != null) {
                list.remove(callback);
                if (spanLogCallbacks.isEmpty()) {
                    spanLogCallbacks = null;
                    destroyExecutor();
                    Log.d(TAG, "remove span log callback");
                }
            }
        }
    }

    public static void onWriteRawLog(LogLevel logLevel, LogCategory category, String module, String tag, String content) {
        onWriteRawLog(-1L, -1L, logLevel, category, module, tag, content);
    }

    public static void onWriteRawLog(long tid, long ts, final LogLevel logLevel, final LogCategory category, final String module, final String tag, final String content) {
        final long jMyTid;
        try {
            List<ITLogWriteCallback> list = writeCallbacks;
            if (list == null) {
                return;
            }
            for (final ITLogWriteCallback iTLogWriteCallback : list) {
                if (iTLogWriteCallback != null) {
                    if (tid == -1) {
                        try {
                            jMyTid = Process.myTid();
                        } catch (Exception e) {
                            Log.e(TAG, "notify callback exception", e);
                        }
                    } else {
                        jMyTid = tid;
                    }
                    final long jCurrentTimeMillis = ts == -1 ? System.currentTimeMillis() : ts;
                    interceptorExecutor.execute(new Runnable() { // from class: com.taobao.tao.log.interceptor.TLogInterceptorManager$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLogInterceptorManager.lambda$onWriteRawLog$0(iTLogWriteCallback, jCurrentTimeMillis, jMyTid, logLevel, category, module, tag, content);
                        }
                    });
                }
            }
        } catch (Exception e2) {
            Log.e(TAG, "onWriteRawLog` exception", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onWriteRawLog$0(ITLogWriteCallback iTLogWriteCallback, long j, long j2, LogLevel logLevel, LogCategory logCategory, String str, String str2, String str3) {
        try {
            iTLogWriteCallback.onLogWrite(j, pid, j2, logLevel, logCategory, str, str2, str3);
        } catch (Exception e) {
            Log.e(TAG, "interceptLogWrite exception", e);
        }
    }

    public static void onWriteTraceLog(LogLevel level, String module, String tag, String cntID, String refID, String sceneID, long eventTime, String eventName, String eventCode, String codeMsg, int eventType, String bizCode, String ext) {
        onWriteRawLog(-1L, -1L, level, LogCategory.TraceEventLog, tag, module, eventName + TLogConstant.CONTENT_FIELD_SEPARATOR + eventType + TLogConstant.CONTENT_FIELD_SEPARATOR + ext + TLogConstant.CONTENT_FIELD_SEPARATOR + eventCode + TLogConstant.CONTENT_FIELD_SEPARATOR + codeMsg + TLogConstant.CONTENT_FIELD_SEPARATOR + eventTime + TLogConstant.CONTENT_FIELD_SEPARATOR + bizCode + TLogConstant.CONTENT_FIELD_SEPARATOR + cntID + TLogConstant.CONTENT_FIELD_SEPARATOR + refID + TLogConstant.CONTENT_FIELD_SEPARATOR);
    }

    public static void onWriteSpanFinish(final Span span) {
        List<ISpanLogCallback> list = spanLogCallbacks;
        if (list == null) {
            return;
        }
        for (final ISpanLogCallback iSpanLogCallback : list) {
            if (iSpanLogCallback != null) {
                interceptorExecutor.execute(new Runnable() { // from class: com.taobao.tao.log.interceptor.TLogInterceptorManager$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLogInterceptorManager.lambda$onWriteSpanFinish$1(iSpanLogCallback, span);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onWriteSpanFinish$1(ISpanLogCallback iSpanLogCallback, Span span) {
        try {
            iSpanLogCallback.onSpanFinish(span);
        } catch (Exception e) {
            Log.e(TAG, "interceptSpanLog exception", e);
        }
    }

    private static void initExecutor() {
        try {
            ThreadPoolExecutor threadPoolExecutor = interceptorExecutor;
            if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
                return;
            }
            Log.d(TAG, "init interceptor executor");
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.taobao.tao.log.interceptor.TLogInterceptorManager$$ExternalSyntheticLambda1
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return TLogInterceptorManager.lambda$initExecutor$2(runnable);
                }
            });
            interceptorExecutor = threadPoolExecutor2;
            threadPoolExecutor2.allowCoreThreadTimeOut(true);
        } catch (Exception e) {
            Log.e(TAG, "initExecutor exception", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$initExecutor$2(Runnable runnable) {
        Thread thread = new Thread(runnable, "tlog-interceptor");
        thread.setPriority(1);
        return thread;
    }

    private static void destroyExecutor() {
        try {
            ThreadPoolExecutor threadPoolExecutor = interceptorExecutor;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                return;
            }
            interceptorExecutor.shutdown();
            Log.d(TAG, "destroy interceptor executor");
        } catch (Exception e) {
            Log.e(TAG, "destroyExecutor exception", e);
        }
    }

    private static boolean isInterceptorEnable(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(TLogConstant.TLOG_INTERCEPT_ENABLE, TLogConfig.isInterceptEnable());
    }
}
