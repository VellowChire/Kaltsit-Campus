package com.taobao.zcache.core;

import android.os.Looper;
import androidx.annotation.RestrictTo;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class Tasks {
    public static final ExecutorService tempTaskQueue = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 3, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.taobao.zcache.core.Tasks.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ZCache.TempTask_" + runnable.hashCode());
        }
    });

    public static void executeTemp(Runnable runnable) {
        tempTaskQueue.execute(runnable);
    }

    public static void executeGlobal(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            tempTaskQueue.execute(runnable);
        } else {
            runnable.run();
        }
    }
}
