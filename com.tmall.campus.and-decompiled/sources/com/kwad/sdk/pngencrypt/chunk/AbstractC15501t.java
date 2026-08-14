package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.t */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15501t extends AbstractC15492k {
    protected String bmp;
    protected String key;

    public AbstractC15501t(String str, C15512k c15512k) {
        super(str, c15512k);
    }

    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: TA */
    public final String m70560TA() {
        return this.bmp;
    }
}
