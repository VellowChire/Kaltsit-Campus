package com.kwad.components.p890ad;

import com.kwad.sdk.C15337f;
import com.kwad.sdk.C15471n;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.components.AbstractC14514e;
import com.kwad.sdk.p1151g.InterfaceC15341a;

/* JADX INFO: renamed from: com.kwad.components.ad.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13038c extends AbstractC14514e {
    /* JADX INFO: renamed from: a */
    public final void m59044a(final InterfaceC15341a<Boolean> interfaceC15341a) {
        if (C15472o.m70427Gs().m70449GV()) {
            interfaceC15341a.accept(Boolean.TRUE);
        } else {
            C15337f.m69911a(new C15471n() { // from class: com.kwad.components.ad.c.1
                @Override // com.kwad.sdk.C15471n, com.kwad.sdk.InterfaceC15437m
                /* JADX INFO: renamed from: M */
                public final void mo59045M() {
                    interfaceC15341a.accept(Boolean.TRUE);
                }

                @Override // com.kwad.sdk.C15471n, com.kwad.sdk.InterfaceC15437m
                /* JADX INFO: renamed from: N */
                public final void mo59046N() {
                    interfaceC15341a.accept(Boolean.FALSE);
                }
            });
        }
    }
}
