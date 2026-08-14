package com.bykv.p828vk.component.ttvideo.utils;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoEngineLog {
    public static final String FORMAT = "<%s>%s";
    public static final int LOG_DEBUG = 1;
    public static final int LOG_ERROR = 6;
    public static final int LOG_INFO = 2;
    public static final int LOG_KILL = 4;
    public static final int LOG_TRACK = 3;
    public static final int LOG_VERBOSE = 0;
    public static final int LOG_WARN = 5;
    public static int LogNotifyLevel = 116;
    public static int LogTurnOn = 112;
    public static TTVideoEngineLogListener mListener;

    /* JADX INFO: renamed from: a */
    private static void m55286a(String str, String str2) {
        if (mListener == null || TextUtils.isEmpty(str2)) {
            return;
        }
        TTVideoEngineLogListener tTVideoEngineLogListener = mListener;
        if (!TextUtils.isEmpty(str)) {
            str2 = "TTVideoEngine: tag = " + str + ";  " + str2 + "\n";
        }
        tTVideoEngineLogListener.consoleLog(str2);
    }

    /* JADX INFO: renamed from: d */
    public static final void m55287d(String str, String str2) {
        if (((LogNotifyLevel >> 1) & 1) == 1) {
            m55286a(str, str2);
        }
        if (((LogTurnOn >> 1) & 1) == 1) {
            String.format("<%s>%s", str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m55288d(Throwable th) {
        if (((LogTurnOn >> 1) & 1) == 1) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m55289e(String str, String str2) {
        if (((LogNotifyLevel >> 6) & 1) == 1) {
            m55286a(str, str2);
        }
        if (((LogTurnOn >> 6) & 1) == 1) {
            C8826qa.m41125dt("TTVideoEngineLog", String.format("<%s>%s", str, str2));
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m55290i(String str, String str2) {
        if (((LogNotifyLevel >> 2) & 1) == 1) {
            m55286a(str, str2);
        }
        if (((LogTurnOn >> 2) & 1) == 1) {
            C8826qa.m41136vf("TTVideoEngineLog", String.format("<%s>%s", str, str2));
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m55291k(String str, String str2) {
        if (((LogNotifyLevel >> 4) & 1) == 1) {
            m55286a(str, str2);
        }
        if (((LogTurnOn >> 4) & 1) == 1) {
            C8826qa.m41136vf("TTVideoEngineLog", String.format("<%s>%s", str, str2));
        }
    }

    public static final void setListener(TTVideoEngineLogListener tTVideoEngineLogListener) {
        mListener = tTVideoEngineLogListener;
    }

    public static final void setLogNotifyLevel(int i, int i2) {
        LogNotifyLevel = (i2 << i) | ((~(1 << i)) & LogNotifyLevel);
    }

    /* JADX INFO: renamed from: t */
    public static final void m55292t(String str, String str2) {
        if (((LogNotifyLevel >> 3) & 1) == 1) {
            m55286a(str, str2);
        }
        if (((LogTurnOn >> 3) & 1) == 1) {
            C8826qa.m41136vf("TTVideoEngineLog", String.format("<%s>%s", str, str2));
        }
    }

    public static final void turnOn(int i, int i2) {
        int i3 = ((~(1 << i)) & LogTurnOn) | (i2 << i);
        LogTurnOn = i3;
        if (i == 1 && i2 == 1) {
            LogTurnOn = (i3 & (-5)) | (i2 << 2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m55293w(String str, String str2) {
        if (((LogNotifyLevel >> 5) & 1) == 1) {
            m55286a(str, str2);
        }
        if (((LogTurnOn >> 5) & 1) == 1) {
            C8826qa.m41121a("TTVideoEngineLog", String.format("<%s>%s", str, str2));
        }
    }
}
