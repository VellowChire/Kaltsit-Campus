package com.p1574uc.webview.base.task;

import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public abstract class ITaskExecutor {
    public abstract void execute(Runnable runnable);

    public abstract void schedule(Runnable runnable, long j);

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        private static volatile ITaskExecutor sInstance;

        public static void set(ITaskExecutor iTaskExecutor) {
            sInstance = iTaskExecutor;
        }

        public static ITaskExecutor get() {
            return sInstance;
        }
    }
}
