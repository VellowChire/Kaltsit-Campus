package com.p1580ut.mini.exposure;

import com.alibaba.analytics.utils.Logger;

/* JADX INFO: loaded from: classes8.dex */
class ExpLogger {
    static boolean enableLog = false;

    /* JADX INFO: renamed from: d */
    public static void m83308d() {
        if (enableLog) {
            Logger.m1863d();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m83309d(String str, Object... objArr) {
        if (enableLog) {
            Logger.m1865d(str, objArr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m83312w(String str, Object... objArr) {
        if (enableLog) {
            Logger.m1873w(str, objArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m83311e(String str, Object... objArr) {
        if (enableLog) {
            Logger.m1868e(str, objArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m83310e(String str, Throwable th, Object... objArr) {
        if (enableLog) {
            Logger.m1867e(str, th, objArr);
        }
    }
}
