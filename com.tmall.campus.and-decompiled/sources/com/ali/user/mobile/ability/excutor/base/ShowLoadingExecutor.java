package com.ali.user.mobile.ability.excutor.base;

import android.content.Context;
import com.ali.user.mobile.ability.excutor.BaseExecutor;
import com.ali.user.mobile.ability.excutor.ExecutorContext;
import com.ali.user.mobile.ability.excutor.ExecutorParams;
import com.ali.user.mobile.ability.excutor.ExecutorResult;
import com.ali.user.mobile.ability.excutor.SupportSync;
import com.ali.user.mobile.base.p020ui.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
@SupportSync
public class ShowLoadingExecutor extends BaseExecutor<LoadingExecutorParams> {

    public static class LoadingExecutorParams extends ExecutorParams {
    }

    @Override // com.ali.user.mobile.ability.excutor.BaseExecutor
    public ExecutorResult syncExecute(ExecutorContext executorContext, LoadingExecutorParams loadingExecutorParams) {
        Context context;
        if (executorContext != null && (context = executorContext.context) != null && (context instanceof BaseActivity)) {
            ((BaseActivity) context).showProgress("");
            return ExecutorResult.buildSuccess(executorContext);
        }
        return ExecutorResult.buildError(executorContext, null, 3002, "");
    }
}
