package com.taobao.monitor.common;

import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class ThreadUtils {
    public static IHandlerThreadMaker VacantHandlerThreadMaker;
    public static Executor executor;

    public static void setVacantHandlerThreadMaker(IHandlerThreadMaker iHandlerThreadMaker) {
        VacantHandlerThreadMaker = iHandlerThreadMaker;
    }

    public static void start(Runnable runnable) {
        if (executor == null) {
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            ThreadFactory threadFactory = new ThreadFactory() { // from class: com.taobao.monitor.common.ThreadUtils.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(@NonNull Runnable runnable2) {
                    return new Thread(runnable2, "APM-common-" + atomicInteger.getAndIncrement());
                }
            };
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 0L, timeUnit, new LinkedBlockingQueue(), threadFactory, new ThreadPoolExecutor.AbortPolicy());
            threadPoolExecutor.setKeepAliveTime(C3774b.f5560a, timeUnit);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            executor = threadPoolExecutor;
        }
        executor.execute(runnable);
    }

    public static HandlerThread createVacantHandlerThread(String str) {
        IHandlerThreadMaker iHandlerThreadMaker = VacantHandlerThreadMaker;
        if (iHandlerThreadMaker == null) {
            return new HandlerThread(str);
        }
        return iHandlerThreadMaker.make(str);
    }
}
