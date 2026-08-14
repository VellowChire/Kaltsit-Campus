package com.kwad.components.core.offline.p1016b.p1017a;

import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.offline.api.core.adInnerEc.IFullLive;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IHostLivePlayer;
import com.kwad.sdk.core.p1106c.C14962b;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13794g implements IFullLive {
    @Override // com.kwad.components.offline.api.core.adInnerEc.IFullLive
    public final IHostLivePlayer getAdLivePlayModule(String str) {
        return C13637f.m63449a(C14962b.m68046LW().getApplication(), str);
    }
}
