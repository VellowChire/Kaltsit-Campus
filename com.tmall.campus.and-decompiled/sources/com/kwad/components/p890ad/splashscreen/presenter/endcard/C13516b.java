package com.kwad.components.p890ad.splashscreen.presenter.endcard;

import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.components.p890ad.splashscreen.presenter.C13514e;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.endcard.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13516b extends C13514e {

    /* JADX INFO: renamed from: dZ */
    private ComplianceTextView f57971dZ;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m62469nl();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }

    /* JADX INFO: renamed from: nl */
    private void m62469nl() {
        if (C15132a.m68812aV(C15136e.m69168eO(this.f57954HC.mAdTemplate))) {
            ComplianceTextView complianceTextView = (ComplianceTextView) findViewById(C14385R.id.ksad_compliance_splash_endcard);
            this.f57971dZ = complianceTextView;
            complianceTextView.setBackgroundColor(0);
            this.f57971dZ.setVisibility(0);
            this.f57971dZ.setAdTemplate(this.f57954HC.mAdTemplate);
        }
    }
}
