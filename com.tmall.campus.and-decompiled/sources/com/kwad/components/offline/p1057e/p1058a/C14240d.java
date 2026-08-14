package com.kwad.components.offline.p1057e.p1058a;

import com.kwad.components.offline.api.p1051tk.IOfflineApkLoadStatusListener;
import com.kwad.components.offline.api.p1051tk.IOfflineApkLoader;
import com.kwad.sdk.components.InterfaceC14518i;
import com.kwad.sdk.components.InterfaceC14519j;

/* JADX INFO: renamed from: com.kwad.components.offline.e.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14240d implements IOfflineApkLoader {
    InterfaceC14519j ayr;

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void clearFileCache() {
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void uninstallApp() {
    }

    public C14240d(InterfaceC14519j interfaceC14519j) {
        this.ayr = interfaceC14519j;
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void setCustomReportParam(String str) {
        this.ayr.setCustomReportParam(str);
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void addLoadStatusListener(final IOfflineApkLoadStatusListener iOfflineApkLoadStatusListener) {
        this.ayr.mo65387a(new InterfaceC14518i() { // from class: com.kwad.components.offline.e.a.d.1
            @Override // com.kwad.sdk.components.InterfaceC14518i
            public final void onIdle() {
                iOfflineApkLoadStatusListener.onIdle();
            }

            @Override // com.kwad.sdk.components.InterfaceC14518i
            public final void onDownloadStarted() {
                iOfflineApkLoadStatusListener.onDownloadStarted();
            }

            @Override // com.kwad.sdk.components.InterfaceC14518i
            public final void onProgressUpdate(int i, long j, long j2) {
                iOfflineApkLoadStatusListener.onProgressUpdate(i, j, j2);
            }

            @Override // com.kwad.sdk.components.InterfaceC14518i
            public final void onDownloadFinished() {
                iOfflineApkLoadStatusListener.onDownloadFinished();
            }

            @Override // com.kwad.sdk.components.InterfaceC14518i
            public final void onInstalled() {
                iOfflineApkLoadStatusListener.onInstalled();
            }

            @Override // com.kwad.sdk.components.InterfaceC14518i
            public final void onDownloadFailed() {
                iOfflineApkLoadStatusListener.onDownloadFailed();
            }

            @Override // com.kwad.sdk.components.InterfaceC14518i
            public final void onPaused(int i, long j, long j2) {
                iOfflineApkLoadStatusListener.onPaused(i, j, j2);
            }
        });
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void startDownload() {
        this.ayr.startDownload();
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void pauseDownload() {
        this.ayr.pauseDownload();
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void resumeDownload() {
        this.ayr.resumeDownload();
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void stopDownload() {
        this.ayr.stopDownload();
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void cancelDownload() {
        this.ayr.cancelDownload();
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void installApp() {
        this.ayr.installApp();
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoader
    public final void openApp() {
        this.ayr.openApp();
    }
}
