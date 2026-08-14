package com.alibaba.dingpaas.base;

/* JADX INFO: loaded from: classes2.dex */
public interface DPSHttpRequestCallback {
    void send(DPSGaeaHttpRequest dPSGaeaHttpRequest, DPSHttpSendRequestCallback dPSHttpSendRequestCallback);

    void start();
}
