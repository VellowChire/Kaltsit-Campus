package com.alibaba.wireless.security.framework.utils;

import android.os.Process;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class FLOG {

    /* JADX INFO: renamed from: a */
    private static String f4530a = "SGTIME";

    /* JADX INFO: renamed from: b */
    private static boolean f4531b = false;

    /* JADX INFO: renamed from: d */
    public static void m2059d(String str) {
    }

    /* JADX INFO: renamed from: e */
    public static void m2060e(String str) {
    }

    public static String get_currentFuncName() {
        if (f4531b) {
            return Thread.currentThread().getStackTrace()[3].getMethodName();
        }
        return null;
    }

    public static long get_currentTime() {
        if (f4531b) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: i */
    public static void m2061i(String str) {
    }

    public static void printTimeCost(String str, String str2, String str3, long j) {
        if (f4531b) {
            Log.e(f4530a, "[" + Process.myPid() + "][" + Process.myTid() + "][" + str + "][JAVA][" + str2 + "] cost = " + (System.currentTimeMillis() - j) + " ms [" + str3 + "]");
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m2062w(String str) {
    }

    /* JADX INFO: renamed from: w */
    public static void m2063w(String str, Throwable th) {
    }
}
