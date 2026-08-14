package com.alipay.mobile.mascanengine;

import com.alipay.mobile.bqcscanservice.BQCScanEngine;

/* JADX INFO: loaded from: classes2.dex */
public interface MaScanCallback extends BQCScanEngine.EngineCallback {
    void onResultMa(MultiMaScanResult multiMaScanResult);
}
