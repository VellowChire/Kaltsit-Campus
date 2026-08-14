package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IExecutorFinishEvents;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Executor.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ExecutorAbilityWrapper extends AbsAbilityWrapper<AbsExecutorAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExecutorAbilityWrapper(@NotNull AbsExecutorAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (api.hashCode() != -1401748773 || !api.equals("batchExecute")) {
            return null;
        }
        try {
            getAbilityImpl().batchExecute(context, new ExecutorBatchExecute(params), new IExecutorFinishEvents() { // from class: com.taobao.android.abilityidl.ability.ExecutorAbilityWrapper.execute.1
                @Override // com.taobao.android.abilityidl.ability.IExecutorFinishEvents
                public void onFinish(@NotNull ExecutorBatchExecuteResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, DAttrConstant.VIEW_EVENT_FINISH));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IExecutorFinishEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        } catch (Throwable th) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
        }
    }
}
