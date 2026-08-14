package com.ali.user.mobile.login.tasks;

import android.text.TextUtils;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.login.LoginDataRepository;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;

/* JADX INFO: loaded from: classes.dex */
public class TokenLoginTask extends BaseLoginTask {
    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void invokeLoginRpc(LoginBaseParam loginBaseParam, RpcRequestCallback<LoginReturnData> rpcRequestCallback) {
        LoginDataRepository.getInstance().loginByToken(loginBaseParam, rpcRequestCallback);
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public String getLoginType() {
        LoginBaseParam loginBaseParam = this.loginParam;
        if (loginBaseParam != null && !TextUtils.isEmpty(loginBaseParam.nativeLoginType)) {
            return this.loginParam.nativeLoginType;
        }
        return LoginType.ServerLoginType.TokenLogin.getType();
    }
}
