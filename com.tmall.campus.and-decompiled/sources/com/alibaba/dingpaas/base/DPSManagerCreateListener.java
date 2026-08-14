package com.alibaba.dingpaas.base;

/* JADX INFO: loaded from: classes2.dex */
public interface DPSManagerCreateListener {
    void onFailure(DPSError dPSError);

    void onSuccess(DPSManager dPSManager);
}
