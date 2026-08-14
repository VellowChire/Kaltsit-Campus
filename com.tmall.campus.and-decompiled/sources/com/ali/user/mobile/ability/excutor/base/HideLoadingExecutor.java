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
public class HideLoadingExecutor extends BaseExecutor<ExecutorParams> {
    @Override // com.ali.user.mobile.ability.excutor.BaseExecutor
    public ExecutorResult syncExecute(ExecutorContext executorContext, ExecutorParams executorParams) {
        Context context;
        if (executorContext == null || (context = executorContext.context) == null || !(context instanceof BaseActivity)) {
            return ExecutorResult.buildError(executorContext, null, 3002, "");
        }
        ((BaseActivity) context).dismissProgressDialog();
        return ExecutorResult.buildSuccess(executorContext);
    }
}
