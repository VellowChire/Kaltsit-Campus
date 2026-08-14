package com.kwad.components.core.innerEc.live.p989b.p992c;

import com.kwad.components.core.innerEc.live.config.C13687b;
import com.kwad.components.core.innerEc.live.end.InterfaceC13703a;
import com.kwad.components.core.innerEc.live.end.InterfaceC13705c;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13661a;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.c.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13672i extends C13661a {

    /* JADX INFO: renamed from: UF */
    private C13687b f59057UF;

    /* JADX INFO: renamed from: UG */
    private InterfaceC13703a f59058UG;

    /* JADX INFO: renamed from: WW */
    private boolean f59059WW;

    /* JADX INFO: renamed from: Wb */
    private final InterfaceC13705c f59060Wb = new InterfaceC13705c() { // from class: com.kwad.components.core.innerEc.live.b.c.i.1
        @Override // com.kwad.components.core.innerEc.live.end.InterfaceC13705c
        /* JADX INFO: renamed from: sg */
        public final void mo63603sg() {
        }
    };

    @Override // com.kwad.components.core.innerEc.live.p989b.p990a.C13661a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13662b c13662b = this.f58883Ub;
        C13687b c13687b = c13662b.f58891UF;
        this.f59057UF = c13687b;
        c13687b.m63722a(c13662b);
        InterfaceC13703a interfaceC13703a = this.f58883Ub.f58892UG;
        this.f59058UG = interfaceC13703a;
        interfaceC13703a.mo63743a(this.f59060Wb);
        m63672sA();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f59058UG.mo63744b(this.f59060Wb);
    }

    /* JADX INFO: renamed from: sA */
    private void m63672sA() {
        if (this.f59059WW) {
            return;
        }
        InterfaceC13703a interfaceC13703a = this.f59058UG;
        if (interfaceC13703a == null || !interfaceC13703a.mo63745sD()) {
            this.f59059WW = true;
            m63671rE();
        }
    }

    /* JADX INFO: renamed from: rE */
    private void m63671rE() {
        this.f59057UF.m63725rE();
    }
}
