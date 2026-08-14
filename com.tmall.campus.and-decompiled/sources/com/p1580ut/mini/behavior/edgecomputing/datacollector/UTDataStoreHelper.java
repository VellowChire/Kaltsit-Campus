package com.p1580ut.mini.behavior.edgecomputing.datacollector;

import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.UtHandler2Executor;

/* JADX INFO: loaded from: classes8.dex */
class UTDataStoreHelper {
    private static final String TAG = "UTDataStoreHelper";
    private static UtHandler2Executor mHandler = new UtHandler2Executor();

    public static void postRunnable(final Runnable runnable) {
        mHandler.post(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UTDataStoreHelper.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } catch (Exception e) {
                    Logger.m1867e(UTDataStoreHelper.TAG, e, new Object[0]);
                }
            }
        });
    }
}
