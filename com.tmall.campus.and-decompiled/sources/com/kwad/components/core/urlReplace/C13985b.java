package com.kwad.components.core.urlReplace;

import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;

/* JADX INFO: renamed from: com.kwad.components.core.urlReplace.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13985b extends AbstractC15084d {
    public C13985b(String str) {
        putBody("originalMiMarketUrl", str);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69964EZ();
    }
}
