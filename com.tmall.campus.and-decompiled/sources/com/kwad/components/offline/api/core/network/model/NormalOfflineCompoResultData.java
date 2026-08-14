package com.kwad.components.offline.api.core.network.model;

import com.kwad.sdk.core.network.C15081c;

/* JADX INFO: loaded from: classes5.dex */
public class NormalOfflineCompoResultData extends BaseOfflineCompoResultData {
    public int code;
    public String data;
    public String header;

    public void parseResponse(C15081c c15081c) {
        this.code = c15081c.code;
        this.data = c15081c.aSY;
        this.header = null;
    }
}
