package com.smartdigimkt.p1341i1;

import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1439y1.InterfaceC19220c;
import com.smartdigimkt.sdk.basead.p1406ui.OwnNativeATView;

/* JADX INFO: renamed from: com.smartdigimkt.i1.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18041f implements InterfaceC19220c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18047l f66670a;

    public C18041f(AbstractC18047l abstractC18047l) {
        this.f66670a = abstractC18047l;
    }

    @Override // com.smartdigimkt.p1439y1.InterfaceC19220c
    /* JADX INFO: renamed from: a */
    public final C17639l mo77040a() {
        return this.f66670a.m77064a();
    }

    @Override // com.smartdigimkt.p1439y1.InterfaceC19220c
    /* JADX INFO: renamed from: b */
    public final C17628a mo77041b() {
        OwnNativeATView ownNativeATView = this.f66670a.f66683q;
        if (ownNativeATView != null) {
            return ownNativeATView.getAdClickRecord(13);
        }
        return null;
    }
}
