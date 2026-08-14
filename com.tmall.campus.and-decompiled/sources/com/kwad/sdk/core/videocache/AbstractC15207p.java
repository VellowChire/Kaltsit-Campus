package com.kwad.sdk.core.videocache;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.p */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15207p implements InterfaceC15204m {
    protected volatile String baC;
    protected volatile int length = Integer.MIN_VALUE;
    protected String url;

    /* JADX INFO: renamed from: Pf */
    public abstract String mo69404Pf();

    public String getUrl() {
        return this.url;
    }

    public String toString() {
        return "UrlSource{url='" + this.url + DinamicTokenizer.TokenSQ + ", length=" + this.length + ", mime='" + this.baC + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
