package com.taobao.android.abilityidl.ability;

import com.ali.user.mobile.eventbus.EventBusEnum;
import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.INextRPCRequestNextRPCEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NextRPCAbilityWrapper extends AbsAbilityWrapper<AbsNextRPCAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NextRPCAbilityWrapper(@NotNull AbsNextRPCAbility impl) {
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
            case -1367724422:
                if (!api.equals(EventBusEnum.ResultType.RESULT_CANCEL)) {
                    return null;
                }
                try {
                    getAbilityImpl().cancel(context, new NextRPCCancelParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            case -840745386:
                if (!api.equals("unbind")) {
                    return null;
                }
                try {
                    getAbilityImpl().unbind(context, new NextRPCBindParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th2) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                }
            case 3023933:
                if (!api.equals("bind")) {
                    return null;
                }
                try {
                    getAbilityImpl().bind(context, new NextRPCBindParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th3) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                }
            case 1095692943:
                if (!api.equals("request")) {
                    return null;
                }
                try {
                    getAbilityImpl().request(context, new NextRPCRequestParams(params), new INextRPCRequestNextRPCEvents() { // from class: com.taobao.android.abilityidl.ability.NextRPCAbilityWrapper.execute.1
                        @Override // com.taobao.android.abilityidl.ability.INextRPCRequestNextRPCEvents
                        public void onCreateRequest(@NotNull NextRPCRequest result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onCreateRequest"));
                        }

                        @Override // com.taobao.android.abilityidl.ability.INextRPCRequestNextRPCEvents
                        public void onReceiveData(@NotNull NextRPCReceiveDataResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onReceiveData"));
                        }

                        @Override // com.taobao.android.abilityidl.ability.INextRPCRequestNextRPCEvents
                        public void onReceiveAttachedResponse(@NotNull NextRPCReceiveDataResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onReceiveAttachedResponse"));
                        }

                        @Override // com.taobao.android.abilityidl.ability.INextRPCRequestNextRPCEvents
                        public void onFailure(@NotNull NextRPCReceiveDataResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onFailure"));
                        }

                        @Override // com.taobao.android.abilityidl.ability.INextRPCRequestNextRPCEvents
                        public void onFinish(@NotNull NextRPCFinishResult result) {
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
                            INextRPCRequestNextRPCEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th4) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                }
            default:
                return null;
        }
    }
}
