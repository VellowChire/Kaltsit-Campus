package com.taobao.android.virtual_thread.adapter.task;

import com.anythink.core.p215e.C5271j;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.network.grs.CallableC12576c;
import com.taobao.android.boutique.reflection.ObjectInvoker;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class OptHuaweiTask implements Task {
    private static final String TAG = "OptHuaweiTask";
    private final VirtualThreadStrategy mStrategy;
    private final Switcher mSwitcher;

    public OptHuaweiTask(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.mSwitcher = switcher;
        this.mStrategy = virtualThreadStrategy;
    }

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        if (this.mSwitcher.value("OptHwThread", this.mStrategy.virtualThreadDefaultValue())) {
            try {
                ExecutorService executorService = (ExecutorService) ObjectInvoker.wrap(CallableC12576c.class).get(C5271j.f18472a).toObject();
                if (executorService instanceof ThreadPoolExecutor) {
                    makeShortTimeoutOnExecutorService((ThreadPoolExecutor) executorService);
                }
                ExecutorService reportExecutor = HianalyticsHelper.getInstance().getReportExecutor();
                if (reportExecutor instanceof ThreadPoolExecutor) {
                    makeShortTimeoutOnExecutorService((ThreadPoolExecutor) reportExecutor);
                }
                Logger.m78509e(TAG, "succ");
            } catch (Throwable th) {
                Logger.printThrowable(th);
                Logger.m78509e(TAG, "exception");
            }
        }
    }

    private void makeShortTimeoutOnExecutorService(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor.allowsCoreThreadTimeOut()) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (threadPoolExecutor.getKeepAliveTime(timeUnit) > 1) {
                threadPoolExecutor.setKeepAliveTime(1L, timeUnit);
            }
        }
    }
}
