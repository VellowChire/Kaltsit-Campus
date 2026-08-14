package com.meishu.sdk.core.utils;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.u0 */
/* JADX INFO: compiled from: PriceUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16124u0 {
    /* JADX INFO: renamed from: a */
    public static int m71987a(int i, int i2, int i3, int i4) {
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 > 100) {
            i3 = 100;
        }
        int iMax = Math.max(i2, i4);
        return iMax >= i ? i : Math.round(((i - iMax) * i3) / 100.0f) + iMax;
    }
}
