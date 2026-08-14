package com.p1580ut.mini;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class UTAppLaunch implements UTAppStatusCallbacks {
    private static final String IS_FIRST_TIME_LAUNCH = "_is_ft";
    private static final String IS_HOT_LAUNCH = "_is_hl";
    private static final String TAG = "UTAppLaunch";
    private static final String UT_DATABASE_NAME = "ut.db";
    private static boolean bCheckedFirstAppLaunch = false;
    private static boolean bEnable = true;
    private static boolean bFirstAppLaunch = false;
    private static UTAppLaunch mInstance;
    private boolean bFirstSend = true;
    private boolean bMainProcess = false;

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchBackground() {
    }

    private UTAppLaunch() {
    }

    public static UTAppLaunch getInstance() {
        if (mInstance == null) {
            synchronized (UTAppLaunch.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTAppLaunch();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public static void setEnable(boolean z) {
        bEnable = z;
    }

    public static void checkFirstLaunch(Context context) {
        if (!bEnable || bCheckedFirstAppLaunch) {
            return;
        }
        boolean z = true;
        bCheckedFirstAppLaunch = true;
        File databasePath = context.getDatabasePath(UT_DATABASE_NAME);
        if (databasePath != null && databasePath.exists()) {
            z = false;
        }
        bFirstAppLaunch = z;
    }

    private void sendLaunch(Context context) {
        if (!bEnable || context == null) {
            return;
        }
        if (this.bFirstSend) {
            this.bMainProcess = AppInfoUtil.isMainProcess(context);
            sendFirstLaunch(context);
            this.bFirstSend = false;
        } else if (this.bMainProcess) {
            sendHotLaunch();
        }
    }

    private void sendFirstLaunch(final Context context) {
        TaskExecutor.getInstance().submit(new Runnable() { // from class: com.ut.mini.UTAppLaunch.1
            @Override // java.lang.Runnable
            public void run() {
                if (context != null) {
                    HashMap map = new HashMap();
                    if (UTAppLaunch.bFirstAppLaunch) {
                        map.put(UTAppLaunch.IS_FIRST_TIME_LAUNCH, "1");
                    } else {
                        map.put(UTAppLaunch.IS_FIRST_TIME_LAUNCH, "0");
                    }
                    map.put(UTAppLaunch.IS_HOT_LAUNCH, "0");
                    UTAppLaunch.this.send(map);
                    Logger.m1865d(UTAppLaunch.TAG, "sendAppLaunch _is_ft", Boolean.valueOf(UTAppLaunch.bFirstAppLaunch));
                }
            }
        });
    }

    private void sendHotLaunch() {
        HashMap map = new HashMap();
        map.put(IS_HOT_LAUNCH, "1");
        send(map);
        Logger.m1865d(TAG, "sendHotLaunch _is_hl", 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void send(Map<String, String> map) {
        UTAnalytics.getInstance().getDefaultTracker().send(new UTAppLaunchHitBuilder("UT", 1023, "/tracking.init.rdy", null, null, map).build());
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
        sendLaunch(ClientVariables.getInstance().getContext());
    }
}
