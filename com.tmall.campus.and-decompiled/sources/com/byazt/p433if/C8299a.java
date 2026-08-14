package com.byazt.p433if;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.if.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 63})
public class C8299a {

    /* JADX INFO: renamed from: vf */
    public static final int[] f36529vf = new int[0];

    /* JADX INFO: renamed from: a */
    public static final long[] f36527a = new long[0];

    /* JADX INFO: renamed from: t */
    public static final Object[] f36528t = new Object[0];

    /* JADX INFO: renamed from: vf */
    public static int m37944vf(int[] iArr, int i, int i2) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }
}
