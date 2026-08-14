package com.kwad.components.p890ad.splashscreen.presenter;

import android.content.Context;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15626n;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C13540s extends C13514e {

    /* JADX INFO: renamed from: Jh */
    private AbstractC15004a f58230Jh;

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AbstractC15004a abstractC15004a = new AbstractC15004a() { // from class: com.kwad.components.ad.splashscreen.presenter.s.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a, com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadStarted() {
                String str;
                super.onDownloadStarted();
                Context context = C13540s.this.getContext();
                if (context != null) {
                    String strM71400da = C15626n.m71400da(context);
                    if (strM71400da == null) {
                        str = "已开始下载";
                    } else {
                        str = strM71400da + ":已开始下载";
                    }
                    C15550ae.m70825V(context, str);
                }
            }
        };
        this.f58230Jh = abstractC15004a;
        this.f57954HC.mApkDownloadHelper.m63299b(abstractC15004a);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        AbstractC15004a abstractC15004a = this.f58230Jh;
        if (abstractC15004a != null) {
            this.f57954HC.mApkDownloadHelper.m63302c(abstractC15004a);
        }
    }
}
