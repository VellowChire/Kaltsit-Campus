package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.PngjException;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C15496o extends AbstractC15497p {
    private byte bmg;

    public C15496o(C15512k c15512k) {
        super("sTER", c15512k);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        if (c15485d.len != 1) {
            throw new PngjException("bad chunk length " + c15485d);
        }
        this.bmg = c15485d.data[0];
    }
}
