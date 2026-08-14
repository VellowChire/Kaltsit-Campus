package com.taobao.monitor.impl.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes6.dex */
public class TimeUtils {
    public static long currentTimeMillis() {
        return SystemClock.uptimeMillis();
    }

    public static long currentTimeToUptime(long j) {
        return j > 0 ? j - (System.currentTimeMillis() - SystemClock.uptimeMillis()) : j;
    }

    public static long upTimeToCurrentTime(long j) {
        return j > 0 ? j + (System.currentTimeMillis() - SystemClock.uptimeMillis()) : j;
    }
}
