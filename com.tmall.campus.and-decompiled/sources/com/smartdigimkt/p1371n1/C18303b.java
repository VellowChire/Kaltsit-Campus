package com.smartdigimkt.p1371n1;

import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1320e5.C17808j;
import com.smartdigimkt.p1359l1.InterfaceC18169f;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1443z.InterfaceC19280p;

/* JADX INFO: renamed from: com.smartdigimkt.n1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18303b implements InterfaceC19280p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC18169f f67880a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18305d f67881b;

    public C18303b(AbstractC18305d abstractC18305d, C17808j c17808j) {
        this.f67881b = abstractC18305d;
        this.f67880a = c17808j;
    }

    @Override // com.smartdigimkt.p1443z.InterfaceC19280p
    /* JADX INFO: renamed from: a */
    public final void mo76922a() {
        C17795b c17795bM78226e = C19229g.m78213f().m78226e();
        if (c17795bM78226e != null && c17795bM78226e.m76780a()) {
            AbstractC18305d abstractC18305d = this.f67881b;
            c17795bM78226e.fillDataFetchStatus(abstractC18305d.f67884a, abstractC18305d.f67888e, abstractC18305d.f67885b);
        }
        InterfaceC18169f interfaceC18169f = this.f67880a;
        if (interfaceC18169f != null) {
            interfaceC18169f.mo76786b();
        }
    }

    @Override // com.smartdigimkt.p1443z.InterfaceC19280p
    /* JADX INFO: renamed from: a */
    public final void mo76923a(C17633f c17633f) {
        InterfaceC18169f interfaceC18169f = this.f67880a;
        if (interfaceC18169f != null) {
            interfaceC18169f.mo76785a(c17633f);
        }
    }
}
