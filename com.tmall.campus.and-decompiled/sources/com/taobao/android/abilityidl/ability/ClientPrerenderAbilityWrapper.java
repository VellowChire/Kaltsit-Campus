package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IClientPrerenderAddPrerenderAttachEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ClientPrerender.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ClientPrerenderAbilityWrapper extends AbsAbilityWrapper<AbsClientPrerenderAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientPrerenderAbilityWrapper(@NotNull AbsClientPrerenderAbility impl) {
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
            case -1967064655:
                if (!api.equals("addPrerenderAttachEventListener")) {
                    return null;
                }
                getAbilityImpl().addPrerenderAttachEventListener(context, new IClientPrerenderAddPrerenderAttachEvents() { // from class: com.taobao.android.abilityidl.ability.ClientPrerenderAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IClientPrerenderAddPrerenderAttachEvents
                    public void onPrerenderAttach(@NotNull ClientPrerenderPrerenderAttachDetail result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onPrerenderAttach"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IClientPrerenderAddPrerenderAttachEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            case -1078094060:
                if (!api.equals("removePrerenderAttachEventListener")) {
                    return null;
                }
                getAbilityImpl().removePrerenderAttachEventListener(context, new DefaultAbilityCallback(callback));
                return null;
            case 109757538:
                if (!api.equals("start")) {
                    return null;
                }
                getAbilityImpl().start(context, new DefaultAbilityCallback(callback));
                return null;
            case 1169596279:
                if (!api.equals("reportPrerenderStatus")) {
                    return null;
                }
                try {
                    getAbilityImpl().reportPrerenderStatus(context, new ClientPrerenderReportPrerenderStatusParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            default:
                return null;
        }
    }
}
