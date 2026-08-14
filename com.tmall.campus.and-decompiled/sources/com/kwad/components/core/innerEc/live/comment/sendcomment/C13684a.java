package com.kwad.components.core.innerEc.live.comment.sendcomment;

import com.kwad.components.core.innerEc.live.base.C13675b;
import com.kwad.components.core.innerEc.p987b.AbstractC13633a;
import com.kwad.sdk.C15352i;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.comment.sendcomment.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13684a extends AbstractC13633a {
    public C13684a(C13675b c13675b, Map<String, String> map) {
        super(map);
        putBody("liveParam", c13675b);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69973Fi();
    }
}
