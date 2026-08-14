package com.p1574uc.webview.internal.android;

import android.webkit.DownloadListener;

/* JADX INFO: renamed from: com.uc.webview.internal.android.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23748a implements DownloadListener {

    /* JADX INFO: renamed from: a */
    private com.p1574uc.webview.export.DownloadListener f74277a;

    public C23748a(com.p1574uc.webview.export.DownloadListener downloadListener) {
        this.f74277a = downloadListener;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        com.p1574uc.webview.export.DownloadListener downloadListener = this.f74277a;
        if (downloadListener != null) {
            downloadListener.onDownloadStart(str, str2, str3, str4, j);
        }
    }
}
