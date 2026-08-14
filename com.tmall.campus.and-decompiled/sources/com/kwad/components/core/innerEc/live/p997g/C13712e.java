package com.kwad.components.core.innerEc.live.p997g;

import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCShopEntranceControl;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.g.e */
/* JADX INFO: loaded from: classes5.dex */
public class C13712e extends AbstractC13708a<PbSCShopEntranceControl> {
    @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo63565g(PbSCShopEntranceControl pbSCShopEntranceControl) {
    }

    @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ PbSCShopEntranceControl mo63746e(byte[] bArr) {
        return m63752i(bArr);
    }

    /* JADX INFO: renamed from: i */
    private static PbSCShopEntranceControl m63752i(byte[] bArr) {
        return (PbSCShopEntranceControl) C13637f.m63462ri().parseFrom(bArr, PbSCShopEntranceControl.class);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public int getPayloadType() {
        return C13637f.m63462ri().getPbPayloadType().getScShopEntranceControl();
    }
}
