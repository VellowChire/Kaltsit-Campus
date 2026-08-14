package com.smartdigimkt.p1368m4;

import com.smartdigimkt.p1374n4.C18348c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.m4.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18247e extends AbstractC18244b {
    public C18247e(C18348c c18348c) {
        super(c18348c);
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final Object mo76527a(Object obj) {
        AbstractC19029h.m77913a(this.f67806i, System.currentTimeMillis(), "app", (String) null);
        return obj;
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: b */
    public final void mo76530b(AdError adError) {
        AbstractC19029h.m77937a("app", adError.getCode(), adError.getMessage(), this.f67801d.mo76539k(), "", "", "");
    }
}
