package com.kwad.components.p890ad.splashscreen.presenter;

import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.components.p890ad.splashscreen.p970e.C13497c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15136e;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13523f extends C13514e {

    /* JADX INFO: renamed from: dZ */
    private ComplianceTextView f57995dZ;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        ComplianceTextView complianceTextView = (ComplianceTextView) findViewById(C13497c.m62315A(C15136e.m69168eO(this.f57954HC.mAdTemplate)) ? C14385R.id.ksad_compliance_right_view : C14385R.id.ksad_compliance_left_view);
        this.f57995dZ = complianceTextView;
        complianceTextView.setBackgroundColor(0);
        this.f57995dZ.setVisibility(0);
        this.f57995dZ.setAdTemplate(this.f57954HC.mAdTemplate);
    }
}
