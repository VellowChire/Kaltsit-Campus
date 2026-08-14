package com.ali.user.mobile.ability.excutor.base;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.ali.user.mobile.ability.excutor.BaseExecutor;
import com.ali.user.mobile.ability.excutor.ExecutorContext;
import com.ali.user.mobile.ability.excutor.ExecutorParams;
import com.ali.user.mobile.ability.excutor.ExecutorResult;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.helper.DialogHelper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class AlertExecutor extends BaseExecutor<AlertExecutorParams> {

    public static class AlertExecutorParams extends ExecutorParams {
        public String leftButtonTitle;
        public String message;
        public String rightButtonTitle;
        public String title;
    }

    @Override // com.ali.user.mobile.ability.excutor.BaseExecutor
    public /* bridge */ /* synthetic */ void asyncExecute(ExecutorContext executorContext, ExecutorParams executorParams, DataCallback dataCallback) {
        asyncExecute(executorContext, (AlertExecutorParams) executorParams, (DataCallback<ExecutorResult>) dataCallback);
    }

    public void asyncExecute(final ExecutorContext executorContext, AlertExecutorParams alertExecutorParams, final DataCallback<ExecutorResult> dataCallback) {
        Context context;
        if (executorContext != null && (context = executorContext.context) != null && (context instanceof Activity) && alertExecutorParams != null) {
            new DialogHelper((Activity) context).alert(alertExecutorParams.title, alertExecutorParams.message, alertExecutorParams.rightButtonTitle, new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.ability.excutor.base.AlertExecutor.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AlertExecutor.this.buildResult(1, executorContext, dataCallback);
                }
            }, alertExecutorParams.leftButtonTitle, new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.ability.excutor.base.AlertExecutor.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AlertExecutor.this.buildResult(0, executorContext, dataCallback);
                }
            });
        } else if (dataCallback != null) {
            dataCallback.result(ExecutorResult.buildError(executorContext, null, 3002, ""));
        }
    }

    public void buildResult(int i, ExecutorContext executorContext, DataCallback<ExecutorResult> dataCallback) {
        if (dataCallback != null) {
            HashMap map = new HashMap();
            map.put("btnClickIndex", Integer.valueOf(i));
            dataCallback.result(ExecutorResult.buildSuccess(executorContext, map));
        }
    }
}
