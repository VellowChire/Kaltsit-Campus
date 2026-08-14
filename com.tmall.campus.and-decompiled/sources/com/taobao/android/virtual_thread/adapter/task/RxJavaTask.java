package com.taobao.android.virtual_thread.adapter.task;

import com.alibaba.android.split.status.FeatureStatusManager;
import com.alibaba.android.split.status.FeaturesStatusObserver;
import com.android.tools.bundleInfo.BundleInfoManager;
import com.taobao.android.virtual_thread.VirtualExecutors;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import io.reactivex.schedulers.RxSchedulersHooker;

/* JADX INFO: loaded from: classes6.dex */
public class RxJavaTask implements Task {
    private static final String FEATURE_NAME = "rxandroid";
    private static final String TAG = "RxJavaTask";
    private final VirtualThreadStrategy strategy;
    private final Switcher switcher;

    public RxJavaTask(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.switcher = switcher;
        this.strategy = virtualThreadStrategy;
    }

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        try {
            if (BundleInfoManager.instance().getDynamicFeatureInfo(FEATURE_NAME) != null) {
                FeatureStatusManager.getInstance().registerObserver(FEATURE_NAME, new FeaturesStatusObserver.FeatureStatusObserver() { // from class: com.taobao.android.virtual_thread.adapter.task.RxJavaTask.1
                    @Override // com.alibaba.android.split.status.FeaturesStatusObserver.FeatureStatusObserver
                    public void onFeatureStatusChange(int i) {
                        if (i == 3) {
                            RxJavaTask.this.doRxJavaAction();
                        }
                    }
                }, VirtualExecutors.newSingleVirtualThreadExecutor());
            } else {
                doRxJavaAction();
            }
        } catch (Throwable th) {
            Logger.printThrowable(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRxJavaAction() {
        try {
            if (this.switcher.value("useRxJavaVirtualThread", true)) {
                RxSchedulersHooker.commit();
                Logger.m78511i(TAG, "commit");
            } else {
                RxSchedulersHooker.rollback();
                Logger.m78509e(TAG, "rollback");
            }
        } catch (Throwable th) {
            Logger.printThrowable(th);
        }
    }
}
