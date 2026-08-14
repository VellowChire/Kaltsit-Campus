package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.rl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6555rl {
    /* JADX INFO: renamed from: a */
    public static boolean m24188a(int i) {
        return ((int) ((Math.random() * 100.0d) + 1.0d)) <= i;
    }

    /* JADX INFO: renamed from: b */
    public static int m24189b(int i) {
        return (int) ((Math.random() * ((double) i)) + 1.0d);
    }

    /* JADX INFO: renamed from: a */
    private static int m24187a(int i, int i2) {
        return (int) ((Math.random() * ((double) (i2 - i))) + ((double) i));
    }

    /* JADX INFO: renamed from: b */
    public static int[] m24190b(int i, int i2) {
        int[] iArr = new int[2];
        boolean z = false;
        while (!z) {
            double dRint = Math.rint(m24187a(0, (int) (((double) (i * 2)) * 0.95d)));
            double dRint2 = Math.rint(m24187a(0, (int) (((double) (i2 * 2)) * 0.95d)));
            double d = i;
            double d2 = i2;
            if (m24186a(d, d2, dRint, dRint2, d * 0.9d, d2 * 0.9d) <= 1.0d) {
                iArr[0] = (int) dRint;
                iArr[1] = (int) dRint2;
                z = true;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    private static double m24186a(double d, double d2, double d3, double d4, double d5, double d6) {
        return (Math.pow(d3 - d, 2.0d) / Math.pow(d5, 2.0d)) + (Math.pow(d4 - d2, 2.0d) / Math.pow(d6, 2.0d));
    }
}
