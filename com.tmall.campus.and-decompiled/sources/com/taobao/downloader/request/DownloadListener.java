package com.taobao.downloader.request;

/* JADX INFO: loaded from: classes6.dex */
public interface DownloadListener {

    public interface NetworkLimitCallback {
    }

    void onDownloadError(String str, int i, String str2);

    void onDownloadFinish(String str, String str2);

    void onDownloadProgress(int i);

    void onFinish(boolean z);
}
