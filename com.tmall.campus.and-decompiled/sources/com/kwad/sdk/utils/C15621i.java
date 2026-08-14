package com.kwad.sdk.utils;

import com.kwad.sdk.core.threads.GlobalThreadPools;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.sdk.utils.i */
/* JADX INFO: loaded from: classes5.dex */
public class C15621i {
    private static volatile ExecutorService bot;
    private static volatile ScheduledExecutorService bou;

    public static void execute(Runnable runnable) {
        if (bot == null) {
            synchronized (C15621i.class) {
                try {
                    if (bot == null) {
                        bot = GlobalThreadPools.m69226Oi();
                    }
                } finally {
                }
            }
        }
        if (bot == null || bot.isShutdown() || bot.isTerminated()) {
            return;
        }
        bot.execute(runnable);
    }

    public static void schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        if (bou == null) {
            synchronized (C15621i.class) {
                try {
                    if (bou == null) {
                        bou = GlobalThreadPools.m69227Oj();
                    }
                } finally {
                }
            }
        }
        bou.schedule(runnable, j, timeUnit);
    }
}
