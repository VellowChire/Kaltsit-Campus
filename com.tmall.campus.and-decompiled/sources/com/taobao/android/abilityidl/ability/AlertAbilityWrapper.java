package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IAlertEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Alert.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AlertAbilityWrapper extends AbsAbilityWrapper<AbsAlertAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertAbilityWrapper(@NotNull AbsAlertAbility impl) {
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
        if (api.hashCode() != 3529469 || !api.equals("show")) {
            return null;
        }
        try {
            getAbilityImpl().show(context, new AlertParams(params), new IAlertEvents() { // from class: com.taobao.android.abilityidl.ability.AlertAbilityWrapper.execute.1
                @Override // com.taobao.android.abilityidl.ability.IAlertEvents
                public void onConfirm(@NotNull AlertConfirmInfo result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onConfirm"));
                }

                @Override // com.taobao.android.abilityidl.ability.IAlertEvents
                public void onCancel(@NotNull AlertConfirmInfo result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onCancel"));
                }

                @Override // com.taobao.android.abilityidl.ability.IAlertEvents
                public void onOther(@NotNull AlertConfirmInfo result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onOther"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IAlertEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        } catch (Throwable th) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
        }
    }
}
