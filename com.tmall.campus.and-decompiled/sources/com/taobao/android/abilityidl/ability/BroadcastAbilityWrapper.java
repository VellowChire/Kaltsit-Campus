package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IBroadcastEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Broadcast.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class BroadcastAbilityWrapper extends AbsAbilityWrapper<AbsBroadcastAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BroadcastAbilityWrapper(@NotNull AbsBroadcastAbility impl) {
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
        if (iHashCode == -2140931520) {
            if (!api.equals("dispatchEvent")) {
                return null;
            }
            try {
                getAbilityImpl().dispatchEvent(context, new BroadcastDispatchEventParams(params), new DefaultAbilityCallback(callback));
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (iHashCode == -625809843) {
            if (!api.equals("addEventListener")) {
                return null;
            }
            try {
                getAbilityImpl().addEventListener(context, new BroadcastAddEventListenerParams(params), new IBroadcastEvents() { // from class: com.taobao.android.abilityidl.ability.BroadcastAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IBroadcastEvents
                    public void onEvent(@NotNull BroadcastEventResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onEvent"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IBroadcastEvents
                    public void onAdd(@NotNull BroadcastAddListenerEventResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onAdd"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IBroadcastEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            } catch (Throwable th2) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
            }
        }
        if (iHashCode != -541487286 || !api.equals("removeEventListener")) {
            return null;
        }
        try {
            getAbilityImpl().removeEventListener(context, new BroadcastRemoveEventParams(params), new DefaultAbilityCallback(callback));
            return null;
        } catch (Throwable th3) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
        }
    }
}
