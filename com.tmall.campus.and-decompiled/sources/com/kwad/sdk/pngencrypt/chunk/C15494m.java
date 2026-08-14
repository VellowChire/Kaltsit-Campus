package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.PngjException;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C15494m extends AbstractC15497p {
    private int bmb;
    private int[] bmc;

    public C15494m(C15512k c15512k) {
        super("PLTE", c15512k);
        this.bmb = 0;
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        m70558fC(c15485d.len / 3);
        int i = 0;
        for (int i2 = 0; i2 < this.bmb; i2++) {
            byte[] bArr = c15485d.data;
            int i3 = bArr[i] & 255;
            int i4 = i + 2;
            int i5 = bArr[i + 1] & 255;
            i += 3;
            m70557c(i2, i3, i5, bArr[i4] & 255);
        }
    }

    /* JADX INFO: renamed from: fC */
    private void m70558fC(int i) {
        this.bmb = i;
        if (i <= 0 || i > 256) {
            throw new PngjException("invalid pallette - nentries=" + this.bmb);
        }
        int[] iArr = this.bmc;
        if (iArr == null || iArr.length != i) {
            this.bmc = new int[i];
        }
    }

    /* JADX INFO: renamed from: c */
    private void m70557c(int i, int i2, int i3, int i4) {
        this.bmc[i] = (i2 << 16) | (i3 << 8) | i4;
    }
}
