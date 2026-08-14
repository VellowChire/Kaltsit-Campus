package com.p1580ut.mini.anti_cheat;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.p1580ut.mini.module.appstatus.UTAppStatusDelayCallbacks;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class AntiCheatTracker implements UTAppStatusDelayCallbacks {
    private static AntiCheatTracker instance;

    public void init(Application application) {
    }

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

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusDelayCallbacks
    public void onSwitchBackgroundDelay() {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
    }

    public static AntiCheatTracker getInstance() {
        if (instance == null) {
            synchronized (AntiCheatTracker.class) {
                try {
                    if (instance == null) {
                        instance = new AntiCheatTracker();
                    }
                } finally {
                }
            }
        }
        return instance;
    }
}
