package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.ability.result.Result;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Orange.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OrangeAbilityWrapper extends AbsAbilityWrapper<AbsOrangeAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrangeAbilityWrapper(@NotNull AbsOrangeAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case -2011030666:
                if (api.equals("downloadConfigWithParams")) {
                    try {
                        getAbilityImpl().downloadConfigWithParams(context, new OrangeBetaParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case -1206776874:
                if (api.equals("getIndexAndConfigs")) {
                    Result<Map<String, Object>, ErrorResult> indexAndConfigs = getAbilityImpl().getIndexAndConfigs(context);
                    ErrorResult errorResult = (ErrorResult) indexAndConfigs.getError();
                    return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", indexAndConfigs.getData()))), null, 2, null);
                }
                return null;
            case 102230:
                if (api.equals("get")) {
                    try {
                        Result<String, ErrorResult> result = getAbilityImpl().get(context, new OrangeGetParams(params));
                        ErrorResult errorResult2 = (ErrorResult) result.getError();
                        return errorResult2 != null ? errorResult2 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", result.getData()))), null, 2, null);
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            case 1162301964:
                if (api.equals("getStandardGroup")) {
                    try {
                        Result<Map<String, Object>, ErrorResult> standardGroup = getAbilityImpl().getStandardGroup(context, new OrangeGetGroupParams(params));
                        ErrorResult errorResult3 = (ErrorResult) standardGroup.getError();
                        return errorResult3 != null ? errorResult3 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", standardGroup.getData()))), null, 2, null);
                    } catch (Throwable th3) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                    }
                }
                return null;
            case 1854947416:
                if (api.equals("getCustomGroup")) {
                    try {
                        Result<String, ErrorResult> customGroup = getAbilityImpl().getCustomGroup(context, new OrangeGetGroupParams(params));
                        ErrorResult errorResult4 = (ErrorResult) customGroup.getError();
                        return errorResult4 != null ? errorResult4 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", customGroup.getData()))), null, 2, null);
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
