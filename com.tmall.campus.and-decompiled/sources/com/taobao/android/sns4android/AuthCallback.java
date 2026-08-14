package com.taobao.android.sns4android;

import com.ali.user.mobile.model.SNSSignInAccount;

/* JADX INFO: loaded from: classes6.dex */
public interface AuthCallback {
    void onFail(int i, String str);

    void onSuccess(SNSSignInAccount sNSSignInAccount);
}
