package com.taobao.android.virtual_thread.adapter.task;

import com.airbnb.lottie.LottieTask;
import com.taobao.android.virtual_thread.VirtualExecutors;
import com.taobao.android.virtual_thread.VirtualThread;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public class VTLottieTask implements Task {
    private static final String TAG = "MonitorTask";
    private final VirtualThreadStrategy strategy;
    private final Switcher switcher;

    public VTLottieTask(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.switcher = switcher;
        this.strategy = virtualThreadStrategy;
    }

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        if (this.switcher.value("useLottieVirtualThread", this.strategy.virtualThreadDefaultValue())) {
            LottieTask.EXECUTOR = VirtualExecutors.newCachedVirtualThreadPool(new ThreadFactory() { // from class: com.taobao.android.virtual_thread.adapter.task.VTLottieTask$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return VTLottieTask.lambda$execute$0(runnable);
                }
            });
            Logger.m78509e(TAG, "succ");
        } else {
            Logger.m78509e(TAG, "failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$execute$0(Runnable runnable) {
        return new VirtualThread(runnable, "lottie");
    }
}
