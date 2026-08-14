package com.kwad.components.p890ad.draw.presenter;

import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.sdk.C14385R;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13074a extends C13069a {

    /* JADX INFO: renamed from: dZ */
    private ComplianceTextView f55140dZ;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55140dZ = (ComplianceTextView) findViewById(C14385R.id.ksad_compliance_view);
    }

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f55140dZ.setVisibility(0);
        this.f55140dZ.setAdTemplate(this.f55094dQ.mAdTemplate);
    }
}
