package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSError;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMMsgUpdateLocalExtensionListener {
    void onFailure(DPSError dPSError);

    void onSuccess();
}
