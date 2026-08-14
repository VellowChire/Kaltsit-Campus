package com.ali.user.mobile.ability.excutor.reg;

import android.text.TextUtils;
import com.ali.user.mobile.ability.excutor.BaseExecutor;
import com.ali.user.mobile.ability.excutor.ExecutorContext;
import com.ali.user.mobile.ability.excutor.ExecutorParams;
import com.ali.user.mobile.ability.excutor.ExecutorResult;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.register.RegisterApi;
import com.ali.user.mobile.register.RegisterException;
import com.ali.user.mobile.register.tasks.BaseRegisterTask;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.register.model.OceanRegisterResult;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class RegisterExecutor extends BaseExecutor<RegExecutorParams> {
    @Override // com.ali.user.mobile.ability.excutor.BaseExecutor
    public /* bridge */ /* synthetic */ void asyncExecute(ExecutorContext executorContext, ExecutorParams executorParams, DataCallback dataCallback) {
        asyncExecute(executorContext, (RegExecutorParams) executorParams, (DataCallback<ExecutorResult>) dataCallback);
    }

    public void asyncExecute(final ExecutorContext executorContext, RegExecutorParams regExecutorParams, final DataCallback<ExecutorResult> dataCallback) {
        if (executorContext == null || executorContext.context == null || regExecutorParams == null || regExecutorParams.params == null || TextUtils.isEmpty(regExecutorParams.type)) {
            callback(dataCallback, ExecutorResult.buildParamError(executorContext));
        } else {
            RegisterApi.commonRegister(regExecutorParams.type, regExecutorParams.params, executorContext.mView, new BaseRegisterTask.RegisterTasksCallback<OceanRegisterResult>() { // from class: com.ali.user.mobile.ability.excutor.reg.RegisterExecutor.1
                @Override // com.ali.user.mobile.register.tasks.BaseRegisterTask.RegisterTasksCallback
                public void onSuccess(RpcResponse<OceanRegisterResult> rpcResponse) {
                    HashMap map = new HashMap();
                    map.put("data", rpcResponse);
                    RegisterExecutor.this.callback(dataCallback, ExecutorResult.buildSuccess(executorContext, map));
                }

                @Override // com.ali.user.mobile.register.tasks.BaseRegisterTask.RegisterTasksCallback
                public void onFail(RegisterException<OceanRegisterResult> registerException) {
                    if (registerException == null || registerException.getOrinResponse() == null) {
                        RegisterExecutor.this.callback(dataCallback, ExecutorResult.buildEmptyResultError(executorContext, registerException == null ? "" : registerException.getMsg()));
                        return;
                    }
                    int code = registerException.getCode();
                    String msg = registerException.getMsg();
                    HashMap map = new HashMap();
                    map.put("data", registerException.getOrinResponse());
                    RegisterExecutor.this.callback(dataCallback, ExecutorResult.buildError(executorContext, map, code, msg));
                }

                @Override // com.ali.user.mobile.register.tasks.BaseRegisterTask.RegisterTasksCallback
                public void onCancel() {
                    RegisterExecutor.this.callback(dataCallback, ExecutorResult.buildCancelError(executorContext));
                }
            });
        }
    }
}
