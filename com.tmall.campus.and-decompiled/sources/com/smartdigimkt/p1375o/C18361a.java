package com.smartdigimkt.p1375o;

import com.smartdigimkt.p1363m.InterfaceC18194a;
import com.smartdigimkt.p1417u3.AbstractC19029h;

/* JADX INFO: renamed from: com.smartdigimkt.o.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18361a implements InterfaceC18194a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC18194a f68036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18362b f68037b;

    public C18361a(C18362b c18362b, InterfaceC18194a interfaceC18194a) {
        this.f68037b = c18362b;
        this.f68036a = interfaceC18194a;
    }

    @Override // com.smartdigimkt.p1363m.InterfaceC18194a
    /* JADX INFO: renamed from: a */
    public final void mo77270a(String str, boolean z) {
        String str2 = this.f68037b.f68038a;
        InterfaceC18194a interfaceC18194a = this.f68036a;
        if (interfaceC18194a != null) {
            interfaceC18194a.mo77270a(str, z);
        }
        AbstractC19029h.m77933a(str, "");
    }

    @Override // com.smartdigimkt.p1363m.InterfaceC18194a
    /* JADX INFO: renamed from: a */
    public final void mo77269a(String str) {
        String str2 = this.f68037b.f68038a;
        InterfaceC18194a interfaceC18194a = this.f68036a;
        if (interfaceC18194a != null) {
            interfaceC18194a.mo77269a(str);
        }
        AbstractC19029h.m77933a("", str);
    }
}
