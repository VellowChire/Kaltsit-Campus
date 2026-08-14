package com.kwad.components.core.webview.tachikoma.p1042a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.jshandler.C14063bc;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.components.InterfaceC14524o;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.webview.C15229b;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14101e {
    private KsAppDownloadListener aph;

    @Nullable
    private KsAppDownloadListener arC;

    @NonNull
    private InterfaceC14524o asY;

    /* JADX INFO: renamed from: fi */
    private C15229b f59490fi;
    private C13609d mApkDownloadHelper;

    public C14101e(C13609d c13609d, C15229b c15229b, @NonNull InterfaceC14524o interfaceC14524o) {
        this.f59490fi = c15229b;
        this.mApkDownloadHelper = c13609d;
        this.asY = interfaceC14524o;
        if (c13609d != null) {
            KsAppDownloadListener ksAppDownloadListener = this.aph;
            if (ksAppDownloadListener == null) {
                KsAppDownloadListener ksAppDownloadListenerM65170yr = m65170yr();
                this.aph = ksAppDownloadListenerM65170yr;
                this.mApkDownloadHelper.m63299b(ksAppDownloadListenerM65170yr);
                return;
            }
            c13609d.m63304d(ksAppDownloadListener);
        }
    }

    /* JADX INFO: renamed from: yr */
    private KsAppDownloadListener m65170yr() {
        return new AbstractC15004a() { // from class: com.kwad.components.core.webview.tachikoma.a.e.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                C14101e.this.m65168a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                C14101e.this.m65168a(2, (i * 1.0f) / 100.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                C14101e.this.m65168a(5, 1.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                C14101e.this.m65168a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                C14101e.this.m65168a(6, 1.0f);
                if (C14101e.this.arC != null) {
                    C14101e.this.arC.onInstalled();
                }
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i) {
                C14101e.this.m65168a(3, (i * 1.0f) / 100.0f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65168a(int i, float f) {
        C14063bc.a aVar = new C14063bc.a();
        aVar.arE = f;
        aVar.status = i;
        aVar.totalBytes = C15136e.m69168eO(this.f59490fi.getAdTemplate()).totalBytes;
        long j = C15136e.m69168eO(this.f59490fi.getAdTemplate()).soFarBytes;
        aVar.soFarBytes = j;
        long j2 = aVar.totalBytes;
        if (j2 > 0) {
            aVar.arF = (j * 1.0f) / j2;
        } else {
            aVar.arF = 0.0f;
        }
        this.asY.setDownloadProgress(aVar.toJson().toString());
    }
}
