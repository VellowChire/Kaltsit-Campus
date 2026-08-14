package com.p1580ut.mini.module.appstatus;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.alibaba.analytics.utils.Logger;
import com.p1580ut.mini.UTAnalytics;

/* JADX INFO: loaded from: classes8.dex */
public class UTAppBackgroundTimeoutDetector implements UTAppStatusCallbacks {
    private static final long TIMEOUT = 600000;
    private static UTAppBackgroundTimeoutDetector mInstance;
    private long mSwitchBackgroundTimestamp = 0;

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

    private UTAppBackgroundTimeoutDetector() {
    }

    public static UTAppBackgroundTimeoutDetector getInstance() {
        if (mInstance == null) {
            synchronized (UTAppBackgroundTimeoutDetector.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTAppBackgroundTimeoutDetector();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchBackground() {
        this.mSwitchBackgroundTimestamp = SystemClock.elapsedRealtime();
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
        if (0 != this.mSwitchBackgroundTimestamp && SystemClock.elapsedRealtime() - this.mSwitchBackgroundTimestamp > 600000) {
            Logger.m1865d("", "sessionTimeout");
            UTAnalytics.getInstance().sessionTimeout();
        }
        this.mSwitchBackgroundTimestamp = 0L;
    }
}
