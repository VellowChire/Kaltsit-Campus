package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSError;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMMsgParseUrlListener {
    void onFailure(DPSError dPSError);

    void onSuccess(AIMShareLink aIMShareLink);
}
