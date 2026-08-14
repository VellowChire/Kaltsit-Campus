package com.ubixnow.adtype.nativead.api;

/* JADX INFO: loaded from: classes7.dex */
public interface UMNNativeApkDownloadListener {
    void onDownloadFailed();

    void onDownloadFinished();

    void onPaused(int i);

    void onProgressUpdate(int i);
}
