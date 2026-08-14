package com.kwad.components.core.offline.p1016b.p1017a;

import com.kwad.components.offline.api.core.network.IIdc;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.idc.C15090a;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C13803p implements IIdc {
    @Override // com.kwad.components.offline.api.core.network.IIdc
    public final String hostForAPI(String str) {
        if (str.equals("api")) {
            return C15352i.m69947EI();
        }
        return "https://" + C15090a.m68628Mo().m68645Z(str, null);
    }
}
