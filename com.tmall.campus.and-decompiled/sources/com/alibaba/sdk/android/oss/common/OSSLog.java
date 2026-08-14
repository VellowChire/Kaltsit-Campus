package com.alibaba.sdk.android.oss.common;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class OSSLog {
    public static boolean enableLog = false;

    public static void enableLog() {
        enableLog = true;
    }

    public static boolean isEnableLog() {
        return enableLog;
    }

    public static void logInfo(String str) {
        logInfo(str, true);
    }

    public static void logInfo(String str, boolean z) {
        if (enableLog) {
            Log.i("OSS-Android-SDK", "[INFO]: ".concat(str));
            log2Local(str, z);
        }
    }

    public static void logDebug(String str) {
        logDebug("OSS-Android-SDK", str);
    }

    public static void logDebug(String str, String str2) {
        logDebug(str, str2, true);
    }

    public static void logDebug(String str, boolean z) {
        logDebug("OSS-Android-SDK", str, z);
    }

    public static void logDebug(String str, String str2, boolean z) {
        if (enableLog) {
            Log.d(str, "[Debug]: ".concat(str2));
            log2Local(str2, z);
        }
    }

    public static void logError(String str) {
        logError("OSS-Android-SDK", str);
    }

    public static void logError(String str, String str2) {
        logDebug(str, str2, true);
    }

    public static void logError(String str, boolean z) {
        logError("OSS-Android-SDK", str, z);
    }

    public static void logError(String str, String str2, boolean z) {
        if (enableLog) {
            Log.d(str, "[Error]: ".concat(str2));
            log2Local(str2, z);
        }
    }

    public static void logThrowable2Local(Throwable th) {
        if (enableLog) {
            OSSLogToFileUtils.getInstance().write(th);
        }
    }

    public static void log2Local(String str, boolean z) {
        if (z) {
            OSSLogToFileUtils.getInstance().write(str);
        }
    }
}
