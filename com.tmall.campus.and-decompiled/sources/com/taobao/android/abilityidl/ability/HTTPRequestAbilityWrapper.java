package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IHTTPRequestRequestEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HTTPRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class HTTPRequestAbilityWrapper extends AbsAbilityWrapper<AbsHTTPRequestAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HTTPRequestAbilityWrapper(@NotNull AbsHTTPRequestAbility impl) {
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
        if (api.hashCode() != 3526536 || !api.equals("send")) {
            return null;
        }
        try {
            getAbilityImpl().send(context, new HTTPRequestParams(params), new IHTTPRequestRequestEvents() { // from class: com.taobao.android.abilityidl.ability.HTTPRequestAbilityWrapper.execute.1
                @Override // com.taobao.android.abilityidl.ability.IHTTPRequestRequestEvents
                public void onSuccess(@NotNull HTTPRequestResponseResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                }

                @Override // com.taobao.android.abilityidl.ability.IHTTPRequestRequestEvents
                public void onFail(@NotNull HTTPRequestFailResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onFail"));
                }

                @Override // com.taobao.android.abilityidl.ability.IHTTPRequestRequestEvents
                public void onClose() {
                    callback.finishCallback(new FinishResult(null, "onClose"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IHTTPRequestRequestEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        } catch (Throwable th) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
        }
    }
}
