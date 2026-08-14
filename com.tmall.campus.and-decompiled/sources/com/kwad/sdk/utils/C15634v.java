package com.kwad.sdk.utils;

import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.utils.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C15634v {
    /* JADX INFO: renamed from: a */
    public static int m71436a(long j, long j2, boolean z, int i) {
        C14994c.m68247d("DownloadProgressTransformUtil", "soFarBytes:" + j + " totalBytes:" + j2 + " isShowOptimizedProgress: " + z + " optimizeMethod: " + i);
        double dM71438o = j2 > 0 ? (j * 100.0d) / j2 : 0.0d;
        if (!z) {
            return (int) dM71438o;
        }
        if (i == 1) {
            dM71438o = m71437n(dM71438o);
        } else if (i == 2) {
            dM71438o = m71438o(dM71438o);
        }
        return (int) dM71438o;
    }

    /* JADX INFO: renamed from: n */
    private static double m71437n(double d) {
        if (d <= 6.0d) {
            return d * 5.0d;
        }
        if (d <= 15.0d) {
            return ((d - 6.0d) * 2.0d) + 30.0d;
        }
        if (d <= 30.0d) {
            return d + 33.0d;
        }
        if (d < 100.0d) {
            return Math.min((((d - 30.0d) * 0.37d) / 0.7d) + 63.0d, 99.0d);
        }
        return 100.0d;
    }

    /* JADX INFO: renamed from: o */
    private static double m71438o(double d) {
        return Math.sqrt(d) * 10.0d;
    }
}
