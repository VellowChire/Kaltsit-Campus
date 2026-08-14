package com.ali.user.mobile.login.p022ui;

import com.ali.user.mobile.rpc.RpcResponse;

/* JADX INFO: loaded from: classes.dex */
public interface UserMobileLoginView extends BaseLoginView {
    String getCountryCode();

    String getPhoneCode();

    void onCheckCodeError();

    void onSMSOverLimit(RpcResponse rpcResponse);

    void onSMSSendFail(RpcResponse rpcResponse);

    void onSendSMSSuccess(long j, boolean z);
}
