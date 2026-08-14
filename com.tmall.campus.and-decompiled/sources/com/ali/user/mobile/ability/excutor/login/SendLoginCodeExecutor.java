package com.ali.user.mobile.ability.excutor.login;

import android.text.TextUtils;
import com.ali.user.mobile.ability.excutor.BaseExecutor;
import com.ali.user.mobile.ability.excutor.ExecutorContext;
import com.ali.user.mobile.ability.excutor.ExecutorParams;
import com.ali.user.mobile.ability.excutor.ExecutorResult;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.exception.LoginException;
import com.ali.user.mobile.login.LoginApi;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SendLoginCodeExecutor extends BaseExecutor<LoginExecutorParams> {
    @Override // com.ali.user.mobile.ability.excutor.BaseExecutor
    public /* bridge */ /* synthetic */ void asyncExecute(ExecutorContext executorContext, ExecutorParams executorParams, DataCallback dataCallback) {
        asyncExecute(executorContext, (LoginExecutorParams) executorParams, (DataCallback<ExecutorResult>) dataCallback);
    }

    public void asyncExecute(final ExecutorContext executorContext, LoginExecutorParams loginExecutorParams, final DataCallback<ExecutorResult> dataCallback) {
        if (executorContext == null || executorContext.context == null || loginExecutorParams == null || loginExecutorParams.params == null || TextUtils.isEmpty(loginExecutorParams.type)) {
            callback(dataCallback, ExecutorResult.buildParamError(executorContext));
        } else {
            LoginApi.commonSend(loginExecutorParams.type, loginExecutorParams.params, executorContext.mView, new LoginTasksCallback<LoginReturnData>() { // from class: com.ali.user.mobile.ability.excutor.login.SendLoginCodeExecutor.1
                @Override // com.ali.user.mobile.callback.LoginTasksCallback
                public void onSuccess(RpcResponse<LoginReturnData> rpcResponse) {
                    HashMap map = new HashMap();
                    map.put("data", rpcResponse);
                    SendLoginCodeExecutor.this.callback(dataCallback, ExecutorResult.buildSuccess(executorContext, map));
                }

                @Override // com.ali.user.mobile.callback.LoginTasksCallback
                public void onFail(LoginException<LoginReturnData> loginException) {
                    if (loginException == null || loginException.getOrinResponse() == null) {
                        SendLoginCodeExecutor.this.callback(dataCallback, ExecutorResult.buildEmptyResultError(executorContext, loginException == null ? "" : loginException.getMsg()));
                        return;
                    }
                    int code = loginException.getCode();
                    String msg = loginException.getMsg();
                    HashMap map = new HashMap();
                    map.put("data", loginException.getOrinResponse());
                    SendLoginCodeExecutor.this.callback(dataCallback, ExecutorResult.buildError(executorContext, map, code, msg));
                }

                @Override // com.ali.user.mobile.callback.LoginTasksCallback
                public void onCancel() {
                    SendLoginCodeExecutor.this.callback(dataCallback, ExecutorResult.buildCancelError(executorContext));
                }
            });
        }
    }
}
