package com.ali.user.mobile.ability.excutor.base;

import com.ali.user.mobile.ability.excutor.BaseExecutor;
import com.ali.user.mobile.ability.excutor.ExecutorContext;
import com.ali.user.mobile.ability.excutor.ExecutorParams;
import com.ali.user.mobile.ability.excutor.ExecutorResult;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MtopExecutor extends BaseExecutor<MtopExcutorParams> {

    public static class MtopExcutorParams<T> extends ExecutorParams {
        public String apiName;
        public String host;
        public Class<T> resultType;
        public String userId;
        public String apiVersion = "1.0";
        public boolean isNeedEcode = false;
        public int option = 0;
        public int timeout = 7000;
        public ArrayList<String> pName = new ArrayList<>();
        public ArrayList<Object> pValue = new ArrayList<>();
    }

    @Override // com.ali.user.mobile.ability.excutor.BaseExecutor
    public /* bridge */ /* synthetic */ void asyncExecute(ExecutorContext executorContext, ExecutorParams executorParams, DataCallback dataCallback) {
        asyncExecute(executorContext, (MtopExcutorParams) executorParams, (DataCallback<ExecutorResult>) dataCallback);
    }

    public void asyncExecute(final ExecutorContext executorContext, MtopExcutorParams mtopExcutorParams, final DataCallback<ExecutorResult> dataCallback) {
        String str;
        if (mtopExcutorParams == null || (str = mtopExcutorParams.apiName) == null) {
            return;
        }
        if (str.isEmpty() && dataCallback != null) {
            dataCallback.result(new ExecutorResult(false, executorContext));
        }
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = mtopExcutorParams.apiName;
        rpcRequest.VERSION = mtopExcutorParams.apiVersion;
        String str2 = mtopExcutorParams.host;
        rpcRequest.dailyDomain = str2;
        rpcRequest.onlineDomain = str2;
        rpcRequest.preDomain = str2;
        rpcRequest.paramNames = mtopExcutorParams.pName;
        rpcRequest.paramValues = mtopExcutorParams.pValue;
        rpcRequest.SHOW_LOGIN_UI = mtopExcutorParams.option == 1;
        boolean z = mtopExcutorParams.isNeedEcode;
        rpcRequest.NEED_ECODE = z;
        rpcRequest.NEED_SESSION = z;
        int i = mtopExcutorParams.timeout;
        rpcRequest.connectionTimeoutMilliSecond = i;
        rpcRequest.socketTimeoutMilliSecond = i;
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, (Class) mtopExcutorParams.resultType, new RpcRequestCallback() { // from class: com.ali.user.mobile.ability.excutor.base.MtopExecutor.1
            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onSuccess(RpcResponse rpcResponse) {
                MtopExecutor.this.buildResult(true, rpcResponse, executorContext, dataCallback);
            }

            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onError(RpcResponse rpcResponse) {
                MtopExecutor.this.buildResult(false, rpcResponse, executorContext, dataCallback);
            }
        });
    }

    public void buildResult(boolean z, RpcResponse rpcResponse, ExecutorContext executorContext, DataCallback<ExecutorResult> dataCallback) {
        ExecutorResult executorResult = new ExecutorResult(z, executorContext);
        if (rpcResponse != null) {
            HashMap map = new HashMap();
            executorResult.bizInfo = map;
            map.put("data", rpcResponse);
            executorResult.code = rpcResponse.code;
            executorResult.msg = rpcResponse.message;
        } else {
            executorResult.code = 406;
        }
        if (dataCallback != null) {
            dataCallback.result(executorResult);
        }
    }
}
