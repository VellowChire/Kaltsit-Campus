package com.mxchip.sdk.nordicmesh.logger;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
public final class MeshLogger {
    public static boolean enableLog = false;
    public static int logLevel = 4;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void debug(String str, String str2) {
        if (enableLog) {
            log(3, str, str2, null);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void info(String str, String str2) {
        if (enableLog) {
            log(4, str, str2, null);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void warn(String str, String str2) {
        log(5, str, str2, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void error(String str, String str2) {
        log(6, str, str2, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void enableLog(boolean z) {
        enableLog = z;
    }

    public static void log(int i, String str, String str2, @Nullable Throwable th) {
        if (i < logLevel) {
            return;
        }
        if (th != null) {
            str2 = str2 + "\n" + Log.getStackTraceString(th);
        }
        if (str2.length() > 2048) {
            int length = 2049;
            int i2 = 0;
            while (length > 2048) {
                i2++;
                Log.println(i, str + "[" + i2 + "]", str2.substring(0, 2048));
                str2 = str2.substring(2048);
                length = str2.length();
            }
            Log.println(i, str + "[" + (i2 + 1) + "]", str2);
            return;
        }
        Log.println(i, str, str2);
    }
}
