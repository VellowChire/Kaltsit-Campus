package org.android.spdy;

import android.util.Log;
import anet.channel.util.ALog;
import org.android.adapter.SwitchConfig;

/* JADX INFO: loaded from: classes8.dex */
public class spduLog {
    private static int defaultLogLevel = 0;
    private static volatile boolean isValid = false;

    public static class Level {

        /* JADX INFO: renamed from: D */
        public static final int f78476D = 1;

        /* JADX INFO: renamed from: E */
        public static final int f78477E = 4;

        /* JADX INFO: renamed from: F */
        public static final int f78478F = 5;

        /* JADX INFO: renamed from: I */
        public static final int f78479I = 2;

        /* JADX INFO: renamed from: V */
        public static final int f78480V = 0;

        /* JADX INFO: renamed from: W */
        public static final int f78481W = 3;
    }

    public static void Logd(String str, String str2) {
        if (!SpdyAgent.enableDebug || str == null || str2 == null) {
            return;
        }
        Log.d(str, Thread.currentThread().getId() + " - " + str2);
    }

    public static void Logd(String str, String str2, Object obj) {
        if (SpdyAgent.enableDebug) {
            Logd(str, str2 + String.valueOf(obj));
        }
    }

    public static void Loge(String str, String str2) {
        if (!SpdyAgent.enableDebug || str == null || str2 == null) {
            return;
        }
        Log.e(str, Thread.currentThread().getId() + " - " + str2);
    }

    public static void Loge(String str, String str2, Object obj) {
        if (SpdyAgent.enableDebug) {
            Loge(str, str2 + obj);
        }
    }

    public static void Logi(String str, String str2) {
        if (!SpdyAgent.enableDebug || str == null || str2 == null) {
            return;
        }
        Log.i(str, Thread.currentThread().getId() + " - " + str2);
    }

    public static void Logi(String str, String str2, long j) {
        if (SpdyAgent.enableDebug) {
            Logi(str, str2 + String.valueOf(j));
        }
    }

    public static void Logi(String str, String str2, Object obj) {
        if (SpdyAgent.enableDebug) {
            Logi(str, str2 + obj);
        }
    }

    static {
        try {
            ALog.Logcat logcat = ALog.logcat;
            isValid = true;
        } catch (ClassNotFoundException unused) {
            isValid = false;
        }
        defaultLogLevel = 4;
    }

    /* JADX INFO: renamed from: d */
    private static void m86628d(String str, String str2, String str3, Object... objArr) {
        try {
            if (isValid) {
                ALog.m354d(str, str2, str3, objArr);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m86630i(String str, String str2, String str3, Object... objArr) {
        try {
            if (isValid) {
                ALog.m357i(str, str2, str3, objArr);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m86629e(String str, String str2, String str3, Object... objArr) {
        try {
            if (isValid) {
                ALog.m356e(str, str2, str3, objArr);
            }
        } catch (Throwable unused) {
        }
    }

    public static void Tloge(String str, String str2, String str3, Object... objArr) {
        logAdapter(4, str, str2, str3, objArr);
    }

    public static void logAdapter(int i, String str, String str2, String str3, Object... objArr) {
        if (!SwitchConfig.isTLogEnable() || i < defaultLogLevel) {
            return;
        }
        if (i == 1) {
            m86628d(str, str3 + "|", str2, objArr);
            return;
        }
        if (i == 2) {
            m86630i(str, str3 + "|", str2, objArr);
            return;
        }
        if (i != 4) {
            return;
        }
        m86629e(str, str3 + "|", str2, objArr);
    }
}
