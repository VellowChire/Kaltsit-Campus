package com.fluid.afm.handler;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes4.dex */
public interface BackgroundTaskHandler {
    ThreadPoolExecutor acquireNormalThreadPoolExecutor();

    void execute(Runnable runnable);
}
