package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSError;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMMsgReSendMsgListener {
    void onFailure(DPSError dPSError);

    void onProgress(double d);

    void onSuccess(AIMMessage aIMMessage);
}
