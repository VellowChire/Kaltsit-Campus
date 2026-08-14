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
import com.taobao.android.abilityidl.ability.IAccsBindEvents;
import com.taobao.android.abilityidl.ability.IAccsConnEvents;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Accs.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AccsAbilityWrapper extends AbsAbilityWrapper<AbsAccsAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccsAbilityWrapper(@NotNull AbsAccsAbility impl) {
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
            case -775651618:
                if (api.equals(MUSConnectionModule.NAME)) {
                    try {
                        Result<AccsConnectionResult, ErrorResult> resultConnection = getAbilityImpl().connection(context, new AccsCommonParams(params));
                        ErrorResult errorResult = (ErrorResult) resultConnection.getError();
                        if (errorResult != null) {
                            return errorResult;
                        }
                        Object json = JSON.toJSON(resultConnection.getData());
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        return new FinishResult((JSONObject) json, null, 2, null);
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case -168753834:
                if (api.equals("removeConnectionListener")) {
                    try {
                        ErrorResult errorResult2 = (ErrorResult) getAbilityImpl().removeConnectionListener(context, new AccsRemoveConnParams(params)).getError();
                        return errorResult2 != null ? errorResult2 : new FinishResult(null, null, 3, null);
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            case 3526536:
                if (api.equals("send")) {
                    try {
                        ErrorResult errorResult3 = (ErrorResult) getAbilityImpl().send(context, new AccsSendParams(params)).getError();
                        return errorResult3 != null ? errorResult3 : new FinishResult(null, null, 3, null);
                    } catch (Throwable th3) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                    }
                }
                return null;
            case 136715103:
                if (api.equals("unBindService")) {
                    try {
                        ErrorResult errorResult4 = (ErrorResult) getAbilityImpl().unBindService(context, new AccsServiceParams(params)).getError();
                        return errorResult4 != null ? errorResult4 : new FinishResult(null, null, 3, null);
                    } catch (Throwable th4) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                    }
                }
                return null;
            case 1418030008:
                if (api.equals("bindService")) {
                    try {
                        getAbilityImpl().bindService(context, new AccsServiceParams(params), new IAccsBindEvents() { // from class: com.taobao.android.abilityidl.ability.AccsAbilityWrapper.execute.4
                            @Override // com.taobao.android.abilityidl.ability.IAccsBindEvents
                            public void onReceiveData(@NotNull AccsReceivedResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                Object json2 = JSON.toJSON(result);
                                if (!(json2 instanceof JSONObject)) {
                                    json2 = null;
                                }
                                callback.finishCallback(new FinishResult((JSONObject) json2, "onReceiveData"));
                            }

                            @Override // com.taobao.android.abilityidl.ability.IAccsBindEvents
                            public void onBind(@NotNull AccsBindResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                Object json2 = JSON.toJSON(result);
                                if (!(json2 instanceof JSONObject)) {
                                    json2 = null;
                                }
                                callback.finishCallback(new FinishResult((JSONObject) json2, "onBind"));
                            }

                            @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                            public void onError(@NotNull ErrorResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                IAccsBindEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th5) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th5.getMessage());
                    }
                }
                return null;
            case 1767151667:
                if (api.equals("addConnectionListener")) {
                    try {
                        getAbilityImpl().addConnectionListener(context, new AccsCommonParams(params), new IAccsConnEvents() { // from class: com.taobao.android.abilityidl.ability.AccsAbilityWrapper.execute.2
                            @Override // com.taobao.android.abilityidl.ability.IAccsConnEvents
                            public void onConnected(@NotNull AccsConnectCommonResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                Object json2 = JSON.toJSON(result);
                                if (!(json2 instanceof JSONObject)) {
                                    json2 = null;
                                }
                                callback.finishCallback(new FinishResult((JSONObject) json2, "onConnected"));
                            }

                            @Override // com.taobao.android.abilityidl.ability.IAccsConnEvents
                            public void onDisconnected(@NotNull AccsConnectCommonResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                Object json2 = JSON.toJSON(result);
                                if (!(json2 instanceof JSONObject)) {
                                    json2 = null;
                                }
                                callback.finishCallback(new FinishResult((JSONObject) json2, "onDisconnected"));
                            }

                            @Override // com.taobao.android.abilityidl.ability.IAccsConnEvents
                            public void onConnectFail(@NotNull AccsConnectFailResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                Object json2 = JSON.toJSON(result);
                                if (!(json2 instanceof JSONObject)) {
                                    json2 = null;
                                }
                                callback.finishCallback(new FinishResult((JSONObject) json2, "onConnectFail"));
                            }

                            @Override // com.taobao.android.abilityidl.ability.IAccsConnEvents
                            public void onListenerKey(@NotNull AccsListenerKeyResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                Object json2 = JSON.toJSON(result);
                                if (!(json2 instanceof JSONObject)) {
                                    json2 = null;
                                }
                                callback.finishCallback(new FinishResult((JSONObject) json2, "onListenerKey"));
                            }

                            @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                            public void onError(@NotNull ErrorResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                IAccsConnEvents.DefaultImpls.onError(this, result);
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
