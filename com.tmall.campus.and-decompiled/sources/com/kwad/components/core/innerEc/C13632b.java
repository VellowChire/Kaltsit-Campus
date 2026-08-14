package com.kwad.components.core.innerEc;

import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.core.request.model.C15130g;
import com.taobao.accs.common.Constants;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13632b extends AbstractC15084d {
    public C13632b(String str, String str2) {
        C15130g c15130gM68767Nw = C15130g.m68767Nw();
        c15130gM68767Nw.m68769fj(str);
        c15130gM68767Nw.m68771fl(str2);
        putBody(Constants.KEY_USER_ID, c15130gM68767Nw);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69965Fa();
    }
}
