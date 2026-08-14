package com.ali.user.mobile.login.tasks;

import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.taobao.login4android.biz.autologin.AutoLoginBusiness;

/* JADX INFO: loaded from: classes.dex */
public class AutoLoginTask extends BaseLoginTask {
    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void invokeLoginRpc(LoginBaseParam loginBaseParam, RpcRequestCallback<LoginReturnData> rpcRequestCallback) {
        new AutoLoginBusiness().autoLogin(this.baseView.get(), loginBaseParam.token, String.valueOf(loginBaseParam.hid), DataProviderFactory.getDataProvider().getSite(), LoginType.LocalLoginType.AUTO_LOGIN, false, "", rpcRequestCallback);
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public String getLoginType() {
        return LoginType.ServerLoginType.PasswordLogin.getType();
    }
}
