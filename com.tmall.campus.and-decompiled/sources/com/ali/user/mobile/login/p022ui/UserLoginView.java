package com.ali.user.mobile.login.p022ui;

import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;

/* JADX INFO: loaded from: classes.dex */
public interface UserLoginView extends BaseLoginView {
    void clearPasswordInput();

    void onPwdError();

    void showFindPasswordAlert(LoginParam loginParam, RpcResponse<LoginReturnData> rpcResponse);
}
