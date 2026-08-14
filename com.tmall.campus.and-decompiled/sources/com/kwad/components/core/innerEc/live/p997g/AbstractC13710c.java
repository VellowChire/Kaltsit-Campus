package com.kwad.components.core.innerEc.live.p997g;

import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCFeedPush;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.g.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13710c extends AbstractC13708a<PbSCFeedPush> {
    @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ PbSCFeedPush mo63746e(byte[] bArr) {
        return m63748g(bArr);
    }

    /* JADX INFO: renamed from: g */
    private static PbSCFeedPush m63748g(byte[] bArr) {
        return (PbSCFeedPush) C13637f.m63462ri().parseFrom(bArr, PbSCFeedPush.class);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public int getPayloadType() {
        return C13637f.m63462ri().getPbPayloadType().getScFeedPush();
    }
}
