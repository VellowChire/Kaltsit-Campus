package com.bykv.p828vk.component.ttvideo.mediakit.medialoader;

import com.byazt.p505ln.C8826qa;

/* JADX INFO: loaded from: classes4.dex */
public class AVMDLLog {
    public static final String FORMAT = "<%s>%s";
    public static final int LOG_DEBUG = 1;
    public static final int LOG_ERROR = 6;
    public static final int LOG_INFO = 2;
    public static final int LOG_KILL = 4;
    public static final int LOG_TRACK = 3;
    public static final int LOG_VERBOSE = 0;
    public static final int LOG_WARN = 5;
    public static int LogTurnOn = 112;
    private static final String TAG = "AVMDLLog";

    public static final void turnOn(int i, int i2) {
        LogTurnOn = (i2 << i) | ((~(1 << i)) & LogTurnOn);
    }

    /* JADX INFO: renamed from: i */
    public static final void m55275i(String str, String str2) {
        if (((LogTurnOn >> 2) & 1) == 1) {
            C8826qa.m41136vf(TAG, String.format("<%s>%s", str, str2));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m55273d(String str, String str2) {
        if (((LogTurnOn >> 1) & 1) == 1) {
            String.format("<%s>%s", str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m55278w(String str, String str2) {
        if (((LogTurnOn >> 5) & 1) == 1) {
            C8826qa.m41121a(TAG, String.format("<%s>%s", str, str2));
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m55277t(String str, String str2) {
        if (((LogTurnOn >> 3) & 1) == 1) {
            C8826qa.m41136vf(TAG, String.format("<%s>%s", str, str2));
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m55276k(String str, String str2) {
        if (((LogTurnOn >> 4) & 1) == 1) {
            C8826qa.m41136vf(TAG, String.format("<%s>%s", str, str2));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m55274e(String str, String str2) {
        if (((LogTurnOn >> 6) & 1) == 1) {
            C8826qa.m41125dt(TAG, String.format("<%s>%s", str, str2));
        }
    }
}
