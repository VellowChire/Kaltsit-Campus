package com.kwad.sdk;

import com.kwad.sdk.p1151g.InterfaceC15341a;

/* JADX INFO: renamed from: com.kwad.sdk.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C15340g {
    private volatile boolean aFV = false;
    private InterfaceC15341a aFW;

    /* JADX INFO: renamed from: aj */
    public static C15340g m69936aj(final long j) {
        return m69940f(new InterfaceC15341a() { // from class: com.kwad.sdk.g.1
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final void accept(Object obj) {
                C15477p.m70460ap(j);
            }
        });
    }

    /* JADX INFO: renamed from: ak */
    public static C15340g m69937ak(final long j) {
        return m69940f(new InterfaceC15341a() { // from class: com.kwad.sdk.g.2
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final void accept(Object obj) {
                C15477p.m70461aq(j);
            }
        });
    }

    /* JADX INFO: renamed from: al */
    public static C15340g m69938al(final long j) {
        return m69940f(new InterfaceC15341a() { // from class: com.kwad.sdk.g.3
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final void accept(Object obj) {
                C15477p.m70464at(j);
            }
        });
    }

    /* JADX INFO: renamed from: am */
    public static C15340g m69939am(final long j) {
        return m69940f(new InterfaceC15341a() { // from class: com.kwad.sdk.g.4
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final void accept(Object obj) {
                C15477p.m70465au(j);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private static C15340g m69940f(InterfaceC15341a interfaceC15341a) {
        return new C15340g(interfaceC15341a);
    }

    private C15340g(InterfaceC15341a interfaceC15341a) {
        this.aFW = interfaceC15341a;
    }

    public final synchronized void report() {
        if (this.aFW != null && !this.aFV) {
            this.aFW.accept(null);
            this.aFV = true;
        }
    }
}
