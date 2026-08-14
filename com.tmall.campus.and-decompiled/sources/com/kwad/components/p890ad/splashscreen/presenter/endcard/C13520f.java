package com.kwad.components.p890ad.splashscreen.presenter.endcard;

import com.kwad.components.p890ad.splashscreen.InterfaceC13499f;
import com.kwad.components.p890ad.splashscreen.presenter.C13514e;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.endcard.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13520f extends C13514e {

    /* JADX INFO: renamed from: JZ */
    InterfaceC13499f f57988JZ = new InterfaceC13499f() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.f.1
        @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13499f
        /* JADX INFO: renamed from: lY */
        public final void mo62318lY() {
            C13520f.this.f57954HC.mAdTemplate.isEndCardPage = true;
            C13520f.this.m70402a(new C13519e(), true);
            C13520f.this.m70402a(new C13522h(), true);
        }
    };

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57954HC.m62330a(this.f57988JZ);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57954HC.m62336b(this.f57988JZ);
    }
}
