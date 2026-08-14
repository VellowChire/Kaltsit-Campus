package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.ability.result.Result;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.ILocalizationSetLocaleEvents;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Localization.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class LocalizationAbilityWrapper extends AbsAbilityWrapper<AbsLocalizationAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizationAbilityWrapper(@NotNull AbsLocalizationAbility impl) {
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
            case -2076528074:
                if (api.equals("isI18nEdition")) {
                    Result<Boolean, ErrorResult> resultIsI18nEdition = getAbilityImpl().isI18nEdition(context);
                    ErrorResult errorResult = (ErrorResult) resultIsI18nEdition.getError();
                    return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", resultIsI18nEdition.getData()))), null, 2, null);
                }
                return null;
            case -682482660:
                if (api.equals("isCnSite")) {
                    Result<Boolean, ErrorResult> resultIsCnSite = getAbilityImpl().isCnSite(context);
                    ErrorResult errorResult2 = (ErrorResult) resultIsCnSite.getError();
                    return errorResult2 != null ? errorResult2 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", resultIsCnSite.getData()))), null, 2, null);
                }
                return null;
            case -316023509:
                if (api.equals("getLocation")) {
                    Result<String, ErrorResult> location = getAbilityImpl().getLocation(context);
                    ErrorResult errorResult3 = (ErrorResult) location.getError();
                    return errorResult3 != null ? errorResult3 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", location.getData()))), null, 2, null);
                }
                return null;
            case 383935836:
                if (api.equals("setLocale")) {
                    try {
                        getAbilityImpl().setLocale(context, new LocalizationSetLocaleParams(params), new ILocalizationSetLocaleEvents() { // from class: com.taobao.android.abilityidl.ability.LocalizationAbilityWrapper.execute.3
                            @Override // com.taobao.android.abilityidl.ability.ILocalizationSetLocaleEvents
                            public void onSuccess() {
                                callback.finishCallback(new FinishResult(null, "onSuccess"));
                            }

                            @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                            public void onError(@NotNull ErrorResult result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                ILocalizationSetLocaleEvents.DefaultImpls.onError(this, result);
                                callback.errorCallback(result);
                            }
                        });
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case 464310478:
                if (api.equals("getLanguage")) {
                    Result<String, ErrorResult> language = getAbilityImpl().getLanguage(context);
                    ErrorResult errorResult4 = (ErrorResult) language.getError();
                    return errorResult4 != null ? errorResult4 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", language.getData()))), null, 2, null);
                }
                return null;
            default:
                return null;
        }
    }
}
