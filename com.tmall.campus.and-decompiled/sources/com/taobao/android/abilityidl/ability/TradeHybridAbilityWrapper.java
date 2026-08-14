package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.ITradeHybridPreBindEvents;
import com.taobao.android.abilityidl.ability.ITradeHybridUnexpectedReachEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TradeHybrid.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class TradeHybridAbilityWrapper extends AbsAbilityWrapper<AbsTradeHybridAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradeHybridAbilityWrapper(@NotNull AbsTradeHybridAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case -1991295420:
                if (!api.equals("unexpectedReachDone")) {
                    return null;
                }
                try {
                    getAbilityImpl().unexpectedReachDone(context, new TradeHybridUnexpectedReachParams(params), new ITradeHybridUnexpectedReachEvents() { // from class: com.taobao.android.abilityidl.ability.TradeHybridAbilityWrapper.execute.3
                        @Override // com.taobao.android.abilityidl.ability.ITradeHybridUnexpectedReachEvents
                        public void onSuccess(@NotNull TradeHybridSuccessResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                        }

                        @Override // com.taobao.android.abilityidl.ability.ITradeHybridUnexpectedReachEvents
                        public void onFailure(@NotNull TradeHybridFailureResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onFailure"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            ITradeHybridUnexpectedReachEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            case -1991040625:
                if (!api.equals("unexpectedReachMark")) {
                    return null;
                }
                try {
                    getAbilityImpl().unexpectedReachMark(context, new TradeHybridUnexpectedReachParams(params), new ITradeHybridUnexpectedReachEvents() { // from class: com.taobao.android.abilityidl.ability.TradeHybridAbilityWrapper.execute.2
                        @Override // com.taobao.android.abilityidl.ability.ITradeHybridUnexpectedReachEvents
                        public void onSuccess(@NotNull TradeHybridSuccessResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                        }

                        @Override // com.taobao.android.abilityidl.ability.ITradeHybridUnexpectedReachEvents
                        public void onFailure(@NotNull TradeHybridFailureResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onFailure"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            ITradeHybridUnexpectedReachEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th2) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                }
            case -1753718475:
                if (!api.equals("notifyStage")) {
                    return null;
                }
                try {
                    getAbilityImpl().notifyStage(context, new TradeHybridStageParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th3) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                }
            case -406701423:
                if (!api.equals("onBindPreData")) {
                    return null;
                }
                try {
                    getAbilityImpl().onBindPreData(context, new TradeHybridPreBindParams(params), new ITradeHybridPreBindEvents() { // from class: com.taobao.android.abilityidl.ability.TradeHybridAbilityWrapper.execute.1
                        @Override // com.taobao.android.abilityidl.ability.ITradeHybridPreBindEvents
                        public void onSuccess(@NotNull TradeHybridSuccessResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                        }

                        @Override // com.taobao.android.abilityidl.ability.ITradeHybridPreBindEvents
                        public void onFailure(@NotNull TradeHybridFailureResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onFailure"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            ITradeHybridPreBindEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th4) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                }
            case 432067968:
                if (!api.equals("notifyBizLifecycle")) {
                    return null;
                }
                try {
                    getAbilityImpl().notifyBizLifecycle(context, new TradeHybridBizLifecycleParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th5) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th5.getMessage());
                }
            default:
                return null;
        }
    }
}
