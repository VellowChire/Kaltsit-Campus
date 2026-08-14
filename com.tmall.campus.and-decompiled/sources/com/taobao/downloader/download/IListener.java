package com.taobao.downloader.download;

import com.taobao.downloader.request.task.SingleTask;

/* JADX INFO: loaded from: classes6.dex */
public interface IListener {
    void onProgress(long j);

    void onResult(SingleTask singleTask);
}
