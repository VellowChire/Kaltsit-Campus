package com.taobao.android.virtual_thread.adapter.task;

import com.taobao.android.virtual_thread.VThread;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class ThreadLocalTask implements Task {
    private static final String TAG = "ThreadLocalTask";
    private final VirtualThreadStrategy strategy;
    private final Switcher switcher;

    public ThreadLocalTask(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.switcher = switcher;
        this.strategy = virtualThreadStrategy;
    }

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        boolean zValue = this.switcher.value("useThreadLocal", this.strategy.virtualThreadDefaultValue());
        VThread.sSupportThreadLocal = zValue;
        Logger.m78509e(TAG, Boolean.valueOf(zValue));
    }
}
