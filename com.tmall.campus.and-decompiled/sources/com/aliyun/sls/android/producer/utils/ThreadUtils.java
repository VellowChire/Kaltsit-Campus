package com.aliyun.sls.android.producer.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadUtils {
    public static ExecutorService SINGLE_THREAD_EXECUTOR = Executors.newSingleThreadExecutor();

    public static void exec(Runnable runnable) {
        SINGLE_THREAD_EXECUTOR.execute(runnable);
    }
}
