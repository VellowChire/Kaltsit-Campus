package com.byazt.p661sr;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collection;

/* JADX INFO: renamed from: com.byazt.sr.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 864, 63})
public class C9998a {
    /* JADX INFO: renamed from: vf */
    public static int m48293vf(boolean z, int i, int i2) {
        if (i2 == 0 || !z) {
            return i;
        }
        int i3 = i - 512;
        int iAbs = Math.abs(i3) % i2;
        return (i3 >= 0 || iAbs == 0) ? iAbs : i2 - iAbs;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m48294vf(int i, Collection<?> collection) {
        return i >= 0 && i < collection.size();
    }
}
