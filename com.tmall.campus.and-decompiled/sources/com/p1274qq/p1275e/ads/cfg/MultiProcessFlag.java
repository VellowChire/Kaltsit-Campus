package com.p1274qq.p1275e.ads.cfg;

import com.p1274qq.p1275e.comm.util.GDTLogger;

/* JADX INFO: loaded from: classes6.dex */
public class MultiProcessFlag {

    /* JADX INFO: renamed from: a */
    private static boolean f64628a;

    /* JADX INFO: renamed from: b */
    private static boolean f64629b;

    public static boolean isMultiProcess() {
        return f64628a;
    }

    public static void setMultiProcess(boolean z) {
        if (f64629b) {
            GDTLogger.m76285w("MultiProcessFlag已经设置过，再次设置无效");
        } else {
            f64629b = true;
            f64628a = z;
        }
    }
}
