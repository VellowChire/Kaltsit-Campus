package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IErrorViewWidgetShowEvent;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ErrorViewWidget.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ErrorViewWidgetAbilityWrapper extends AbsAbilityWrapper<AbsErrorViewWidgetAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorViewWidgetAbilityWrapper(@NotNull AbsErrorViewWidgetAbility impl) {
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
        if (iHashCode == 3529469) {
            if (!api.equals("show")) {
                return null;
            }
            try {
                getAbilityImpl().show(context, new ErrorViewWidgetShowParams(params), new IErrorViewWidgetShowEvent() { // from class: com.taobao.android.abilityidl.ability.ErrorViewWidgetAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IErrorViewWidgetShowEvent
                    public void onRefreshButtonPressed(@NotNull ErrorViewWidgetRequestError result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onRefreshButtonPressed"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IErrorViewWidgetShowEvent.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (iHashCode != 1671672458 || !api.equals("dismiss")) {
            return null;
        }
        getAbilityImpl().dismiss(context, new DefaultAbilityCallback(callback));
        return null;
    }
}
