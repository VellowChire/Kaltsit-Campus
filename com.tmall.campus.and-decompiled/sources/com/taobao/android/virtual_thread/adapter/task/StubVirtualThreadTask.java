package com.taobao.android.virtual_thread.adapter.task;

import com.taobao.android.tcrash.TCrashSDK;
import com.taobao.android.virtual_thread.adapter.monitor.MonitorThreadPoolFactory;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.threadoom.ThreadOomListener;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.face.StubThreadPoolFactory;
import com.taobao.android.virtual_thread.face.StubVirtualThreadManager;
import com.taobao.android.virtual_thread.logger.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class StubVirtualThreadTask implements Task {
    private static final String TAG = "StubVirtualThreadTask";
    private final VirtualThreadStrategy strategy;
    private final Switcher switcher;

    public StubVirtualThreadTask(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.switcher = switcher;
        this.strategy = virtualThreadStrategy;
    }

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        if (this.switcher.value("useVirtualThread", this.strategy.virtualThreadDefaultValue())) {
            boolean zValue = this.switcher.value("useMonitorVirtualThread", this.strategy.virtualThreadDefaultValue());
            StubVirtualThreadManager.initVirtualThread(zValue ? new MonitorThreadPoolFactory() : new StubThreadPoolFactory());
            if (zValue) {
                TCrashSDK.instance().addJvmUncaughtCrashListener(new ThreadOomListener());
            }
            Logger.m78511i(TAG, "succ");
            return;
        }
        Logger.m78509e(TAG, "failed", Boolean.valueOf(this.switcher.value("useVirtualThread", this.strategy.virtualThreadDefaultValue())), Boolean.valueOf(this.strategy.virtualThreadDefaultValue()));
    }
}
