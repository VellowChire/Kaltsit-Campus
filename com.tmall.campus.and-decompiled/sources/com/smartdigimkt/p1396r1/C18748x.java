package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1407t.AbstractC18922b;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C18748x extends AbstractC18922b {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseATView f68743b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18748x(BaseATView baseATView, AbstractC18074c abstractC18074c) {
        super(abstractC18074c);
        this.f68743b = baseATView;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd.DataFetchListener
    public final void onStatusChanged(int i, String str) {
        if (i != 2) {
            return;
        }
        this.f68743b.mo77722a(131);
    }
}
