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
import com.taobao.android.abilityidl.ability.IRUMResultEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RUM.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class RUMAbilityWrapper extends AbsAbilityWrapper<AbsRUMAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RUMAbilityWrapper(@NotNull AbsRUMAbility impl) {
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
            case -2066880736:
                if (api.equals("addStandardStage")) {
                    try {
                        getAbilityImpl().addStandardStage(context, new RUMStageParams(params), new IRUMResultEvents() { // from class: com.taobao.android.abilityidl.ability.RUMAbilityWrapper.execute.1
                            @Override // com.taobao.android.abilityidl.ability.IRUMResultEvents
                            public void onResult(@NotNull RUMResultCallbackParams result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                Object json = JSON.toJSON(result);
                                if (!(json instanceof JSONObject)) {
                                    json = null;
                                }
                                callback.finishCallback(new FinishResult((JSONObject) json, "onResult"));
                            }

                            @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                            public void onError(@NotNull ErrorResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                IRUMResultEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case -1645850308:
                if (api.equals("getCurrentPageData")) {
                    Result<RUMDataResult, ErrorResult> currentPageData = getAbilityImpl().getCurrentPageData(context);
                    ErrorResult errorResult = (ErrorResult) currentPageData.getError();
                    if (errorResult != null) {
                        return errorResult;
                    }
                    Object json = JSON.toJSON(currentPageData.getData());
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    return new FinishResult((JSONObject) json, null, 2, null);
                }
                return null;
            case -1475550361:
                if (api.equals("addCustomProperty")) {
                    try {
                        getAbilityImpl().addCustomProperty(context, new RUMPropertyParams(params), new IRUMResultEvents() { // from class: com.taobao.android.abilityidl.ability.RUMAbilityWrapper.execute.6
                            @Override // com.taobao.android.abilityidl.ability.IRUMResultEvents
                            public void onResult(@NotNull RUMResultCallbackParams result) {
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
                                IRUMResultEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            case -1167460692:
                if (api.equals("addCustomStage")) {
                    try {
                        getAbilityImpl().addCustomStage(context, new RUMStageParams(params), new IRUMResultEvents() { // from class: com.taobao.android.abilityidl.ability.RUMAbilityWrapper.execute.5
                            @Override // com.taobao.android.abilityidl.ability.IRUMResultEvents
                            public void onResult(@NotNull RUMResultCallbackParams result) {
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
                                IRUMResultEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th3) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                    }
                }
                return null;
            case -1112848898:
                if (api.equals("addContainerStage")) {
                    try {
                        getAbilityImpl().addContainerStage(context, new RUMStageParams(params), new IRUMResultEvents() { // from class: com.taobao.android.abilityidl.ability.RUMAbilityWrapper.execute.3
                            @Override // com.taobao.android.abilityidl.ability.IRUMResultEvents
                            public void onResult(@NotNull RUMResultCallbackParams result) {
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
                                IRUMResultEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th4) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                    }
                }
                return null;
            case 202878579:
                if (api.equals("addStandardProperty")) {
                    try {
                        getAbilityImpl().addStandardProperty(context, new RUMPropertyParams(params), new IRUMResultEvents() { // from class: com.taobao.android.abilityidl.ability.RUMAbilityWrapper.execute.2
                            @Override // com.taobao.android.abilityidl.ability.IRUMResultEvents
                            public void onResult(@NotNull RUMResultCallbackParams result) {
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
                                IRUMResultEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th5) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th5.getMessage());
                    }
                }
                return null;
            case 1966766805:
                if (api.equals("addContainerProperty")) {
                    try {
                        getAbilityImpl().addContainerProperty(context, new RUMPropertyParams(params), new IRUMResultEvents() { // from class: com.taobao.android.abilityidl.ability.RUMAbilityWrapper.execute.4
                            @Override // com.taobao.android.abilityidl.ability.IRUMResultEvents
                            public void onResult(@NotNull RUMResultCallbackParams result) {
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
                                IRUMResultEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th6) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th6.getMessage());
                    }
                }
                return null;
            default:
                return null;
        }
    }
}
