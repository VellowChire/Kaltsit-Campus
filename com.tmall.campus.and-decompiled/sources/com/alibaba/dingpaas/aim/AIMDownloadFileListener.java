package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSError;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMDownloadFileListener {
    void onCreate(String str);

    void onFailure(DPSError dPSError);

    void onProgress(long j, long j2);

    void onStart();

    void onSuccess(String str);
}
