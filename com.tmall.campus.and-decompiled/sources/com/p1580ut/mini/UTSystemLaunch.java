package com.p1580ut.mini;

import android.content.Context;
import android.os.SystemClock;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.TaskExecutor;
import com.p1580ut.mini.UTHitBuilders;

/* JADX INFO: loaded from: classes8.dex */
class UTSystemLaunch {
    private static volatile boolean bSend = false;

    public static void sendBootTime(final Context context) {
        synchronized (UTSystemLaunch.class) {
            try {
                if (bSend) {
                    return;
                }
                bSend = true;
                TaskExecutor.getInstance().submit(new Runnable() { // from class: com.ut.mini.UTSystemLaunch.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Context context2 = context;
                        if (context2 == null || !AppInfoUtil.isMainProcess(context2)) {
                            return;
                        }
                        UTSystemLaunch.send();
                        try {
                            Thread.sleep(500L);
                            AnalyticsMgr.dispatchSaveCacheDataToLocal();
                            Thread.sleep(500L);
                            AnalyticsMgr.dispatchLocalHits();
                        } catch (Exception unused) {
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void send() {
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder("BootTime");
        uTCustomHitBuilder.setProperty("bootTime", "" + jCurrentTimeMillis);
        UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
    }
}
