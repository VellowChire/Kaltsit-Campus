package com.smartdigimkt.p1315e0;

import com.smartdigimkt.p1420v0.C19094n;
import com.smartdigimkt.p1420v0.InterfaceC19087g;

/* JADX INFO: renamed from: com.smartdigimkt.e0.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17751e implements InterfaceC19087g {

    /* JADX INFO: renamed from: a */
    public final C19094n f65663a = new C19094n();

    /* JADX INFO: renamed from: b */
    public final InterfaceC17749d f65664b;

    /* JADX INFO: renamed from: c */
    public AbstractC17743a f65665c;

    /* JADX INFO: renamed from: d */
    public InterfaceC19087g f65666d;

    public C17751e(InterfaceC17749d interfaceC17749d) {
        this.f65664b = interfaceC17749d;
    }

    @Override // com.smartdigimkt.p1420v0.InterfaceC19087g
    /* JADX INFO: renamed from: a */
    public final C17744a0 mo76659a(C17744a0 c17744a0) {
        InterfaceC19087g interfaceC19087g = this.f65666d;
        if (interfaceC19087g != null) {
            c17744a0 = interfaceC19087g.mo76659a(c17744a0);
        }
        this.f65663a.mo76659a(c17744a0);
        ((C17772p) this.f65664b).m76721a(c17744a0);
        return c17744a0;
    }

    @Override // com.smartdigimkt.p1420v0.InterfaceC19087g
    /* JADX INFO: renamed from: b */
    public final long mo76660b() {
        AbstractC17743a abstractC17743a = this.f65665c;
        return (abstractC17743a == null || abstractC17743a.mo76639d() || (!this.f65665c.mo76640e() && this.f65665c.f65645g)) ? this.f65663a.mo76660b() : this.f65666d.mo76660b();
    }

    @Override // com.smartdigimkt.p1420v0.InterfaceC19087g
    /* JADX INFO: renamed from: a */
    public final C17744a0 mo76658a() {
        InterfaceC19087g interfaceC19087g = this.f65666d;
        return interfaceC19087g != null ? interfaceC19087g.mo76658a() : this.f65663a.f70359e;
    }
}
