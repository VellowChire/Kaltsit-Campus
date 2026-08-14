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
import com.taobao.android.abilityidl.ability.IWidgetServiceEditEvents;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WidgetService.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class WidgetServiceAbilityWrapper extends AbsAbilityWrapper<AbsWidgetServiceAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetServiceAbilityWrapper(@NotNull AbsWidgetServiceAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case 104792645:
                if (api.equals("addWidget")) {
                    try {
                        Result<Boolean, ErrorResult> resultAddWidget = getAbilityImpl().addWidget(context, new WidgetServiceAddParam(params));
                        ErrorResult errorResult = (ErrorResult) resultAddWidget.getError();
                        return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", resultAddWidget.getData()))), null, 2, null);
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case 1158616740:
                if (api.equals("isSupported")) {
                    try {
                        Result<Boolean, ErrorResult> resultIsSupported = getAbilityImpl().isSupported(context, new WidgetServiceSupportParam(params));
                        ErrorResult errorResult2 = (ErrorResult) resultIsSupported.getError();
                        return errorResult2 != null ? errorResult2 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", resultIsSupported.getData()))), null, 2, null);
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            case 1207466352:
                if (api.equals("isInstalled")) {
                    try {
                        getAbilityImpl().isInstalled(context, new WidgetServiceInstallParam(params), new IWidgetServiceEditEvents() { // from class: com.taobao.android.abilityidl.ability.WidgetServiceAbilityWrapper.execute.2
                            @Override // com.taobao.android.abilityidl.ability.IWidgetServiceEditEvents
                            public void onSuccess(@NotNull WidgetServiceEditSuccessResult result) {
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
                                IWidgetServiceEditEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th3) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                    }
                }
                return null;
            case 2043643118:
                if (api.equals("editWidget")) {
                    try {
                        getAbilityImpl().editWidget(context, new WidgetServiceEditParam(params), new IWidgetServiceEditEvents() { // from class: com.taobao.android.abilityidl.ability.WidgetServiceAbilityWrapper.execute.4
                            @Override // com.taobao.android.abilityidl.ability.IWidgetServiceEditEvents
                            public void onSuccess(@NotNull WidgetServiceEditSuccessResult result) {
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
                                IWidgetServiceEditEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th4) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                    }
                }
                return null;
            default:
                return null;
        }
    }
}
