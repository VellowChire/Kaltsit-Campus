package com.kwad.components.p890ad.reward.presenter.p962f;

import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.p890ad.reward.C13290g;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.f.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13408e implements C13290g.a {

    /* JADX INFO: renamed from: AX */
    private boolean f57290AX;

    /* JADX INFO: renamed from: AY */
    private boolean f57291AY;

    /* JADX INFO: renamed from: do */
    private C14059az f57292do;

    /* JADX INFO: renamed from: ku */
    private void m61807ku() {
        C14059az c14059az = this.f57292do;
        if (c14059az == null || !this.f57291AY) {
            return;
        }
        if (!this.f57290AX) {
            c14059az.m65092yx();
            this.f57292do.m65093yy();
            this.f57290AX = true;
            return;
        }
        c14059az.m65090yB();
    }

    /* JADX INFO: renamed from: b */
    public final void m61811b(C14059az c14059az) {
        this.f57292do = c14059az;
    }

    /* JADX INFO: renamed from: A */
    public final void m61808A(C13290g c13290g) {
        c13290g.m61053a(this);
    }

    /* JADX INFO: renamed from: B */
    public final void m61809B(C13290g c13290g) {
        C14059az c14059az = this.f57292do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f57292do.m65089yA();
        }
        c13290g.m61069b(this);
    }

    /* JADX INFO: renamed from: aE */
    public final void m61810aE() {
        m61807ku();
    }

    /* JADX INFO: renamed from: kv */
    public final void m61812kv() {
        C14059az c14059az = this.f57292do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f57292do.m65089yA();
        }
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hp */
    public final void mo61108hp() {
        this.f57291AY = true;
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hq */
    public final void mo61109hq() {
        this.f57291AY = true;
        m61807ku();
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hr */
    public final void mo61110hr() {
        this.f57291AY = false;
        C14059az c14059az = this.f57292do;
        if (c14059az != null) {
            c14059az.m65091yC();
        }
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hs */
    public final void mo61111hs() {
        this.f57291AY = false;
    }
}
