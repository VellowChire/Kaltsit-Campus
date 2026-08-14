package com.alibaba.dingpaas.base;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public interface DPSRpcRequestListener {
    void onFailure(DPSError dPSError);

    void onSuccess(HashMap<String, String> map, byte[] bArr);
}
