package android.taobao.windvane.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class TimeUtils {
    public static long generateUptimeFromCurrentTime(long j) {
        if (j > 0) {
            return (SystemClock.uptimeMillis() - System.currentTimeMillis()) + j;
        }
        return 0L;
    }
}
