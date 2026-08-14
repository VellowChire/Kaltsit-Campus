package com.kwad.components.p890ad.splashscreen.presenter.endcard;

import com.kwad.components.core.webview.tachikoma.p1046e.C14166c;
import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.components.p890ad.splashscreen.presenter.C13514e;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.endcard.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13519e extends C13514e {

    /* JADX INFO: renamed from: mU */
    private AbstractC14174g f57986mU = new AbstractC14174g() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.e.1
        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14169b
        /* JADX INFO: renamed from: x */
        public final void mo60054x(String str) {
            if ("tk_splash_end_card".equals(str)) {
                C13519e.this.m70402a(new C13518d(), true);
                C13519e.this.m70402a(new C13515a(), true);
                C13519e.this.m70402a(new C13516b(), true);
                C13519e.this.m70402a(new ViewOnClickListenerC13517c(), true);
            }
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14166c.m65255zG().m65256a(this.f57986mU);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14166c.m65255zG().m65257b(this.f57986mU);
    }
}
