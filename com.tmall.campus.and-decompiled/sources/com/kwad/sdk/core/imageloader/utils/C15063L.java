package com.kwad.sdk.core.imageloader.utils;

import android.util.Log;
import com.kwad.sdk.core.imageloader.core.ImageLoader;

/* JADX INFO: renamed from: com.kwad.sdk.core.imageloader.utils.L */
/* JADX INFO: loaded from: classes5.dex */
public final class C15063L {
    private static final String LOG_FORMAT = "%1$s\n%2$s";
    private static volatile boolean writeDebugLogs = false;
    private static volatile boolean writeLogs = true;

    private C15063L() {
    }

    @Deprecated
    public static void enableLogging() {
        writeLogs(true);
    }

    @Deprecated
    public static void disableLogging() {
        writeLogs(false);
    }

    public static void writeDebugLogs(boolean z) {
        writeDebugLogs = z;
    }

    public static void writeLogs(boolean z) {
        writeLogs = z;
    }

    /* JADX INFO: renamed from: d */
    public static void m68543d(String str, Object... objArr) {
        if (writeDebugLogs) {
            log(3, null, str, objArr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m68547i(String str, Object... objArr) {
        log(4, null, str, objArr);
    }

    /* JADX INFO: renamed from: w */
    public static void m68548w(String str, Object... objArr) {
        log(5, null, str, objArr);
    }

    /* JADX INFO: renamed from: e */
    public static void m68545e(Throwable th) {
        log(6, th, null, new Object[0]);
    }

    /* JADX INFO: renamed from: e */
    public static void m68544e(String str, Object... objArr) {
        log(6, null, str, objArr);
    }

    /* JADX INFO: renamed from: e */
    public static void m68546e(Throwable th, String str, Object... objArr) {
        log(6, th, str, objArr);
    }

    private static void log(int i, Throwable th, String str, Object... objArr) {
        if (writeLogs) {
            if (objArr.length > 0) {
                str = String.format(str, objArr);
            }
            if (th != null) {
                if (str == null) {
                    str = th.getMessage();
                }
                str = String.format(LOG_FORMAT, str, Log.getStackTraceString(th));
            }
            Log.println(i, ImageLoader.TAG, str);
        }
    }
}
