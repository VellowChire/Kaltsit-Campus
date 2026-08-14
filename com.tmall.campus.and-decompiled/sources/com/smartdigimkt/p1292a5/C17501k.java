package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1419v.AbstractC19057f;
import com.smartdigimkt.sdk.api.format.SDMAd;
import com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo;
import com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.a5.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C17501k implements SDMAd {

    /* JADX INFO: renamed from: a */
    public final AbstractC17852f f65040a;

    public C17501k(AbstractC17852f abstractC17852f) {
        this.f65040a = abstractC17852f;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAd
    public final SDMAdEcpmInfo getEcpmInfo() {
        return new C17499i(this.f65040a);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAd
    public final Map getExtraInfo() {
        AbstractC17852f abstractC17852f = this.f65040a;
        if (abstractC17852f != null) {
            return AbstractC19057f.m77971a(abstractC17852f.f66030e);
        }
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAd
    public final SDMAdPlaceInfo getPlaceInfo() {
        return new C17500j(this.f65040a);
    }
}
