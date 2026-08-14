package com.alibaba.dingpaas.base;

/* JADX INFO: loaded from: classes2.dex */
public interface DPSModuleEventHandlerCallback {
    void onFailure(DPSError dPSError);

    void onSuccess();
}
