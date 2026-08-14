package com.kwad.sdk.core.network;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.i */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15089i extends AbstractC14472a {
    public String aTv;
    public int aTw = 0;
    public String host;
    public int httpCode;
    public String url;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public String toString() {
        return toJson().toString();
    }
}
