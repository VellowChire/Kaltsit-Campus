package com.kwad.components.p890ad.p891a;

import com.kwad.components.core.request.C13938a;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.sdk.C15352i;
import com.taobao.android.ultron.datamodel.util.TimeTrace;

/* JADX INFO: renamed from: com.kwad.components.ad.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13018a extends C13938a {
    public C13018a(C13951a c13951a) {
        super(c13951a);
        putBody(TimeTrace.STAGE_NETWORK, System.currentTimeMillis());
    }

    @Override // com.kwad.components.core.request.C13938a, com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69953EO();
    }
}
