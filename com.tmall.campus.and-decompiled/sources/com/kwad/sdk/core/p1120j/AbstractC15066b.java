package com.kwad.sdk.core.p1120j;

/* JADX INFO: renamed from: com.kwad.sdk.core.j.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15066b implements InterfaceC15067c {
    private boolean bbU = false;
    private boolean aba = false;
    private boolean abb = false;

    /* JADX INFO: renamed from: aP */
    public abstract void mo59280aP();

    /* JADX INFO: renamed from: aQ */
    public abstract void mo59281aQ();

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        this.bbU = true;
        if (this.abb) {
            return;
        }
        mo59280aP();
        this.abb = true;
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        if (this.bbU && !this.aba) {
            mo59281aQ();
            this.aba = true;
        }
    }
}
