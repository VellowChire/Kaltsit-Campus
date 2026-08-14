package com.ali.user.mobile.ability.excutor.base;

import com.ali.user.mobile.ability.excutor.BaseExecutor;
import com.ali.user.mobile.ability.excutor.ExecutorContext;
import com.ali.user.mobile.ability.excutor.ExecutorParams;
import com.ali.user.mobile.ability.excutor.ExecutorResult;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.service.ServiceFactory;

/* JADX INFO: loaded from: classes.dex */
public class OpenH5Executor extends BaseExecutor<OpenH5Params> {

    public static class OpenH5Params extends ExecutorParams {
        public UrlParam params;
    }

    @Override // com.ali.user.mobile.ability.excutor.BaseExecutor
    public /* bridge */ /* synthetic */ void asyncExecute(ExecutorContext executorContext, ExecutorParams executorParams, DataCallback dataCallback) {
        asyncExecute(executorContext, (OpenH5Params) executorParams, (DataCallback<ExecutorResult>) dataCallback);
    }

    public void asyncExecute(ExecutorContext executorContext, OpenH5Params openH5Params, DataCallback<ExecutorResult> dataCallback) {
        if (openH5Params == null || openH5Params.params == null) {
            callback(dataCallback, ExecutorResult.buildParamError(executorContext));
        } else {
            ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openWebViewPage(DataProviderFactory.getApplicationContext(), openH5Params.params);
        }
    }
}
