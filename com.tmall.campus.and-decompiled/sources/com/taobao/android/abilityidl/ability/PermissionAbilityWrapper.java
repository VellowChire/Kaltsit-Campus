package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IPermissionCheckEvents;
import com.taobao.android.abilityidl.ability.IPermissionRequestEvents;
import com.taobao.android.abilityidl.ability.IPermissionRequestPermissionEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Permission.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PermissionAbilityWrapper extends AbsAbilityWrapper<AbsPermissionAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionAbilityWrapper(@NotNull AbsPermissionAbility impl) {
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
        int iHashCode = api.hashCode();
        if (iHashCode == 94627080) {
            if (!api.equals("check")) {
                return null;
            }
            try {
                getAbilityImpl().check(context, new PermissionCheckParams(params), new IPermissionCheckEvents() { // from class: com.taobao.android.abilityidl.ability.PermissionAbilityWrapper.execute.2
                    @Override // com.taobao.android.abilityidl.ability.IPermissionCheckEvents
                    public void onSuccess(@NotNull PermissionResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IPermissionCheckEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (iHashCode == 746581438) {
            if (!api.equals("requestPermission")) {
                return null;
            }
            try {
                getAbilityImpl().requestPermission(context, new PermissionRequestPermissionParams(params), new IPermissionRequestPermissionEvents() { // from class: com.taobao.android.abilityidl.ability.PermissionAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IPermissionRequestPermissionEvents
                    public void onSuccess(@NotNull PermissionRequestPermissionEvent result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IPermissionRequestPermissionEvents
                    public void onResult(@NotNull PermissionRequestPermissionEvent result) {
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
                        IPermissionRequestPermissionEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            } catch (Throwable th2) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
            }
        }
        if (iHashCode != 1095692943 || !api.equals("request")) {
            return null;
        }
        try {
            getAbilityImpl().request(context, new PermissionRequestParams(params), new IPermissionRequestEvents() { // from class: com.taobao.android.abilityidl.ability.PermissionAbilityWrapper.execute.3
                @Override // com.taobao.android.abilityidl.ability.IPermissionRequestEvents
                public void onSuccess(@NotNull PermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IPermissionRequestEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        } catch (Throwable th3) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
        }
    }
}
