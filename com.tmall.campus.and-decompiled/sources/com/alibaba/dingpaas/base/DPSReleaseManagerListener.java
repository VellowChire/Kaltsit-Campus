package com.alibaba.dingpaas.base;

/* JADX INFO: loaded from: classes2.dex */
public interface DPSReleaseManagerListener {
    void onFailure(DPSError dPSError);

    void onSuccess();
}
