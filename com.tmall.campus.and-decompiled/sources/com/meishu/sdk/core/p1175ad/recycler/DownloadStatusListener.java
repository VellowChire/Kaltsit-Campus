package com.meishu.sdk.core.p1175ad.recycler;

/* JADX INFO: loaded from: classes5.dex */
public interface DownloadStatusListener {
    void onDownloadError(String str);

    void onDownloadFinish();

    void onDownloadProgress(int i);

    void onDownloadStart();

    void onInstallStart();

    void onInstallSuccess();
}
