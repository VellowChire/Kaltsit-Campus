package com.kwad.sdk.core.download.p1111a;

import com.kwad.sdk.api.KsAppDownloadListener;

/* JADX INFO: renamed from: com.kwad.sdk.core.download.a.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15004a implements KsAppDownloadListener {
    public String downloadId;

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadStarted() {
    }

    public void onPaused(int i) {
    }

    public AbstractC15004a() {
    }

    public AbstractC15004a(String str) {
        this.downloadId = str;
    }

    /* JADX INFO: renamed from: qo */
    public final String m68357qo() {
        return this.downloadId;
    }
}
