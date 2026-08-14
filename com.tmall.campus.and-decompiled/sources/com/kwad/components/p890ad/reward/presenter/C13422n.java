package com.kwad.components.p890ad.reward.presenter;

import com.kwad.components.core.p1037t.C13971n;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.webview.tachikoma.p1044c.C14148r;
import com.kwad.components.p890ad.reward.C13261c;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13285m;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C13422n extends C13385b {

    /* JADX INFO: renamed from: kf */
    private C14012m f57380kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.n.2
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            try {
                super.onMediaPlayCompleted();
                C13422n.this.m61886iT();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    };

    /* JADX INFO: renamed from: kg */
    private final InterfaceC13285m f57381kg = new InterfaceC13285m() { // from class: com.kwad.components.ad.reward.presenter.n.3
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13285m
        /* JADX INFO: renamed from: a */
        public final void mo59986a(C14148r c14148r) {
            if (c14148r == null || c14148r.type != 1) {
                return;
            }
            C13422n.this.f57143uj.f56633sz.release();
            C13422n.this.f57143uj.m61086gW();
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.f56633sz.m61281a(this.f57380kf);
        C13261c.m60949gz().m60950a(this.f57381kg);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f57380kf);
        C13261c.m60949gz().m60951b(this.f57381kg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iT */
    public void m61886iT() {
        C13290g c13290g = this.f57143uj;
        if (C13971n.m64725e(c13290g.mAdTemplate, c13290g.f56624sT)) {
            C13290g c13290g2 = this.f57143uj;
            C13971n.m64726i(c13290g2.mContext, c13290g2.mAdTemplate);
        }
        if (!C13417i.m61878z(this.f57143uj)) {
            C13290g c13290g3 = this.f57143uj;
            if (!C13971n.m64725e(c13290g3.mAdTemplate, c13290g3.f56624sT)) {
                this.f57143uj.m61086gW();
                return;
            }
        }
        C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.n.1
            @Override // java.lang.Runnable
            public final void run() {
                C13422n.this.f57143uj.m61086gW();
            }
        }, 200L);
    }
}
