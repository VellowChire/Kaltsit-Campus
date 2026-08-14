package com.huawei.hms.framework.common;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public class Utils {
    public static long getCurrentTime(boolean z) {
        return z ? SystemClock.elapsedRealtime() : System.currentTimeMillis();
    }
}
