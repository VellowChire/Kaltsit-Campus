package com.kwad.components.p890ad.reward.presenter;

import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13385b extends Presenter {
    public AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: uj */
    public C13290g f57143uj;

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        C13290g c13290g = (C13290g) m70400SB();
        this.f57143uj = c13290g;
        this.mAdTemplate = c13290g.mAdTemplate;
    }

    /* JADX INFO: renamed from: iM */
    public final void m61537iM() {
        this.f57143uj.m63964iM();
    }

    /* JADX INFO: renamed from: iN */
    public final boolean m61538iN() {
        return C15132a.m68880bj(C15136e.m69168eO(this.f57143uj.mAdTemplate));
    }
}
