package com.alipay.p046ma;

/* JADX INFO: loaded from: classes2.dex */
public class MaLogger {
    private static volatile MaEngineLogger mMaEngineLogger;

    public interface MaEngineLogger {
        /* JADX INFO: renamed from: d */
        void mo2331d(String str, String str2);

        /* JADX INFO: renamed from: e */
        void mo2332e(String str, String str2);

        /* JADX INFO: renamed from: e */
        void mo2333e(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: i */
        void mo2334i(String str, String str2);

        /* JADX INFO: renamed from: v */
        void mo2335v(String str, String str2);

        /* JADX INFO: renamed from: w */
        void mo2336w(String str, String str2);
    }

    public static void registerLogger(MaEngineLogger maEngineLogger) {
        mMaEngineLogger = maEngineLogger;
    }

    public static void unRegisterLogger() {
        mMaEngineLogger = null;
    }

    /* JADX INFO: renamed from: v */
    public static void m2329v(String str, String str2) {
        if (mMaEngineLogger != null) {
            mMaEngineLogger.mo2335v(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m2324d(String str, String str2) {
        try {
            if (mMaEngineLogger != null) {
                mMaEngineLogger.mo2331d(str, str2);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m2328i(String str, String str2) {
        if (mMaEngineLogger != null) {
            mMaEngineLogger.mo2334i(str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m2330w(String str, String str2) {
        if (mMaEngineLogger != null) {
            mMaEngineLogger.mo2336w(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2325e(String str, String str2) {
        if (mMaEngineLogger != null) {
            mMaEngineLogger.mo2332e(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2327e(String str, Throwable th) {
        if (mMaEngineLogger == null || th == null) {
            return;
        }
        mMaEngineLogger.mo2333e(str, th.getMessage(), th);
    }

    /* JADX INFO: renamed from: e */
    public static void m2326e(String str, String str2, Throwable th) {
        if (mMaEngineLogger != null) {
            mMaEngineLogger.mo2333e(str, str2, th);
        }
    }
}
