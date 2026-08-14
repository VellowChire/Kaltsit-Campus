package com.kwad.sdk.core.network;

import com.kwad.sdk.core.response.model.BaseResultData;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class NormalResultData extends BaseResultData {
    public int code;
    public String data;
    public Map<String, String> header;

    public void parseResponse(C15081c c15081c) {
        this.code = c15081c.code;
        this.data = c15081c.aSY;
        this.header = null;
    }
}
