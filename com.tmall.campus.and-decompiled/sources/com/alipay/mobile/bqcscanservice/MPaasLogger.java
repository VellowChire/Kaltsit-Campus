package com.alipay.mobile.bqcscanservice;

/* JADX INFO: loaded from: classes2.dex */
public class MPaasLogger {
    private static volatile BqcLogger mBqcLogger;

    public interface BqcLogger {
        /* JADX INFO: renamed from: d */
        void m2343d(String str, String str2);

        /* JADX INFO: renamed from: e */
        void m2344e(String str, String str2);

        /* JADX INFO: renamed from: e */
        void m2345e(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: i */
        void m2346i(String str, String str2);

        boolean isDebuggable();

        /* JADX INFO: renamed from: v */
        void m2347v(String str, String str2);

        /* JADX INFO: renamed from: w */
        void m2348w(String str, String str2);
    }

    public static void registerBqcLogger(BqcLogger bqcLogger) {
        mBqcLogger = bqcLogger;
    }

    public static void unRegisterBqcLogger() {
        mBqcLogger = null;
    }

    /* JADX INFO: renamed from: p */
    public static void m2341p(String str, String str2) {
        if (mBqcLogger != null) {
            try {
                mBqcLogger.m2343d(str, str2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m2337d(String str, String str2) {
        if (mBqcLogger != null) {
            try {
                mBqcLogger.m2343d(str, str2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m2340i(String str, String str2) {
        if (mBqcLogger != null) {
            try {
                mBqcLogger.m2346i(str, str2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m2342w(String str, String str2) {
        if (mBqcLogger != null) {
            try {
                mBqcLogger.m2348w(str, str2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2338e(String str, String str2) {
        if (mBqcLogger != null) {
            try {
                mBqcLogger.m2344e(str, str2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2339e(String str, String str2, Throwable th) {
        if (mBqcLogger != null) {
            try {
                mBqcLogger.m2345e(str, str2, th);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean isDebuggable() {
        if (mBqcLogger == null) {
            return false;
        }
        try {
            return mBqcLogger.isDebuggable();
        } catch (Exception unused) {
            return false;
        }
    }
}
