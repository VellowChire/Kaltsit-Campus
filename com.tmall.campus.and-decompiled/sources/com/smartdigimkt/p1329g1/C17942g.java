package com.smartdigimkt.p1329g1;

import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1443z.InterfaceC19280p;

/* JADX INFO: renamed from: com.smartdigimkt.g1.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17942g implements InterfaceC19280p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18016a f66437a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC17943h f66438b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18073b f66439c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17944i f66440d;

    public C17942g(C17944i c17944i, C18016a c18016a, InterfaceC17943h interfaceC17943h, C18073b c18073b) {
        this.f66440d = c17944i;
        this.f66437a = c18016a;
        this.f66438b = interfaceC17943h;
        this.f66439c = c18073b;
    }

    @Override // com.smartdigimkt.p1443z.InterfaceC19280p
    /* JADX INFO: renamed from: a */
    public final void mo76922a() {
        this.f66440d.f66443b.put(this.f66437a.f66588a + this.f66437a.f66596i, Boolean.FALSE);
        InterfaceC17943h interfaceC17943h = this.f66438b;
        if (interfaceC17943h != null) {
            interfaceC17943h.mo76826a(this.f66439c);
        }
    }

    @Override // com.smartdigimkt.p1443z.InterfaceC19280p
    /* JADX INFO: renamed from: a */
    public final void mo76923a(C17633f c17633f) {
        this.f66440d.f66443b.put(this.f66437a.f66588a + this.f66437a.f66596i, Boolean.FALSE);
        InterfaceC17943h interfaceC17943h = this.f66438b;
        if (interfaceC17943h != null) {
            interfaceC17943h.mo76827a(this.f66439c, c17633f);
        }
    }
}
