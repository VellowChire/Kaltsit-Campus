package com.alipay.sdk.p048m.p087u;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3774b {

    /* JADX INFO: renamed from: a */
    public static final long f5560a = 3000;

    /* JADX INFO: renamed from: b */
    public static long f5561b = -1;

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m2941a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f5561b < f5560a) {
            return true;
        }
        f5561b = jElapsedRealtime;
        return false;
    }
}
