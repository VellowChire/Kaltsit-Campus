package com.smartdigimkt.p1407t;

import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.sdk.api.IExHandlerBaseAd;

/* JADX INFO: renamed from: com.smartdigimkt.t.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18922b implements IExHandlerBaseAd.DataFetchListener {

    /* JADX INFO: renamed from: a */
    public final AbstractC18074c f69924a;

    public AbstractC18922b(AbstractC18074c abstractC18074c) {
        this.f69924a = abstractC18074c;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd.DataFetchListener
    public final AbstractC18074c getBaseAdContent() {
        return this.f69924a;
    }
}
