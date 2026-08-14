package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.ability.result.Result;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IGeneralSettingChangeListenerEvents;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GeneralSetting.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class GeneralSettingAbilityWrapper extends AbsAbilityWrapper<AbsGeneralSettingAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralSettingAbilityWrapper(@NotNull AbsGeneralSettingAbility impl) {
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
        if (iHashCode != -171589242) {
            if (iHashCode == 102230) {
                if (api.equals("get")) {
                    try {
                        Result<String, ErrorResult> result = getAbilityImpl().get(context, new GeneralSettingParams(params));
                        ErrorResult errorResult = (ErrorResult) result.getError();
                        return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", result.getData()))), null, 2, null);
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
            } else if (iHashCode == 1800640525 && api.equals("unsetChangeListener")) {
                try {
                    ErrorResult errorResult2 = (ErrorResult) getAbilityImpl().unsetChangeListener(context, new GeneralSettingParams(params)).getError();
                    return errorResult2 != null ? errorResult2 : new FinishResult(null, null, 3, null);
                } catch (Throwable th2) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                }
            }
        } else if (api.equals("setChangeListener")) {
            try {
                getAbilityImpl().setChangeListener(context, new GeneralSettingParams(params), new IGeneralSettingChangeListenerEvents() { // from class: com.taobao.android.abilityidl.ability.GeneralSettingAbilityWrapper.execute.2
                    @Override // com.taobao.android.abilityidl.ability.IGeneralSettingChangeListenerEvents
                    public void onChange(@NotNull GeneralSettingOnChangeData result2) {
                        Intrinsics.checkNotNullParameter(result2, "result");
                        Object json = JSON.toJSON(result2);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, DAttrConstant.VIEW_EVENT_CHANGE));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result2) {
                        Intrinsics.checkNotNullParameter(result2, "result");
                        IGeneralSettingChangeListenerEvents.DefaultImpls.onError(this, result2);
                        callback.errorCallback(result2);
                    }
                });
            } catch (Throwable th3) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
            }
        }
        return null;
    }
}
