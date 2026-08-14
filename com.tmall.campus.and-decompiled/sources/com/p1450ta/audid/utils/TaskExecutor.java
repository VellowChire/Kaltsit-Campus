package com.p1450ta.audid.utils;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes6.dex */
public class TaskExecutor {
    public static TaskExecutor instance;
    public static Handler2Executor mHandler2Executor;

    public static synchronized TaskExecutor getInstance() {
        try {
            if (instance == null) {
                mHandler2Executor = new Handler2Executor();
                instance = new TaskExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public final ScheduledFuture schedule(ScheduledFuture scheduledFuture, Runnable runnable, long j) {
        if (scheduledFuture != null) {
            try {
                if (!scheduledFuture.isDone()) {
                    scheduledFuture.cancel(true);
                }
            } catch (Exception unused) {
                return scheduledFuture;
            }
        }
        return mHandler2Executor.postDelayed(runnable, j);
    }
}
