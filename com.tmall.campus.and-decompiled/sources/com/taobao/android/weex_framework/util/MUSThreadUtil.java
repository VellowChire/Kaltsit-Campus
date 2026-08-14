package com.taobao.android.weex_framework.util;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSThreadUtil {
    private static final Handler sMainHandler = new Handler(Looper.getMainLooper());
    private static Looper sMainLooper;

    public static boolean isMainThread() {
        if (sMainLooper == null) {
            sMainLooper = Looper.getMainLooper();
        }
        return sMainLooper == Looper.myLooper();
    }

    public static void runInMainThread(Runnable runnable) {
        if (isMainThread()) {
            runnable.run();
        } else {
            sMainHandler.post(runnable);
        }
    }

    public static void postMainThread(Runnable runnable) {
        sMainHandler.post(runnable);
    }

    public static void postMainThreadDelay(Runnable runnable, int i) {
        sMainHandler.postDelayed(runnable, i);
    }

    public static void postAsyncThreadDelay(final Runnable runnable, int i) {
        sMainHandler.postDelayed(new RunnableEx() { // from class: com.taobao.android.weex_framework.util.MUSThreadUtil.1
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                MUSThreadUtil.postAsyncThread(runnable);
            }
        }, i);
    }

    public static void postAsyncThread(Runnable runnable) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(runnable);
    }
}
