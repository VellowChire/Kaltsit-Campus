package com.kwad.components.core.innerEc.live.p997g;

import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCActivityLiveInfo;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.g.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13709b extends AbstractC13708a<PbSCActivityLiveInfo> {
    @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ PbSCActivityLiveInfo mo63746e(byte[] bArr) {
        return m63747f(bArr);
    }

    /* JADX INFO: renamed from: f */
    private static PbSCActivityLiveInfo m63747f(byte[] bArr) {
        return (PbSCActivityLiveInfo) C13637f.m63462ri().parseFrom(bArr, PbSCActivityLiveInfo.class);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public int getPayloadType() {
        return C13637f.m63462ri().getPbPayloadType().getScActivityLiveInfo();
    }
}
