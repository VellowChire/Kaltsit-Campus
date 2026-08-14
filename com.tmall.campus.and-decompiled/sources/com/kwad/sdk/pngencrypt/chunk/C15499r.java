package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.C15515n;
import com.kwad.sdk.pngencrypt.PngjException;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C15499r extends AbstractC15497p {
    private int bmh;
    private int bmi;
    private int bmj;
    private int hour;
    private int min;
    private int year;

    public C15499r(C15512k c15512k) {
        super("tIME", c15512k);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        if (c15485d.len != 7) {
            throw new PngjException("bad chunk " + c15485d);
        }
        this.year = C15515n.m70591f(c15485d.data, 0);
        this.bmh = C15515n.m70589e(c15485d.data, 2);
        this.bmi = C15515n.m70589e(c15485d.data, 3);
        this.hour = C15515n.m70589e(c15485d.data, 4);
        this.min = C15515n.m70589e(c15485d.data, 5);
        this.bmj = C15515n.m70589e(c15485d.data, 6);
    }
}
