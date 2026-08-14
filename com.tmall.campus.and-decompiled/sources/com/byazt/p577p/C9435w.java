package com.byazt.p577p;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.p.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 751, 80})
public class C9435w {

    /* JADX INFO: renamed from: a */
    public int[] f42097a;

    /* JADX INFO: renamed from: vf */
    public int[] f42098vf;

    /* JADX INFO: renamed from: vf */
    public static C9435w m45079vf(C9429dt c9429dt) throws IOException {
        C9428a.m45040vf(c9429dt, 1835009);
        int iM45041a = c9429dt.m45041a();
        int iM45041a2 = c9429dt.m45041a();
        int iM45041a3 = c9429dt.m45041a();
        c9429dt.m45041a();
        int iM45041a4 = c9429dt.m45041a();
        int iM45041a5 = c9429dt.m45041a();
        C9435w c9435w = new C9435w();
        c9435w.f42098vf = c9429dt.m45042a(iM45041a2);
        if (iM45041a3 != 0) {
            c9429dt.m45042a(iM45041a3);
        }
        int i = (iM45041a5 == 0 ? iM45041a : iM45041a5) - iM45041a4;
        if (i % 4 != 0) {
            throw new IOException("String data size is not multiple of 4 (" + i + ").");
        }
        c9435w.f42097a = c9429dt.m45042a(i / 4);
        if (iM45041a5 != 0) {
            int i2 = iM45041a - iM45041a5;
            if (i2 % 4 != 0) {
                throw new IOException("Style data size is not multiple of 4 (" + i2 + ").");
            }
            c9429dt.m45042a(i2 / 4);
        }
        return c9435w;
    }

    /* JADX INFO: renamed from: vf */
    public String m45080vf(int i) {
        int[] iArr;
        if (i < 0 || (iArr = this.f42098vf) == null || i >= iArr.length) {
            return null;
        }
        int i2 = iArr[i];
        int iM45078vf = m45078vf(this.f42097a, i2);
        StringBuilder sb = new StringBuilder(iM45078vf);
        while (iM45078vf != 0) {
            i2 += 2;
            sb.append((char) m45078vf(this.f42097a, i2));
            iM45078vf--;
        }
        return sb.toString();
    }

    private C9435w() {
    }

    /* JADX INFO: renamed from: vf */
    private static final int m45078vf(int[] iArr, int i) {
        int i2 = iArr[i / 4];
        return (i % 4) / 2 == 0 ? i2 & 65535 : i2 >>> 16;
    }
}
