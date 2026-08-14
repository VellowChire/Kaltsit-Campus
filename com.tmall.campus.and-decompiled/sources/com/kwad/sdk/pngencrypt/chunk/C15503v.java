package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.PngjException;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C15503v extends AbstractC15501t {
    public C15503v(C15512k c15512k) {
        super("zTXt", c15512k);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        byte[] bArr;
        int i = 0;
        while (true) {
            bArr = c15485d.data;
            if (i >= bArr.length) {
                i = -1;
                break;
            } else if (bArr[i] == 0) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0 || i > bArr.length - 2) {
            new PngjException("bad zTXt chunk: no separator found");
        }
        this.key = C15483b.m70520c(c15485d.data, 0, i);
        if (c15485d.data[i + 1] != 0) {
            new PngjException("bad zTXt chunk: unknown compression method");
        }
        this.bmp = C15483b.m70528m(C15483b.m70519b(c15485d.data, i + 2, (r5.length - i) - 2, false));
    }
}
