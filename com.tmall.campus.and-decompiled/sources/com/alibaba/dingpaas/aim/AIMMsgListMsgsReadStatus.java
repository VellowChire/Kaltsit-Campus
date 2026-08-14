package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSError;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMMsgListMsgsReadStatus {
    void onFailure(DPSError dPSError);

    void onSuccess(AIMMsgReadStatus aIMMsgReadStatus);
}
