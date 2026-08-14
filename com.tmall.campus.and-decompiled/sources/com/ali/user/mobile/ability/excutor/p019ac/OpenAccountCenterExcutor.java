package com.ali.user.mobile.ability.excutor.p019ac;

import com.ali.user.mobile.ability.excutor.BaseExecutor;
import com.ali.user.mobile.ability.excutor.ExecutorContext;
import com.ali.user.mobile.ability.excutor.ExecutorParams;
import com.ali.user.mobile.ability.excutor.ExecutorResult;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.url.AccountCenterApi;
import com.ali.user.mobile.url.model.AcBaseParam;
import com.ali.user.mobile.utils.ResourceUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class OpenAccountCenterExcutor extends BaseExecutor<OpenAccountCenterParams> {

    public static class OpenAccountCenterParams extends ExecutorParams {
        public boolean needEcode;
        public AcBaseParam params;
    }

    @Override // com.ali.user.mobile.ability.excutor.BaseExecutor
    public /* bridge */ /* synthetic */ void asyncExecute(ExecutorContext executorContext, ExecutorParams executorParams, DataCallback dataCallback) {
        asyncExecute(executorContext, (OpenAccountCenterParams) executorParams, (DataCallback<ExecutorResult>) dataCallback);
    }

    public void asyncExecute(final ExecutorContext executorContext, OpenAccountCenterParams openAccountCenterParams, final DataCallback<ExecutorResult> dataCallback) {
        if (executorContext == null || executorContext.context == null || openAccountCenterParams == null || openAccountCenterParams.params == null) {
            callback(dataCallback, ExecutorResult.buildParamError(executorContext));
        } else {
            AccountCenterApi.getInstance().commonAc(openAccountCenterParams.needEcode, openAccountCenterParams.params, new RpcRequestCallback() { // from class: com.ali.user.mobile.ability.excutor.ac.OpenAccountCenterExcutor.1
                @Override // com.ali.user.mobile.callback.RpcRequestCallback
                public void onSuccess(RpcResponse rpcResponse) {
                    HashMap map = new HashMap();
                    if (rpcResponse != null) {
                        map.put("data", rpcResponse);
                    }
                    OpenAccountCenterExcutor.this.callback(dataCallback, ExecutorResult.buildSuccess(executorContext, map));
                }

                @Override // com.ali.user.mobile.callback.RpcRequestCallback
                public void onError(RpcResponse rpcResponse) {
                    int i;
                    String str;
                    HashMap map = new HashMap();
                    String networkError = ResourceUtil.getNetworkError();
                    if (rpcResponse != null) {
                        map.put("data", rpcResponse);
                        i = rpcResponse.code;
                        str = rpcResponse.message;
                    } else {
                        i = 3;
                        str = networkError;
                    }
                    OpenAccountCenterExcutor.this.callback(dataCallback, ExecutorResult.buildError(executorContext, map, i, str));
                }
            });
        }
    }
}
