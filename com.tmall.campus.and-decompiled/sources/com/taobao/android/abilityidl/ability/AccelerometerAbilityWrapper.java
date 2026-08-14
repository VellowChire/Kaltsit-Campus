package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IAccelerometerShakeListenerEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Accelerometer.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AccelerometerAbilityWrapper extends AbsAbilityWrapper<AbsAccelerometerAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccelerometerAbilityWrapper(@NotNull AbsAccelerometerAbility impl) {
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
        if (iHashCode == -307350376) {
            if (!api.equals("setShakeListener")) {
                return null;
            }
            try {
                getAbilityImpl().setShakeListener(context, new AccelerometerShakeListenerParams(params), new IAccelerometerShakeListenerEvents() { // from class: com.taobao.android.abilityidl.ability.AccelerometerAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IAccelerometerShakeListenerEvents
                    public void onShake(@NotNull AccelerometerShakeRet result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onShake"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IAccelerometerShakeListenerEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (iHashCode != 1834479921 || !api.equals("unsetShakeListener")) {
            return null;
        }
        getAbilityImpl().unsetShakeListener(context, new DefaultAbilityCallback(callback));
        return null;
    }
}
