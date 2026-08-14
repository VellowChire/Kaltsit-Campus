package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IThemeRequestThemeInfoEvents;
import com.taobao.android.abilityidl.ability.IThemeRequestThemeTypeEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ThemeAbilityWrapper extends AbsAbilityWrapper<AbsThemeAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeAbilityWrapper(@NotNull AbsThemeAbility impl) {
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
        if (iHashCode != -1327636408) {
            if (iHashCode != -1327297836 || !api.equals("requestThemeType")) {
                return null;
            }
            getAbilityImpl().requestThemeType(context, new IThemeRequestThemeTypeEvents() { // from class: com.taobao.android.abilityidl.ability.ThemeAbilityWrapper.execute.1
                @Override // com.taobao.android.abilityidl.ability.IThemeRequestThemeTypeEvents
                public void onCallback(@NotNull ThemeTypeResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onCallback"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IThemeRequestThemeTypeEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        }
        if (!api.equals("requestThemeInfo")) {
            return null;
        }
        try {
            getAbilityImpl().requestThemeInfo(context, new ThemeRequestThemeInfoParams(params), new IThemeRequestThemeInfoEvents() { // from class: com.taobao.android.abilityidl.ability.ThemeAbilityWrapper.execute.2
                @Override // com.taobao.android.abilityidl.ability.IThemeRequestThemeInfoEvents
                public void onCallback(@NotNull ThemeInfoResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onCallback"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IThemeRequestThemeInfoEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        } catch (Throwable th) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
        }
    }
}
