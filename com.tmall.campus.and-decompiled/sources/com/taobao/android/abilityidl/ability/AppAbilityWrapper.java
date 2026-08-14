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
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AppAbilityWrapper extends AbsAbilityWrapper<AbsAppAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppAbilityWrapper(@NotNull AbsAppAbility impl) {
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
            case -1852006340:
                if (api.equals("suspend")) {
                    getAbilityImpl().suspend(context, new DefaultAbilityCallback(callback));
                }
                return null;
            case -1249363529:
                if (api.equals("getEnv")) {
                    Result<String, ErrorResult> env = getAbilityImpl().getEnv(context);
                    ErrorResult errorResult = (ErrorResult) env.getError();
                    return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", env.getData()))), null, 2, null);
                }
                return null;
            case -139237875:
                if (api.equals("isForeground")) {
                    Result<Boolean, ErrorResult> resultIsForeground = getAbilityImpl().isForeground(context);
                    ErrorResult errorResult2 = (ErrorResult) resultIsForeground.getError();
                    return errorResult2 != null ? errorResult2 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", resultIsForeground.getData()))), null, 2, null);
                }
                return null;
            case -75444956:
                if (api.equals("getInfo")) {
                    Result<AppGetInfoResult, ErrorResult> info = getAbilityImpl().getInfo(context);
                    ErrorResult errorResult3 = (ErrorResult) info.getError();
                    if (errorResult3 != null) {
                        return errorResult3;
                    }
                    Object json = JSON.toJSON(info.getData());
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    return new FinishResult((JSONObject) json, null, 2, null);
                }
                return null;
            case -75143183:
                if (api.equals("getTTID")) {
                    Result<String, ErrorResult> ttid = getAbilityImpl().getTTID(context);
                    ErrorResult errorResult4 = (ErrorResult) ttid.getError();
                    return errorResult4 != null ? errorResult4 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", ttid.getData()))), null, 2, null);
                }
                return null;
            case 15857401:
                if (api.equals("getBottomBarHeight")) {
                    Result<Double, ErrorResult> bottomBarHeight = getAbilityImpl().getBottomBarHeight(context);
                    ErrorResult errorResult5 = (ErrorResult) bottomBarHeight.getError();
                    return errorResult5 != null ? errorResult5 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", bottomBarHeight.getData()))), null, 2, null);
                }
                return null;
            case 1388468386:
                if (api.equals("getVersion")) {
                    Result<String, ErrorResult> version = getAbilityImpl().getVersion(context);
                    ErrorResult errorResult6 = (ErrorResult) version.getError();
                    return errorResult6 != null ? errorResult6 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", version.getData()))), null, 2, null);
                }
                return null;
            case 1491337133:
                if (api.equals("getNavBarHeight")) {
                    Result<Double, ErrorResult> navBarHeight = getAbilityImpl().getNavBarHeight(context);
                    ErrorResult errorResult7 = (ErrorResult) navBarHeight.getError();
                    return errorResult7 != null ? errorResult7 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", navBarHeight.getData()))), null, 2, null);
                }
                return null;
            case 1966447562:
                if (api.equals("getUTDID")) {
                    Result<String, ErrorResult> utdid = getAbilityImpl().getUTDID(context);
                    ErrorResult errorResult8 = (ErrorResult) utdid.getError();
                    return errorResult8 != null ? errorResult8 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", utdid.getData()))), null, 2, null);
                }
                return null;
            default:
                return null;
        }
    }
}
