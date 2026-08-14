package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.ability.result.Result;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IAPMProcedureGetterEvent;
import com.taobao.android.abilityidl.ability.IAPMResultEvents;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: APM.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class APMAbilityWrapper extends AbsAbilityWrapper<AbsAPMAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public APMAbilityWrapper(@NotNull AbsAPMAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case -1435343664:
                if (api.equals("getCurrentProcedure")) {
                    Result<APMProcedureResult, ErrorResult> currentProcedure = getAbilityImpl().getCurrentProcedure(context);
                    ErrorResult errorResult = (ErrorResult) currentProcedure.getError();
                    if (errorResult != null) {
                        return errorResult;
                    }
                    Object json = JSON.toJSON(currentProcedure.getData());
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    return new FinishResult((JSONObject) json, null, 2, null);
                }
                return null;
            case -715880251:
                if (api.equals("addPageProperty")) {
                    try {
                        getAbilityImpl().addPageProperty(context, new APMPagePropertyParams(params), new IAPMResultEvents() { // from class: com.taobao.android.abilityidl.ability.APMAbilityWrapper.execute.2
                            @Override // com.taobao.android.abilityidl.ability.IAPMResultEvents
                            public void onResult(boolean z) {
                                callback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", Boolean.valueOf(z)))), "onResult"));
                            }

                            @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                            public void onError(@NotNull ErrorResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                IAPMResultEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case 105764011:
                if (api.equals("requestSubCurrentProcedure")) {
                    getAbilityImpl().requestSubCurrentProcedure(context, new IAPMProcedureGetterEvent() { // from class: com.taobao.android.abilityidl.ability.APMAbilityWrapper.execute.4
                        @Override // com.taobao.android.abilityidl.ability.IAPMProcedureGetterEvent
                        public void onResult(@NotNull APMProcedureResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json2 = JSON.toJSON(result);
                            if (!(json2 instanceof JSONObject)) {
                                json2 = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json2, "onResult"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IAPMProcedureGetterEvent.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                }
                return null;
            case 734887438:
                if (api.equals("addPageStage")) {
                    try {
                        getAbilityImpl().addPageStage(context, new APMPageStageParams(params), new IAPMResultEvents() { // from class: com.taobao.android.abilityidl.ability.APMAbilityWrapper.execute.1
                            @Override // com.taobao.android.abilityidl.ability.IAPMResultEvents
                            public void onResult(boolean z) {
                                callback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", Boolean.valueOf(z)))), "onResult"));
                            }

                            @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                            public void onError(@NotNull ErrorResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                IAPMResultEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            default:
                return null;
        }
    }
}
