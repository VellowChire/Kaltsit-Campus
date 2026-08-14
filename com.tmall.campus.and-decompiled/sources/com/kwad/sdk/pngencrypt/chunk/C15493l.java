package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.C15515n;
import com.kwad.sdk.pngencrypt.PngjException;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C15493l extends AbstractC15497p {
    private long blY;
    private long blZ;
    private int bma;

    public C15493l(C15512k c15512k) {
        super("oFFs", c15512k);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        if (c15485d.len != 9) {
            throw new PngjException("bad chunk length " + c15485d);
        }
        long jM70592g = C15515n.m70592g(c15485d.data, 0);
        this.blY = jM70592g;
        if (jM70592g < 0) {
            this.blY = jM70592g + 4294967296L;
        }
        long jM70592g2 = C15515n.m70592g(c15485d.data, 4);
        this.blZ = jM70592g2;
        if (jM70592g2 < 0) {
            this.blZ = jM70592g2 + 4294967296L;
        }
        this.bma = C15515n.m70589e(c15485d.data, 8);
    }
}
