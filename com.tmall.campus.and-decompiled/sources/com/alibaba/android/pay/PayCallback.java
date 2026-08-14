package com.alibaba.android.pay;

/* JADX INFO: loaded from: classes2.dex */
public interface PayCallback {
    void onPayAbort(String str, PayResultInfo payResultInfo);

    void onPayFailure(String str, PayResultInfo payResultInfo);

    void onPaySuccess(String str, PayResultInfo payResultInfo);

    void onRedirect(String str, PayResultInfo payResultInfo);
}
