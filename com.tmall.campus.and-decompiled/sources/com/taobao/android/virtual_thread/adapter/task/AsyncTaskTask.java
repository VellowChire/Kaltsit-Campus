package com.taobao.android.virtual_thread.adapter.task;

import com.taobao.android.virtual_thread.adapter.asynctask.AsyncTaskHooker;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class AsyncTaskTask implements Task {
    private static final String TAG = "AsyncTaskTask";
    private final VirtualThreadStrategy strategy;
    private final Switcher switcher;

    public AsyncTaskTask(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.switcher = switcher;
        this.strategy = virtualThreadStrategy;
    }

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        if (this.switcher.value("useVtAsyncTaskThread", false)) {
            AsyncTaskHooker.hook();
            Logger.m78511i(TAG, "succ");
        } else {
            Logger.m78509e(TAG, "failed");
        }
    }
}
