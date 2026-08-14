package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C15498q extends AbstractC15501t {
    public C15498q(C15512k c15512k) {
        super("tEXt", c15512k);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        byte[] bArr;
        int i = 0;
        while (true) {
            bArr = c15485d.data;
            if (i >= bArr.length || bArr[i] == 0) {
                break;
            } else {
                i++;
            }
        }
        this.key = C15483b.m70520c(bArr, 0, i);
        int i2 = i + 1;
        byte[] bArr2 = c15485d.data;
        this.bmp = i2 < bArr2.length ? C15483b.m70520c(bArr2, i2, bArr2.length - i2) : "";
    }
}
