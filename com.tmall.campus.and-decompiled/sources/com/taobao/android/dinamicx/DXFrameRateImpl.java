package com.taobao.android.dinamicx;

import com.taobao.adaemon.ADaemon;

/* JADX INFO: loaded from: classes6.dex */
class DXFrameRateImpl implements IDXFrameRate {
    @Override // com.taobao.android.dinamicx.IDXFrameRate
    public void postMainLooper(Runnable runnable, long... jArr) {
        ADaemon.postMainLooper(runnable, jArr);
    }

    @Override // com.taobao.android.dinamicx.IDXFrameRate
    public void removeMainLooperCallback(Runnable runnable) {
        ADaemon.removeMainLooperCallback(runnable);
    }

    @Override // com.taobao.android.dinamicx.IDXFrameRate
    public void removeAllMainLooperCallbacks() {
        ADaemon.removeAllMainLooperCallbacks();
    }
}
