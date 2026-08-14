package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IOrangeListenerListener;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrangeListener.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OrangeListenerAbilityWrapper extends AbsAbilityWrapper<AbsOrangeListenerAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrangeListenerAbilityWrapper(@NotNull AbsOrangeListenerAbility impl) {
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
        if (iHashCode == -959487178) {
            if (!api.equals("setListener")) {
                return null;
            }
            try {
                getAbilityImpl().setListener(context, new OrangeListenerListenerInfo(params), new IOrangeListenerListener() { // from class: com.taobao.android.abilityidl.ability.OrangeListenerAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IOrangeListenerListener
                    public void onUpdate(@NotNull OrangeListenerUpdateInfo result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onUpdate"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IOrangeListenerListener.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (iHashCode != 386296573 || !api.equals("unsetListener")) {
            return null;
        }
        getAbilityImpl().unsetListener(context, new DefaultAbilityCallback(callback));
        return null;
    }
}
