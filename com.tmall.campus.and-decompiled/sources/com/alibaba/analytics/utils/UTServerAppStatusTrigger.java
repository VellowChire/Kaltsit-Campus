package com.alibaba.analytics.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class UTServerAppStatusTrigger {
    public static List<UTServerAppStatusChangeCallback> callbacks = Collections.synchronizedList(new ArrayList());
    public static boolean mIsAppOnForeground = true;

    public interface UTServerAppStatusChangeCallback {
        void onBackground();

        void onForeground();
    }

    public static void registerCallback(UTServerAppStatusChangeCallback uTServerAppStatusChangeCallback) {
        if (callbacks.contains(uTServerAppStatusChangeCallback)) {
            return;
        }
        callbacks.add(uTServerAppStatusChangeCallback);
    }

    public static void onBackground() {
        postAppStatus(false);
    }

    public static void onForeground() {
        postAppStatus(true);
    }

    public static void postAppStatus(boolean z) {
        Logger.m1865d("UTServerAppStatusTrigger", "postAppStatus mIsAppOnForeground", Boolean.valueOf(mIsAppOnForeground), "isAppOnForeground", Boolean.valueOf(z));
        mIsAppOnForeground = z;
        for (int i = 0; i < callbacks.size(); i++) {
            if (z) {
                callbacks.get(i).onForeground();
            } else {
                callbacks.get(i).onBackground();
            }
        }
    }
}
