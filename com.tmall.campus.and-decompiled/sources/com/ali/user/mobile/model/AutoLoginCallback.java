package com.ali.user.mobile.model;

/* JADX INFO: loaded from: classes.dex */
public interface AutoLoginCallback {
    void onBizFail(int i, String str);

    void onNetworkError();

    void onSuccess();
}
