package com.alibaba.appmonitor.delegate;

import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.appmonitor.event.EventRepo;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes2.dex */
public class CleanTask implements Runnable {
    public static CleanTask cleanTask = null;
    public static ScheduledFuture future = null;
    public static boolean init = false;

    public static void init() {
        if (init) {
            return;
        }
        Logger.m1865d("CleanTask", "init TimeoutEventManager");
        cleanTask = new CleanTask();
        future = TaskExecutor.getInstance().scheduleAtFixedRate(future, cleanTask, 300000L);
        init = true;
    }

    public static void destroy() {
        ScheduledFuture scheduledFuture = future;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            future.cancel(true);
        }
        init = false;
        cleanTask = null;
    }

    @Override // java.lang.Runnable
    public void run() {
        Logger.m1865d("CleanTask", "clean TimeoutEvent");
        EventRepo.getRepo().cleanExpiredEvent();
    }
}
