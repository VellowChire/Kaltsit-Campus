package com.byazt.p574ov;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ov.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 206, 80})
public class C9378w {

    /* JADX INFO: renamed from: a */
    public int[] f41573a;

    /* JADX INFO: renamed from: vf */
    public int[] f41574vf;

    /* JADX INFO: renamed from: vf */
    public static C9378w m44316vf(C9373a c9373a) throws IOException {
        c9373a.m44288a(1835009);
        int iM44287a = c9373a.m44287a();
        int iM44287a2 = c9373a.m44287a();
        int iM44287a3 = c9373a.m44287a();
        c9373a.m44287a();
        int iM44287a4 = c9373a.m44287a();
        int iM44287a5 = c9373a.m44287a();
        C9378w c9378w = new C9378w();
        c9378w.f41574vf = c9373a.m44292vf(iM44287a2);
        if (iM44287a3 != 0) {
            c9373a.m44292vf(iM44287a3);
        }
        int i = (iM44287a5 == 0 ? iM44287a : iM44287a5) - iM44287a4;
        if (i % 4 == 0) {
            c9378w.f41573a = c9373a.m44292vf(i / 4);
            if (iM44287a5 != 0) {
                int i2 = iM44287a - iM44287a5;
                if (i2 % 4 == 0) {
                    c9373a.m44292vf(i2 / 4);
                } else {
                    throw new IOException();
                }
            }
            return c9378w;
        }
        throw new IOException();
    }

    /* JADX INFO: renamed from: vf */
    public String m44317vf(int i) {
        int[] iArr;
        if (i < 0 || (iArr = this.f41574vf) == null || i >= iArr.length) {
            return null;
        }
        int i2 = iArr[i];
        int iM44315vf = m44315vf(this.f41573a, i2);
        StringBuilder sb = new StringBuilder(iM44315vf);
        while (iM44315vf != 0) {
            i2 += 2;
            sb.append((char) m44315vf(this.f41573a, i2));
            iM44315vf--;
        }
        return sb.toString();
    }

    private C9378w() {
    }

    /* JADX INFO: renamed from: vf */
    private static final int m44315vf(int[] iArr, int i) {
        int i2 = iArr[i / 4];
        return (i % 4) / 2 == 0 ? i2 & 65535 : i2 >>> 16;
    }
}
