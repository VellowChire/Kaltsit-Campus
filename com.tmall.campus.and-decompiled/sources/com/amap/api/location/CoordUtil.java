package com.amap.api.location;

/* JADX INFO: loaded from: classes2.dex */
public class CoordUtil {

    /* JADX INFO: renamed from: a */
    private static boolean f9150a = false;

    public static native int convertToGcj(double[] dArr, double[] dArr2);

    public static boolean isLoadedSo() {
        return f9150a;
    }

    public static void setLoadedSo(boolean z) {
        f9150a = z;
    }
}
