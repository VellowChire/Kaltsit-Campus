package com.smartdigimkt.p1308d0;

import com.smartdigimkt.p1316e1.InterfaceC17783a;
import com.smartdigimkt.p1396r1.C18670m1;
import com.smartdigimkt.p1396r1.InterfaceC18736v1;

/* JADX INFO: renamed from: com.smartdigimkt.d0.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C17637j implements InterfaceC17783a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17638k f65410a;

    public C17637j(AbstractC17638k abstractC17638k) {
        this.f65410a = abstractC17638k;
    }

    @Override // com.smartdigimkt.p1316e1.InterfaceC17783a
    /* JADX INFO: renamed from: a */
    public final boolean mo76610a() {
        InterfaceC18736v1 interfaceC18736v1;
        C18670m1 c18670m1 = (C18670m1) this.f65410a;
        if (c18670m1.f68646b.hasWindowFocus() && c18670m1.f68646b.isShown() && (interfaceC18736v1 = c18670m1.f68646b.f69148k) != null) {
            return interfaceC18736v1.mo76944a();
        }
        return false;
    }
}
