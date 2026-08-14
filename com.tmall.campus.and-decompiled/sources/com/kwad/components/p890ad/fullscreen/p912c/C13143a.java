package com.kwad.components.p890ad.fullscreen.p912c;

import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.webview.tachikoma.p1044c.C14148r;
import com.kwad.components.p890ad.reward.C13261c;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13285m;
import com.kwad.components.p890ad.reward.presenter.C13385b;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13143a extends C13385b {

    /* JADX INFO: renamed from: kf */
    private C14012m f55686kf = new C14012m() { // from class: com.kwad.components.ad.fullscreen.c.a.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            C13143a.this.f57143uj.m61086gW();
        }
    };

    /* JADX INFO: renamed from: kg */
    private final InterfaceC13285m f55687kg = new InterfaceC13285m() { // from class: com.kwad.components.ad.fullscreen.c.a.2
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13285m
        /* JADX INFO: renamed from: a */
        public final void mo59986a(C14148r c14148r) {
            if (c14148r == null || c14148r.type != 1) {
                return;
            }
            C13143a.this.f57143uj.f56633sz.release();
            C13143a.this.f57143uj.m61086gW();
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.f56633sz.m61281a(this.f55686kf);
        C13261c.m60949gz().m60950a(this.f55687kg);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f55686kf);
        C13261c.m60949gz().m60951b(this.f55687kg);
    }
}
