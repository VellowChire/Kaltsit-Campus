package com.kwad.components.p890ad.splashscreen.p970e;

import android.text.TextUtils;
import com.kwad.components.p890ad.splashscreen.C13492d;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.e.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13495a extends AbstractC15004a {
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: k */
    public abstract void mo62306k(int i, String str);

    public AbstractC13495a(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onIdle() {
        m62305j(0, 0);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onProgressUpdate(int i) {
        m62305j(2, i);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFinished() {
        m62305j(8, 0);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFailed() {
        m62305j(7, 0);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onInstalled() {
        m62305j(12, 0);
    }

    @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
    public final void onPaused(int i) {
        m62305j(4, i);
    }

    /* JADX INFO: renamed from: j */
    private void m62305j(int i, int i2) {
        String strM62289a = C13492d.m62289a(this.mAdTemplate, this.mAdInfo, i, i2);
        if (TextUtils.isEmpty(strM62289a)) {
            return;
        }
        mo62306k(i, strM62289a);
    }
}
