package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.PngjException;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C15491j extends AbstractC15501t {
    private boolean blV;
    private String blW;
    private String blX;

    public C15491j(C15512k c15512k) {
        super("iTXt", c15512k);
        this.blV = false;
        this.blW = "";
        this.blX = "";
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        int[] iArr = new int[3];
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = c15485d.data;
            if (i >= bArr.length) {
                break;
            }
            if (bArr[i] == 0) {
                iArr[i2] = i;
                i2++;
                if (i2 == 1) {
                    i += 2;
                }
                if (i2 == 3) {
                    break;
                }
            }
            i++;
        }
        if (i2 != 3) {
            new PngjException("Bad formed PngChunkITXT chunk");
        }
        this.key = C15483b.m70520c(c15485d.data, 0, iArr[0]);
        int i3 = iArr[0];
        byte[] bArr2 = c15485d.data;
        boolean z = bArr2[i3 + 1] != 0;
        this.blV = z;
        int i4 = i3 + 2;
        if (z && bArr2[i4] != 0) {
            new PngjException("Bad formed PngChunkITXT chunk - bad compression method ");
        }
        this.blW = C15483b.m70520c(c15485d.data, i4, iArr[1] - i4);
        byte[] bArr3 = c15485d.data;
        int i5 = iArr[1];
        this.blX = C15483b.m70521d(bArr3, i5 + 1, (iArr[2] - i5) - 1);
        int i6 = iArr[2] + 1;
        if (this.blV) {
            byte[] bArr4 = c15485d.data;
            this.bmp = C15483b.m70529n(C15483b.m70519b(bArr4, i6, bArr4.length - i6, false));
        } else {
            byte[] bArr5 = c15485d.data;
            this.bmp = C15483b.m70521d(bArr5, i6, bArr5.length - i6);
        }
    }
}
