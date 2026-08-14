package com.kwad.components.p890ad.reward.presenter;

import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.sdk.C14385R;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13391d extends C13385b {

    /* JADX INFO: renamed from: dZ */
    private ComplianceTextView f57176dZ;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57176dZ = (ComplianceTextView) findViewById(C14385R.id.ksad_compliance_view);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57176dZ.setVisibility(0);
        this.f57176dZ.setAdTemplate(this.f57143uj.mAdTemplate);
    }
}
