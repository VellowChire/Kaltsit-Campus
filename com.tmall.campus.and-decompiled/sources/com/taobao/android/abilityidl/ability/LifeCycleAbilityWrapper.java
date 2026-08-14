package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.ILifeCyclePageLifeCycleEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LifeCycle.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class LifeCycleAbilityWrapper extends AbsAbilityWrapper<AbsLifeCycleAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCycleAbilityWrapper(@NotNull AbsLifeCycleAbility impl) {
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
        if (iHashCode == -329066194) {
            if (!api.equals("addPageLifeCycleListener")) {
                return null;
            }
            getAbilityImpl().addPageLifeCycleListener(context, new ILifeCyclePageLifeCycleEvents() { // from class: com.taobao.android.abilityidl.ability.LifeCycleAbilityWrapper.execute.1
                @Override // com.taobao.android.abilityidl.ability.ILifeCyclePageLifeCycleEvents
                public void onPageAppear(@NotNull LifeCyclePageLifeCycleEventParams result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onPageAppear"));
                }

                @Override // com.taobao.android.abilityidl.ability.ILifeCyclePageLifeCycleEvents
                public void onPageDisappear(@NotNull LifeCyclePageLifeCycleEventParams result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onPageDisappear"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    ILifeCyclePageLifeCycleEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        }
        if (iHashCode != -68995797 || !api.equals("removePageLifeCycleListener")) {
            return null;
        }
        getAbilityImpl().removePageLifeCycleListener(context, new DefaultAbilityCallback(callback));
        return null;
    }
}
