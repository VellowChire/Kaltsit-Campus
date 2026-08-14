package com.kwad.components.core.innerEc.live.p989b.p992c;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.live.config.C13687b;
import com.kwad.components.core.innerEc.live.config.InterfaceC13686a;
import com.kwad.components.core.innerEc.live.config.net.C13694g;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13661a;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;
import com.kwad.components.core.innerEc.live.p995e.C13700b;
import com.kwad.components.core.innerEc.live.p995e.InterfaceC13701c;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ILiveLongConnection;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13665b extends C13661a {

    /* JADX INFO: renamed from: UH */
    private ILiveLongConnection f58906UH;

    /* JADX INFO: renamed from: UV */
    private C13687b f58907UV;

    /* JADX INFO: renamed from: UX */
    private C13700b f58909UX;

    /* JADX INFO: renamed from: UW */
    private boolean f58908UW = false;

    /* JADX INFO: renamed from: UY */
    private final InterfaceC13686a f58910UY = new InterfaceC13686a() { // from class: com.kwad.components.core.innerEc.live.b.c.b.2
        @Override // com.kwad.components.core.innerEc.live.config.InterfaceC13686a
        /* JADX INFO: renamed from: a */
        public final void mo63512a(@NonNull C13694g c13694g) {
        }

        @Override // com.kwad.components.core.innerEc.live.config.InterfaceC13686a
        /* JADX INFO: renamed from: b */
        public final void mo63513b(@NonNull C13694g c13694g) {
            C13665b.this.m63509rO();
        }
    };

    @Override // com.kwad.components.core.innerEc.live.p989b.p990a.C13661a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13662b c13662b = this.f58883Ub;
        this.f58906UH = c13662b.f58893UH;
        this.f58907UV = c13662b.f58891UF;
        m63506rL();
        this.f58907UV.m63723a(this.f58910UY);
        m63507rM();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        m63508rN();
        this.f58907UV.m63724b(this.f58910UY);
        m63503aK("onUnbind");
    }

    /* JADX INFO: renamed from: rL */
    private void m63506rL() {
        this.f58909UX = new C13700b(this.f58906UH, new InterfaceC13701c() { // from class: com.kwad.components.core.innerEc.live.b.c.b.1
            @Override // com.kwad.components.core.innerEc.live.p995e.InterfaceC13701c
            /* JADX INFO: renamed from: a */
            public final void mo63510a(ServerException serverException) {
                C13665b.this.f58883Ub.f58895UJ.m63694h(serverException);
            }

            @Override // com.kwad.components.core.innerEc.live.p995e.InterfaceC13701c
            /* JADX INFO: renamed from: rP */
            public final boolean mo63511rP() {
                return C13665b.this.f58883Ub.f58888UC.isAdded();
            }
        });
    }

    /* JADX INFO: renamed from: rM */
    private void m63507rM() {
        ILiveLongConnection iLiveLongConnection = this.f58906UH;
        if (iLiveLongConnection != null) {
            iLiveLongConnection.attached();
        }
    }

    /* JADX INFO: renamed from: rN */
    private void m63508rN() {
        ILiveLongConnection iLiveLongConnection = this.f58906UH;
        if (iLiveLongConnection != null) {
            iLiveLongConnection.detached();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: rO */
    public void m63509rO() {
        ILiveLongConnection iLiveLongConnection = this.f58906UH;
        if (iLiveLongConnection != null) {
            iLiveLongConnection.resume();
            this.f58908UW = false;
        }
    }

    /* JADX INFO: renamed from: aK */
    private void m63503aK(String str) {
        if (this.f58908UW) {
            return;
        }
        this.f58908UW = true;
        C14994c.m68254i("LiveAudienceLongConnectionPresenter", "destroyConnection , reason" + str);
        ILiveLongConnection iLiveLongConnection = this.f58906UH;
        if (iLiveLongConnection != null) {
            iLiveLongConnection.release();
        }
        C13700b c13700b = this.f58909UX;
        if (c13700b != null) {
            c13700b.destroy();
        }
    }
}
