package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.C15515n;
import com.kwad.sdk.pngencrypt.PngjException;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C15495n extends AbstractC15492k {
    private String bmd;
    private int bme;
    private int[] bmf;

    public C15495n(C15512k c15512k) {
        super("sPLT", c15512k);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        byte[] bArr;
        int iM70591f;
        int iM70591f2;
        int iM70591f3;
        int iM70591f4;
        int i;
        int i2 = 0;
        while (true) {
            bArr = c15485d.data;
            if (i2 >= bArr.length) {
                i2 = -1;
                break;
            } else if (bArr[i2] == 0) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 <= 0 || i2 > bArr.length - 2) {
            throw new PngjException("bad sPLT chunk: no separator found");
        }
        this.bmd = C15483b.m70520c(bArr, 0, i2);
        int iM70589e = C15515n.m70589e(c15485d.data, i2 + 1);
        this.bme = iM70589e;
        int i3 = i2 + 2;
        int length = (c15485d.data.length - i3) / (iM70589e == 8 ? 6 : 10);
        this.bmf = new int[length * 5];
        int i4 = i3;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            if (this.bme == 8) {
                iM70591f = C15515n.m70589e(c15485d.data, i4);
                iM70591f2 = C15515n.m70589e(c15485d.data, i4 + 1);
                int i7 = i4 + 3;
                iM70591f3 = C15515n.m70589e(c15485d.data, i4 + 2);
                i = i4 + 4;
                iM70591f4 = C15515n.m70589e(c15485d.data, i7);
            } else {
                iM70591f = C15515n.m70591f(c15485d.data, i4);
                iM70591f2 = C15515n.m70591f(c15485d.data, i4 + 2);
                iM70591f3 = C15515n.m70591f(c15485d.data, i4 + 4);
                iM70591f4 = C15515n.m70591f(c15485d.data, i4 + 6);
                i = i4 + 8;
            }
            int iM70591f5 = C15515n.m70591f(c15485d.data, i);
            i4 = i + 2;
            int[] iArr = this.bmf;
            iArr[i5] = iM70591f;
            iArr[i5 + 1] = iM70591f2;
            iArr[i5 + 2] = iM70591f3;
            int i8 = i5 + 4;
            iArr[i5 + 3] = iM70591f4;
            i5 += 5;
            iArr[i8] = iM70591f5;
        }
    }

    /* JADX INFO: renamed from: Tz */
    public final String m70559Tz() {
        return this.bmd;
    }
}
