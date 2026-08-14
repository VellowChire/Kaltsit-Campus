package com.beizi.fusion;

import android.view.View;

/* JADX INFO: renamed from: com.beizi.fusion.h7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6247h7 {
    /* JADX INFO: renamed from: a */
    public static int[] m21781a(int i, int i2) {
        int[] iArr = new int[2];
        boolean z = false;
        while (!z) {
            double dRint = Math.rint(m21783b(0, (int) (((double) (i * 2)) * 0.95d)));
            double dRint2 = Math.rint(m21783b(0, (int) (((double) (i2 * 2)) * 0.95d)));
            double d = i;
            double d2 = i2;
            if (m21780a(d, d2, dRint, dRint2, d * 0.9d, d2 * 0.9d) <= 1.0d) {
                iArr[0] = (int) dRint;
                iArr[1] = (int) dRint2;
                z = true;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    private static int m21783b(int i, int i2) {
        return (int) ((Math.random() * ((double) (i2 - i))) + ((double) i));
    }

    /* JADX INFO: renamed from: a */
    public static int[] m21782a(View view) {
        return m21781a(view.getWidth() / 2, view.getHeight() / 2);
    }

    /* JADX INFO: renamed from: a */
    private static double m21780a(double d, double d2, double d3, double d4, double d5, double d6) {
        return (Math.pow(d3 - d, 2.0d) / Math.pow(d5, 2.0d)) + (Math.pow(d4 - d2, 2.0d) / Math.pow(d6, 2.0d));
    }
}
