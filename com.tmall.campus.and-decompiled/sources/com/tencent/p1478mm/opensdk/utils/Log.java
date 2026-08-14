package com.tencent.p1478mm.opensdk.utils;

/* JADX INFO: loaded from: classes7.dex */
public class Log {
    private static ILog logImpl;

    /* JADX INFO: renamed from: d */
    public static void m78638d(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.d(str, str2);
        } else {
            iLog.mo1881d(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78639e(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.e(str, str2);
        } else {
            iLog.mo1882e(str, str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78640i(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.i(str, str2);
        } else {
            iLog.mo1883i(str, str2);
        }
    }

    public static void setLogImpl(ILog iLog) {
        logImpl = iLog;
    }

    /* JADX INFO: renamed from: v */
    public static void m78641v(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.v(str, str2);
        } else {
            iLog.mo1884v(str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78642w(String str, String str2) {
        ILog iLog = logImpl;
        if (iLog == null) {
            android.util.Log.w(str, str2);
        } else {
            iLog.mo1885w(str, str2);
        }
    }
}
