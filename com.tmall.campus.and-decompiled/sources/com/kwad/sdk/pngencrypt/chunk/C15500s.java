package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.C15515n;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C15500s extends AbstractC15497p {
    private int bmk;
    private int bml;
    private int bmm;
    private int bmn;
    private int[] bmo;

    public C15500s(C15512k c15512k) {
        super("tRNS", c15512k);
        this.bmo = new int[0];
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        C15512k c15512k = this.bkK;
        if (c15512k.bkR) {
            this.bmk = C15515n.m70591f(c15485d.data, 0);
            return;
        }
        if (c15512k.bkS) {
            int length = c15485d.data.length;
            this.bmo = new int[length];
            for (int i = 0; i < length; i++) {
                this.bmo[i] = c15485d.data[i] & 255;
            }
            return;
        }
        this.bml = C15515n.m70591f(c15485d.data, 0);
        this.bmm = C15515n.m70591f(c15485d.data, 2);
        this.bmn = C15515n.m70591f(c15485d.data, 4);
    }
}
