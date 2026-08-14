package com.kwad.components.p890ad.reward.presenter;

import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C13418j extends C13385b {
    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        try {
            this.f57143uj.f56633sz.m61285lo();
        } catch (Throwable th) {
            C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.j.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    ServiceProvider.reportSdkCaughtException(th);
                    C13418j.this.m61537iM();
                }
            });
        }
    }
}
